public class ListaResueltos {

    // atributos
    private NodoTicket primero;

    // constructor
    public ListaResueltos() {
        this.primero = null;
    }

    // getters

    public NodoTicket getPrimero() {
        return primero;
    }

    // setters

    public void setPrimero(NodoTicket primero) {
        this.primero = primero;
    }

    // operaciones

    private boolean estaVacia() {
        return primero == null;
    }

    public void insertarNodoInicio(Ticket ticket) {
        NodoTicket nuevo = new NodoTicket(ticket);
        nuevo.setSiguiente(primero);
        setPrimero(nuevo);
    }

    public void insertarNodoFinal(Ticket ticket) {
        NodoTicket nuevo = new NodoTicket(ticket);

        if (primero == null) {
            setPrimero(nuevo);
            return;
        }

        NodoTicket temp = primero;
        while (temp.getSiguiente() != null) {
            temp = temp.getSiguiente();
        }

        temp.setSiguiente(nuevo);
    }

    public NodoTicket buscar(int id) {
        if (estaVacia()) {
            System.out.println("la lista esta vacia.\n");
            return null;
        }

        NodoTicket temp = primero;

        while (temp != null && temp.getTicket().getId() != id) {
            temp = temp.getSiguiente();
        }

        if (temp == null) {
            System.out.println("el ticket no se encontro en la lista\n");
            return temp;
        } else {
            System.out.println("el ticket se encontro en la lista\n");
            return temp;
        }
    }

    public void mostrarLista() {
        if (estaVacia()) {
            System.out.println("la lista esta vacia.\n");
            return;
        }

        NodoTicket temp = primero;
        while (temp != null) {
            System.out.println(temp);
            temp = temp.getSiguiente();
        }
    }
}