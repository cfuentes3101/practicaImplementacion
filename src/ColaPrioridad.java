import java.util.ArrayList;

public class ColaPrioridad {

    // atributos
    private ArrayList<Ticket> cola;

    // constructor
    public ColaPrioridad() {
        this.cola = new ArrayList<Ticket>();
    }

    // getter

    public ArrayList<Ticket> getCola() {
        return cola;
    }

    // setter

    public void setCola(ArrayList<Ticket> cola) {
        this.cola = cola;
    }

    // operaciones

    public boolean estaVacia() {
        return cola.isEmpty();
    }

    public void insertar(Ticket ticket) {

        if (estaVacia()) {
            cola.add(ticket);
            return;
        }

        int posicion = 0;

        while (posicion < cola.size() &&
                obtenerValorPrioridad(cola.get(posicion).getPrioridad()) <= obtenerValorPrioridad(ticket.getPrioridad())) {
            posicion++;
        }

        cola.add(posicion, ticket);
    }

    public Ticket remover() {
        if (estaVacia()) {
            System.out.println("la cola esta vacia.\n");
            return null;
        }

        return cola.remove(0);
    }

    public Ticket verFrente() {
        if (estaVacia()) {
            System.out.println("la cola esta vacia.\n");
            return null;
        }

        return cola.get(0);
    }

    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("la cola esta vacia.\n");
            return;
        }

        for (int i = 0; i < cola.size(); i++) {
            System.out.println(cola.get(i));
        }
    }

    private int obtenerValorPrioridad(char prioridad) {
        if (prioridad == 'A') {
            return 1;
        }
        if (prioridad == 'B') {
            return 2;
        }
        return 3;
    }
}
