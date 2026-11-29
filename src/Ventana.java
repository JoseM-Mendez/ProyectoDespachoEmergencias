import javax.swing.*;
import java.util.ArrayList;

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
    public Ventana() {
        txtaCola.setEditable(false);
        registrarIncidenteButton.addActionListener(e -> registrarIncidente());
        mostrarCola();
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
