import java.util.ArrayList;

public class SistemaEmergencias {
    private Prioridad cola = new Prioridad();
    private int siguienteId = 1;

    public String registrarIncidente(String tipo, int gravedad, String zona, String descripcion) {
        if (tipo == null) {
            throw new IllegalArgumentException("Debe seleccionar el tipo de incidente.");
        }
        if (zona == null) {
            throw new IllegalArgumentException("Debe seleccionar una zona.");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        if (gravedad < 1 || gravedad > 4) {
            throw new IllegalArgumentException("La gravedad debe estar entre 1 y 4.");
        }
        Incidentes nuevo = new Incidentes(siguienteId, tipo, gravedad, zona, descripcion);
        siguienteId++;

        cola.agregar(nuevo);
        return "Incidente #" + nuevo.getId() + " registrado con prioridad " + nuevo.getPrioridad() + ".";
    }

    public ArrayList<Incidentes> listarCola() {
        return cola.listarOrdenado();
    }

    public Incidentes despacharSiguiente() {
        if (cola.estaVacia()) {
            throw new IllegalStateException("No hay incidentes en la cola para despachar.");
        }
        return cola.extraerMasUrgente();
    }

    public String cancelarIncidente(int id) {
        Incidentes cancelado = cola.cancelarDeCola(id);
        if (cancelado == null) {
            throw new IllegalArgumentException("El incidente #" + id + " no está en la cola.");
        }
        return "Incidente #" + cancelado.getId() + " cancelado.";
    }
}
