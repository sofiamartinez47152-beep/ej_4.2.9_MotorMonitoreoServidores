//Interfaz común para los microservicios que escuchan alertas en el bus
public interface ObservadorAlerta{
    void actualizar(EventoSistema evento);
}