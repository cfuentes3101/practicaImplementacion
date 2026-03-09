public class Ticket {

    // atributos
    private static int cantidad = 0;
    private int id;
    private String descripcion;
    private String nombreCompleto;
    private String fechaCreacion;
    private String fechaResolucion;
    private char prioridad;

    // constructor
    public Ticket(String descripcion, String nombreCompleto, String fechaCreacion, char prioridad) {

        cantidad++;
        this.id = cantidad;

        this.descripcion = descripcion;
        this.nombreCompleto = nombreCompleto;
        this.fechaCreacion = fechaCreacion;
        this.prioridad = prioridad;

        this.fechaResolucion = null;
    }

    // getters

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public String getFechaResolucion() {
        return fechaResolucion;
    }

    public char getPrioridad() {
        return prioridad;
    }

    // setter

    public void setFechaResolucion(String fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    // toString

    public String toString() {
        return "\nid: " + id + '\n' +
                "nombre completo: " + nombreCompleto + '\n' +
                "descripcion: " + descripcion + '\n' +
                "fecha creacion: " + fechaCreacion + '\n' +
                "fecha resolucion: " + fechaResolucion + '\n' +
                "prioridad: " + prioridad + '\n';
    }
}