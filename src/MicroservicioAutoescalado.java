public class MicroservicioAutoescalado implements ObservadorAlerta{
    @Override
    public void actualizar(EventoSistema evento){
        System.out.println("Autoescalado: Levantando nueva instancia de respaldo por [" +evento.getTipoAlerta()+ "] - " +evento.getCuerpoDatos());
    }
}