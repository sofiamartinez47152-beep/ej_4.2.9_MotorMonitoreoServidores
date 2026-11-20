import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class BusEventosServidor{
    //Uso ConcurrentHashMap y CopyOnWriteArrayList para enrutar rápido por tipo y soportar concurrencia
    private Map<String, List<ObservadorAlerta>> suscriptoresPorAlerta;
    public BusEventosServidor(){
        this.suscriptoresPorAlerta = new ConcurrentHashMap<>();
    }
    public void suscribir(String tipoAlerta, ObservadorAlerta observador){
        if(observador == null){
            return;
        }
        //Si todavía no hay lista para esta categoría de alerta, la crea
        suscriptoresPorAlerta.computeIfAbsent(tipoAlerta, k -> new CopyOnWriteArrayList<>());
        List<ObservadorAlerta> lista = suscriptoresPorAlerta.get(tipoAlerta);
        if(!lista.contains(observador)){
            lista.add(observador);
        }
    }
    public void desuscribir(String tipoAlerta, ObservadorAlerta observador){
        List<ObservadorAlerta> lista = suscriptoresPorAlerta.get(tipoAlerta);
        if(lista != null){
            lista.remove(observador);
        }
    }
    public void publicar(EventoSistema evento){
        System.out.println("\n[BusServidor] Evento recibido - [" +evento.getCodigoSeveridad()+ "] " +evento.getTipoAlerta()+ " | " +evento.getCuerpoDatos());
        //Busco solo los microservicios registrados en esta categoría puntual
        List<ObservadorAlerta> lista = suscriptoresPorAlerta.get(evento.getTipoAlerta());
        if(lista == null || lista.isEmpty()){
            return;
        }
        for(ObservadorAlerta observador : lista){
            //Aíslo cada llamada con try-catch para que un error en un microservicio no corte la cadena
            try{
                observador.actualizar(evento);
            }catch (Exception e){
                System.err.println("[BusServidor] Falló un microservicio al procesar '" +evento.getTipoAlerta()+ "': " +e.getMessage());
            }
        }
    }
}