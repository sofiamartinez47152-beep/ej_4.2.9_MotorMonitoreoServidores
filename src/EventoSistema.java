//Representa la alerta estructurada que publican los nodos del servidor
public class EventoSistema{
    private String tipoAlerta;
    private String codigoSeveridad;
    private String cuerpoDatos;
    public EventoSistema(String tipoAlerta, String codigoSeveridad, String cuerpoDatos){
        this.tipoAlerta = tipoAlerta;
        this.codigoSeveridad = codigoSeveridad;
        this.cuerpoDatos = cuerpoDatos;
    }
    public String getTipoAlerta(){
        return tipoAlerta;
    }
    public String getCodigoSeveridad(){
        return codigoSeveridad;
    }
    public String getCuerpoDatos(){
        return cuerpoDatos;
    }
}