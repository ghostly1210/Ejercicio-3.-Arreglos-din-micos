import java.util.ArrayList;

public class Miembro {
    private String nombre;
    private String cedula; 
    private String tipoMembresia; 
    private Entrenador miEntrenador; 
    private ArrayList<Rutina> misRutinas; 
    
    public Miembro(String nombre, String cedula, String tipoMembresia) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.tipoMembresia = tipoMembresia;
        this.miEntrenador = null; 
        this.misRutinas = new ArrayList<Rutina>(); 
    }
    
    public void ponerEntrenador(Entrenador entrenador) {
        this.miEntrenador = entrenador;
        entrenador.agregarClienteALista(this); 
    }
    
    public void inscribirseEnRutina(Rutina rutina) {
        boolean yaEsta = false;
        for(Rutina r : misRutinas) {
            if(r.getNombre().equals(rutina.getNombre())) {
                yaEsta = true;
                break;
            }
        }
        if(!yaEsta) {
            misRutinas.add(rutina);
            rutina.sumarUnPracticante();
        }
    }
    
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getTipoMembresia() { return tipoMembresia; }
    public Entrenador getMiEntrenador() { return miEntrenador; }
    public ArrayList<Rutina> getMisRutinas() { return misRutinas; }
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public void setTipoMembresia(String tipoMembresia) { this.tipoMembresia = tipoMembresia; }
    
    public String toString() {
        String info = "Cliente: " + nombre + " (CC: " + cedula + ")\n";
        info += "Membresía: " + tipoMembresia + "\n";
        if(miEntrenador != null) {
            info += "Entrenador: " + miEntrenador.getNombre() + "\n";
        } else {
            info += "Sin entrenador asignado\n";
        }
        info += "Rutinas: " + misRutinas.size() + " activas";
        return info;
    }
}