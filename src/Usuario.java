public class Usuario {
    
    private String rut;
    private String nombre;
    private String tipo;   
    private String correo;
    
    
    public Usuario(String rut, String nombre, String tipo, String correo) {
        this.rut = rut;
        this.nombre = nombre;
        this.tipo = tipo;
        this.correo = correo;
    }
    

    public String getRut()    { return rut; }
    public String getNombre() { return nombre; }
    public String getTipo()   { return tipo; }
    public String getCorreo() { return correo; }
    
    
    public String toTexto() {
        return rut + ";" + nombre + ";" + tipo + ";" + correo;
    }
    
    
    @Override
    public String toString() {
        return rut + " - " + nombre + " [" + tipo + "]";
    }
}
