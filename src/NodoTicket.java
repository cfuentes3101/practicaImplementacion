public class NodoTicket {

    // atributos
    private Ticket ticket;
    private NodoTicket siguiente;

    // constructor
    public NodoTicket(Ticket ticket) {
        this.ticket = ticket;
        this.siguiente = null;
    }

    // getters

    public Ticket getTicket() {
        return ticket;
    }

    public NodoTicket getSiguiente() {
        return siguiente;
    }

    // setters

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public void setSiguiente(NodoTicket siguiente) {
        this.siguiente = siguiente;
    }

    // toString

    public String toString() {
        return ticket.toString();
    }
}
