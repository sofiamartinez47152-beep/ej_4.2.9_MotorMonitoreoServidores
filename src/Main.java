public class Main {
    public static void main(String[] args) {
        BusEventosServidor bus = new BusEventosServidor();
        //Instancio los microservicios
        ObservadorAlerta autoescalado = new MicroservicioAutoescalado();
        ObservadorAlerta respaldo = new MicroservicioRespaldo();
        ObservadorAlerta guardia = new MicroservicioAlertasGuardia();
        //Registro cada microservicio solo en las alertas que le corresponden
        bus.suscribir("CPU al 90%", autoescalado);
        bus.suscribir("CPU al 90%", guardia);

        bus.suscribir("Memoria Insuficiente", autoescalado);
        bus.suscribir("Memoria Insuficiente", respaldo);

        bus.suscribir("Fallo de Disco", respaldo); // Este va a fallar a propósito
        bus.suscribir("Fallo de Disco", guardia);

        //Evento 1: Solo lo reciben Autoescalado y Guardia
        bus.publicar(new EventoSistema("CPU al 90%", "ALTO", "Nodo-01 superó el 90% durante 5 min"));
        // Evento 2: Solo lo reciben Autoescalado y Respaldo
        bus.publicar(new EventoSistema("Memoria Insuficiente", "CRITICO", "Nodo-03 con 98% de RAM ocupada"));
        // Evento 3: Falla Respaldo, pero el bus captura el error y Guardia recibe el aviso igual
        bus.publicar(new EventoSistema("Fallo de Disco", "CRITICO", "Error de lectura en /dev/sda1 del Nodo-02"));
    }
}