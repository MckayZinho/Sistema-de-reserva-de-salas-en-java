public class Laboratorio {
    
    private String codigo;
    private String nombre;
    private int capacidad;
    private String ubicacion;
    private String equipamiento;
    
    public Laboratorio(String codigo, String nombre, int capacidad, 
                       String ubicacion, String equipamiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ubicacion = ubicacion;
        this.equipamiento = equipamiento;
    }
    
    public String getCodigo()       { return codigo; }
    public String getNombre()       { return nombre; }
    public int    getCapacidad()    { return capacidad; }
    public String getUbicacion()    { return ubicacion; }
    public String getEquipamiento() { return equipamiento; }
    
    public String toTexto() {
        return codigo + ";" + nombre + ";" + capacidad + ";" + ubicacion + ";" + equipamiento;
    }
    
    @Override
    public String toString() {
        return codigo + " - " + nombre + " (Cap: " + capacidad + ", " + ubicacion + ")";
    }
}
