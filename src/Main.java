import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    static ColaPrioridad pendientes = new ColaPrioridad();
    static ListaResueltos resueltos = new ListaResueltos();

    public static void main(String[] args) throws IOException {

        int opcion = 0;

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. ingresar como usuario");
            System.out.println("2. ingresar como administrador");
            System.out.println("3. salir");
            System.out.print("Digite una opcion: ");
            opcion = Integer.parseInt(in.readLine());

            switch (opcion) {
                case 1:
                    menuUsuario();
                    break;
                case 2:
                    menuAdministrador();
                    break;
                case 3:
                    System.out.println("saliendo del sistema...");
                    break;
                default:
                    System.out.println("opcion invalida.\n");
            }

        } while (opcion != 3);
    }

    public static void menuUsuario() throws IOException {

        int opcion = 0;

        do {
            System.out.println("\n--- MENU USUARIO ---");
            System.out.println("1. crear ticket");
            System.out.println("2. buscar ticket resuelto");
            System.out.println("3. volver al menu principal");
            System.out.print("Digite una opcion: ");
            opcion = Integer.parseInt(in.readLine());

            switch (opcion) {
                case 1:
                    crearTicket();
                    break;
                case 2:
                    buscarTicketResuelto();
                    break;
                case 3:
                    System.out.println("volviendo al menu principal...");
                    break;
                default:
                    System.out.println("opcion invalida.\n");
            }

        } while (opcion != 3);
    }

    public static void menuAdministrador() throws IOException {

        int opcion = 0;

        do {
            System.out.println("\n--- MENU ADMINISTRADOR ---");
            System.out.println("1. ver ticket al frente");
            System.out.println("2. resolver ticket");
            System.out.println("3. mostrar tickets pendientes");
            System.out.println("4. mostrar tickets resueltos");
            System.out.println("5. volver al menu principal");
            System.out.print("Digite una opcion: ");
            opcion = Integer.parseInt(in.readLine());

            switch (opcion) {
                case 1:
                    verTicketFrente();
                    break;
                case 2:
                    resolverTicket();
                    break;
                case 3:
                    pendientes.mostrarCola();
                    break;
                case 4:
                    resueltos.mostrarLista();
                    break;
                case 5:
                    System.out.println("volviendo al menu principal...");
                    break;
                default:
                    System.out.println("opcion invalida.\n");
            }

        } while (opcion != 5);
    }

    public static void crearTicket() throws IOException {

        String nombreCompleto;
        String descripcion;
        String fechaCreacion;
        char prioridad;

        System.out.println("\n--- CREAR TICKET ---");

        System.out.print("Digite el nombre completo: ");
        nombreCompleto = in.readLine();

        System.out.print("Digite la descripcion del ticket: ");
        descripcion = in.readLine();

        System.out.print("Digite la fecha de creacion: ");
        fechaCreacion = in.readLine();

        System.out.print("Digite la prioridad (A, B o C): ");
        prioridad = in.readLine().toUpperCase().charAt(0);

        while (prioridad != 'A' && prioridad != 'B' && prioridad != 'C') {
            System.out.print("Prioridad invalida. Digite A, B o C: ");
            prioridad = in.readLine().toUpperCase().charAt(0);
        }

        Ticket nuevo = new Ticket(descripcion, nombreCompleto, fechaCreacion, prioridad);
        pendientes.insertar(nuevo);

        System.out.println("ticket creado con exito.");
        System.out.println("id del ticket: " + nuevo.getId());
    }

    public static void buscarTicketResuelto() throws IOException {

        int id;
        NodoTicket buscado;

        System.out.println("\n--- BUSCAR TICKET RESUELTO ---");
        System.out.print("Digite el id del ticket: ");
        id = Integer.parseInt(in.readLine());

        buscado = resueltos.buscar(id);

        if (buscado != null) {
            System.out.println(buscado);
        } else {
            System.out.println("el ticket no ha sido resuelto o no existe.\n");
        }
    }

    public static void verTicketFrente() {

        Ticket frente = pendientes.verFrente();

        if (frente != null) {
            System.out.println("\n--- TICKET AL FRENTE ---");
            System.out.println(frente);
        }
    }

    public static void resolverTicket() throws IOException {

        Ticket ticketResuelto;
        String fechaResolucion;

        if (pendientes.estaVacia()) {
            System.out.println("no hay tickets pendientes.\n");
            return;
        }

        System.out.println("\n--- RESOLVER TICKET ---");
        ticketResuelto = pendientes.remover();

        System.out.println("ticket a resolver:");
        System.out.println(ticketResuelto);

        System.out.print("Digite la fecha de resolucion: ");
        fechaResolucion = in.readLine();

        ticketResuelto.setFechaResolucion(fechaResolucion);
        resueltos.insertarNodoFinal(ticketResuelto);

        System.out.println("ticket resuelto con exito.");
    }
}
