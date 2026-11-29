public class Incidentes implements Comparable<Incidentes> {
    private int id;
    private String tipo;
    private int prioridad;
    private String zona;
    private String descripcion;

    public Incidentes(int id, String tipo, int gravedad, String zona, String descripcion) {
        this.id = id;
        this.tipo = tipo;
        this.prioridad = gravedad;
        this.zona = zona;
        this.descripcion = descripcion.trim();
    }


    @Override
    public int compareTo(Incidentes otro) {
        if (this.prioridad != otro.prioridad) {
            return Integer.compare(this.prioridad, otro.prioridad);
        }
        return Integer.compare(this.id, otro.id);
    }

    public String resumen() {
        return "#" + id + " | " + tipo + " | Prioridad " + prioridad + " | " + zona + " | " + descripcion;
    }

    public int getId() {
        return id;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public String getTipo() {
        return tipo;
    }
    public String getZona() {
        return zona;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setId(int id) {
        this.id = id;
    }
}