import java.util.ArrayList;

public class Entrenador {
    private String nombre;
    private String cedula;  
    private String especialidad; 
    private ArrayList<Miembro> clientesACargo; 
    
    public Entrenador(String nombre, String cedula, String especialidad) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.especialidad = especialidad;
        this.clientesACargo = new ArrayList<Miembro>(); 
    }
    
    public void agregarClienteALista(Miembro cliente) {
        boolean yaEsta = false;
        for(Miembro m : clientesACargo) {
            if(m.getCedula().equals(cliente.getCedula())) {
                yaEsta = true;
                break;
            }
        }
        if(!yaEsta) {
            clientesACargo.add(cliente);
        }
    }
    
    
    public int cuantosClientesTiene() {
        return clientesACargo.size();
    }
    
    
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getEspecialidad() { return especialidad; }
    public ArrayList<Miembro> getClientesACargo() { return clientesACargo; }
    
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    
    
    public String toString() {
        return "Entrenador " + nombre + " - " + especialidad + 
               " (Clientes: " + clientesACargo.size() + ")";
    }
}