public class Rutina {
    private String nombre;
    private String descripcion; 
    private String categoria;    
    private int cuantosLaHacen; 
    
    public Rutina(String nombre, String descripcion, String categoria) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.cuantosLaHacen = 0; 
    }
    
    
    public void sumarUnPracticante() {
        this.cuantosLaHacen++;
    }
    
    
    public void quitarUnPracticante() {
        if(this.cuantosLaHacen > 0) {
            this.cuantosLaHacen--;
        }
    }
    
    
    public boolean tieneGente() {
        return cuantosLaHacen > 0;
    }
    
   
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public int getCuantosLaHacen() { return cuantosLaHacen; }
    
      
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    
    public String toString() {
        String estado = tieneGente() ? "ACTIVA" : "INACTIVA";
        return nombre + " (" + categoria + ") - " + cuantosLaHacen + 
               " personas [" + estado + "]";
    }
}    