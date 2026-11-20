public class MicroservicioRespaldo implements ObservadorAlerta{
    @Override
    public void actualizar(EventoSistema evento){
        //Simulo un fallo cuando hay error de disco para comprobar que el resto se ejecuta igual
        if(evento.getTipoAlerta().equals("Fallo de Disco")){
            throw new RuntimeException("No se pudo montar el volumen de backup");
        }
        System.out.println("Respaldo: Creando snapshot de seguridad por [" +evento.getTipoAlerta()+ "]");
    }
}