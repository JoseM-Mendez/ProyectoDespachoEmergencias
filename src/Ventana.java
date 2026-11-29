import javax.swing.*;
import javax.swing.text.BadLocationException;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Collections;
import java.awt.Point;

public class Ventana {
    private JPanel ventana;
    private JTabbedPane tabbedPane1;
    private JLabel lblTipoDeIncidente;
    private JComboBox cbxTipoDeInciedente;
    private JComboBox cbxGravedad;
    private JLabel lblGravedad;
    private JComboBox cbxZona;
    private JLabel lblZona;
    private JTextField txtDescripcion;
    private JLabel lblDescripcion;
    private JButton registrarIncidenteButton;
    private JTextArea txtaCola;
    private JButton btnCancelarIncidente;
    private JLabel lblCola;
    private JTextArea txtaUnidades;
    private JLabel lblUnidades;
    private JTextArea txtaDespachos;
    private JLabel lblDespachos;
    private JTextArea txtaTablTiempos;
    private JLabel lblTablaTiempos;
    private JButton despacharSiguienteIncidenteButton;
    private JButton cerrarDespachoSeleccionadoButton;

    private SistemaEmergencias sistema = new SistemaEmergencias();
    private ArrayList<Incidentes> despachados = new ArrayList<>();
    private int idSeleccionado = -1;

    public Ventana() {
        txtaCola.setEditable(false);
        txtaDespachos.setEditable(false);
        registrarIncidenteButton.addActionListener(e -> registrarIncidente());
        btnCancelarIncidente.addActionListener(e -> cancelarIncidente());
        despacharSiguienteIncidenteButton.addActionListener(e -> despacharSiguienteIncidente());

        txtaCola.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                seleccionarLineaCola(e.getPoint());
            }
        });

        mostrarCola();
        mostrarDespachos();
    }
    private void seleccionarLineaCola(Point puntoClic) {
        idSeleccionado = -1;
        try {
            int offset = txtaCola.viewToModel2D(puntoClic);
            int linea = txtaCola.getLineOfOffset(offset);
            int inicio = txtaCola.getLineStartOffset(linea);
            int fin = txtaCola.getLineEndOffset(linea);
            String textoLinea = txtaCola.getText(inicio, fin - inicio);

            if (textoLinea.endsWith("\n")) {
                fin--;
            }

            Matcher m = Pattern.compile("#(\\d+)").matcher(textoLinea);
            if (m.find()) {
                idSeleccionado = Integer.parseInt(m.group(1));
                txtaCola.select(inicio, fin);
            } else {
                txtaCola.select(inicio, inicio); // línea sin incidente: no se resalta nada
            }
        } catch (BadLocationException ex) {
        }
    }

    private void cancelarIncidente() {
        int id = idSeleccionado;
        if (id == -1) {
            JOptionPane.showMessageDialog(ventana,
                    "Seleccione un incidente de la cola haciendo clic sobre él.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(ventana,
                "¿Desea cancelar el incidente #" + id + "?",
                "Confirmar cancelación", JOptionPane.YES_NO_OPTION);
        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            String mensaje = sistema.cancelarIncidente(id);
            mostrarCola();
            JOptionPane.showMessageDialog(ventana, mensaje);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(ventana, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    private void despacharSiguienteIncidente() {
        try {
            Incidentes incidente = sistema.despacharSiguiente();
            despachados.add(incidente);
            mostrarCola();
            mostrarDespachos();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(ventana, ex.getMessage(), "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void mostrarDespachos() {
        if (despachados.isEmpty()) {
            txtaDespachos.setText("No hay incidentes despachados.");
            return;
        }
        // Ordena los despachos por prioridad (1 = mayor, 4 = menor); a igual prioridad, por ID
        Collections.sort(despachados);

        StringBuilder texto = new StringBuilder();
        int posicion = 1;
        for (Incidentes incidente : despachados) {
            texto.append(posicion).append(". ID: #").append(incidente.getId())
                    .append(" | Prioridad: ").append(incidente.getPrioridad())
                    .append("\n");
            posicion++;
        }
        txtaDespachos.setText(texto.toString());
    }

    private void registrarIncidente() {
        String tipo = (String) cbxTipoDeInciedente.getSelectedItem();
        int gravedad = cbxGravedad.getSelectedIndex() + 1;    // el índice 0 es la gravedad 1
        String zona = (String) cbxZona.getSelectedItem();
        String descripcion = txtDescripcion.getText();

        try {
            String mensaje = sistema.registrarIncidente(tipo, gravedad, zona, descripcion);
            txtDescripcion.setText("");
            mostrarCola();
            JOptionPane.showMessageDialog(ventana, mensaje);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(ventana, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void mostrarCola() {
        idSeleccionado = -1;
        ArrayList<Incidentes> cola = sistema.listarCola();
        if (cola.isEmpty()) {
            txtaCola.setText("No hay incidentes en la cola.");
            return;
        }
        StringBuilder texto = new StringBuilder();
        int posicion = 1;
        for (Incidentes incidente : cola) {
            texto.append(posicion).append(". ").append(incidente.resumen()).append("\n");
            posicion++;
        }
        txtaCola.setText(texto.toString());
    }


    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().ventana);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
