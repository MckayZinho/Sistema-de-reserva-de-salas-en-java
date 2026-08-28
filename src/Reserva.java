public class Reserva {
    
    private static int contadorId = 1;
    
    private int id;
    private String rutUsuario;
    private String codigoLab;
    private String fecha;    
    private String bloque;
    private String motivo;
    
    public Reserva(String rutUsuario, String codigoLab, 
                   String fecha, String bloque, String motivo) {
        this.id = contadorId++;
        this.rutUsuario = rutUsuario;
        this.codigoLab = codigoLab;
        this.fecha = fecha;
        this.bloque = bloque;
        this.motivo = motivo;
    }
    
    public Reserva(int id, String rutUsuario, String codigoLab, 
                   String fecha, String bloque, String motivo) {
        this.id = id;
        this.rutUsuario = rutUsuario;
        this.codigoLab = codigoLab;
        this.fecha = fecha;
        this.bloque = bloque;
        this.motivo = motivo;
        if (id >= contadorId) {
            contadorId = id + 1;
        }
    }
    
    public int    getId()          { return id; }
    public String getRutUsuario()  { return rutUsuario; }
    public String getCodigoLab()   { return codigoLab; }
    public String getFecha()       { return fecha; }
    public String getBloque()      { return bloque; }
    public String getMotivo()      { return motivo; }
    
    public void setFecha(String fecha)   { this.fecha = fecha; }
    public void setBloque(String bloque) { this.bloque = bloque; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    
    public String toTexto() {
        return id + ";" + rutUsuario + ";" + codigoLab + ";" + fecha + ";" + bloque + ";" + motivo;
    }
    
    @Override
    public String toString() {
        return "#" + id + " | " + fecha + " " + bloque + " | Lab: " + codigoLab + " | " + rutUsuario;
    }
}
