import java.util.ArrayList;

public class Gimnasio {
    private ArrayList<Miembro> todosLosMiembros;
    private ArrayList<Entrenador> todosLosEntrenadores; 
    private ArrayList<Rutina> todasLasRutinas;
    
    public Gimnasio() {
        todosLosMiembros = new ArrayList<Miembro>();
        todosLosEntrenadores = new ArrayList<Entrenador>();
        todasLasRutinas = new ArrayList<Rutina>();
    }
    
    
    public void registrarMiembro(Miembro nuevoMiembro) {
        todosLosMiembros.add(nuevoMiembro);
    }
    
    
    public void contratarEntrenador(Entrenador nuevoEntrenador) {
        todosLosEntrenadores.add(nuevoEntrenador);
    }
    
    
    public void crearRutina(Rutina nuevaRutina) {
        todasLasRutinas.add(nuevaRutina);
    }
    
    
    public Miembro buscarMiembro(String cedula) {
        for(Miembro m : todosLosMiembros) {
            if(m.getCedula().equals(cedula)) {
                return m;
            }
        }
        return null; 
    }
    
    
    public Entrenador buscarEntrenador(String cedula) {
        for(Entrenador e : todosLosEntrenadores) {
            if(e.getCedula().equals(cedula)) {
                return e;
            }
        }
        return null;
    }
    
    
    public Rutina buscarRutina(String nombre) {
        for(Rutina r : todasLasRutinas) {
            if(r.getNombre().equalsIgnoreCase(nombre)) {
                return r;
            }
        }
        return null;
    }
    
    
    public boolean asignarEntrenadorACliente(String cedulaCliente, String cedulaEntrenador) {
        Miembro cliente = buscarMiembro(cedulaCliente);
        Entrenador entrenador = buscarEntrenador(cedulaEntrenador);
        
        if(cliente != null && entrenador != null) {
            cliente.ponerEntrenador(entrenador);
            return true;
        }
        return false;
    }
    
    
    public boolean inscribirClienteEnRutina(String cedulaCliente, String nombreRutina) {
        Miembro cliente = buscarMiembro(cedulaCliente);
        Rutina rutina = buscarRutina(nombreRutina);
        
        if(cliente != null && rutina != null) {
            cliente.inscribirseEnRutina(rutina);
            return true;
        }
        return false;
    }
    
    
    
    
    public Rutina getRutinaMasPopular() {
        if(todasLasRutinas.isEmpty()) return null;
        
        Rutina masPopular = todasLasRutinas.get(0);
        for(Rutina r : todasLasRutinas) {
            if(r.getCuantosLaHacen() > masPopular.getCuantosLaHacen()) {
                masPopular = r;
            }
        }
        return masPopular;
    }
    
    
    public int contarRutinasActivas() {
        int contador = 0;
        for(Rutina r : todasLasRutinas) {
            if(r.tieneGente()) {
                contador++;
            }
        }
        return contador;
    }
    
    
    public Entrenador getEntrenadorConMasClientes() {
        if(todosLosEntrenadores.isEmpty()) return null;
        
        Entrenador elMejor = todosLosEntrenadores.get(0);
        for(Entrenador e : todosLosEntrenadores) {
            if(e.cuantosClientesTiene() > elMejor.cuantosClientesTiene()) {
                elMejor = e;
            }
        }
        return elMejor;
    }
    
    
    public ArrayList<Miembro> getTodosLosMiembros() { return todosLosMiembros; }
    public ArrayList<Entrenador> getTodosLosEntrenadores() { return todosLosEntrenadores; }
    public ArrayList<Rutina> getTodasLasRutinas() { return todasLasRutinas; }
}