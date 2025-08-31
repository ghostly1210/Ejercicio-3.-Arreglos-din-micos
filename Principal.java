import java.util.Scanner;

public class Principal {
    private Scanner input;
    private Gimnasio miGimnasio;
    
    public Principal() {
        input = new Scanner(System.in);
        miGimnasio = new Gimnasio();
    }
    
    public static void main(String[] args) {
        Principal programa = new Principal();
        programa.ejecutarPrograma();
    }
    
    // metodo principal que ejecuta el programa
    public void ejecutarPrograma() {
        System.out.println("=== SISTEMA DE GESTION DEL GIMNASIO ===");
        System.out.println("Bienvenido al sistema!");
        System.out.println();
        
        int opcion = 0;
        do {
            mostrarMenu();
            System.out.print("Ingrese su opcion: ");
            
            try {
                opcion = input.nextInt();
                input.nextLine(); // limpiar buffer
                
                switch(opcion) {
                    case 1:
                        registrarNuevoMiembro();
                        break;
                    case 2:
                        registrarNuevoEntrenador();
                        break;
                    case 3:
                        crearNuevaRutina();
                        break;
                    case 4:
                        asignarEntrenadorAMiembro();
                        break;
                    case 5:
                        inscribirMiembroEnRutina();
                        break;
                    case 6:
                        mostrarReportesImportantes();
                        break;
                    case 7:
                        mostrarListados();
                        break;
                    case 0:
                        System.out.println("Gracias por usar el sistema. Hasta luego!");
                        break;
                    default:
                        System.out.println("Opcion invalida. Intente de nuevo.");
                }
            } catch(Exception e) {
                System.out.println("Error: Debe ingresar un numero valido");
                input.nextLine(); // limpiar buffer en caso de error
            }
            
            if(opcion != 0) {
                System.out.println("\nPresione Enter para continuar...");
                input.nextLine();
            }
            
        } while(opcion != 0);
        
        input.close();
    }
    
    // mostrar el menu principal
    public void mostrarMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("MENU PRINCIPAL");
        System.out.println("=".repeat(40));
        System.out.println("1. Registrar nuevo miembro");
        System.out.println("2. Registrar nuevo entrenador"); 
        System.out.println("3. Crear nueva rutina");
        System.out.println("4. Asignar entrenador a miembro");
        System.out.println("5. Inscribir miembro en rutina");
        System.out.println("6. Ver reportes importantes");
        System.out.println("7. Ver listados completos");
        System.out.println("0. Salir del sistema");
        System.out.println("=".repeat(40));
    }
}    