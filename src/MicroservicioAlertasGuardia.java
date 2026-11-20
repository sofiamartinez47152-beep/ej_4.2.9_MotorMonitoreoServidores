public class MicroservicioAlertasGuardia implements ObservadorAlerta {
    @Override
    public void actualizar(EventoSistema evento){
        System.out.println("Guardia Técnica: Enviando aviso [" +evento.getCodigoSeveridad()+ "] al equipo de soporte - " +evento.getCuerpoDatos());
    }
}