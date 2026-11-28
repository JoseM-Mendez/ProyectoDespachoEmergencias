import javax.swing.*;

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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().ventana);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
