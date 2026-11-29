import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class Prioridad {
    private PriorityQueue<Incidentes> cola = new PriorityQueue<>();

    public void agregar(Incidentes incidente) {
        cola.add(incidente);
    }

    public ArrayList<Incidentes> listarOrdenado() {
        ArrayList<Incidentes> copia = new ArrayList<>(cola);
        Collections.sort(copia);
        return copia;
    }

    public Incidentes extraerMasUrgente() {
        return cola.poll();
    }

    public Incidentes cancelarDeCola(int id) {
        for (Incidentes incidente : cola) {
            if (incidente.getId() == id) {
                cola.remove(incidente);
                return incidente;
            }
        }
        return null;
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }
}
