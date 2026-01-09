package Trabajos.Beca;
import javax.swing.*;
import java.awt.*;

public class PanelDatosFinancieros extends JPanel {

    private final SolicitudBecaFrame frame;

    private JTextField txtNombreProgenitor;
    private JTextField txtDniProgenitor;
    private JTextField txtRenta;
    private JTextField txtNumComponentes;

    public PanelDatosFinancieros(SolicitudBecaFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(SolicitudBecaFrame.COLOR_FONDO);

        txtNombreProgenitor = new JTextField();
        txtDniProgenitor = new JTextField();
        txtRenta = new JTextField();
        txtNumComponentes = new JTextField();

        JLabel[] labels = {
                new JLabel("Nombre padre/madre:"),
                new JLabel("DNI/NIE padre/madre:"),
                new JLabel("Renta total unidad familiar:"),
                new JLabel("Nº componentes unidad familiar:")
        };

        JComponent[] fields = {
                txtNombreProgenitor,
                txtDniProgenitor,
                txtRenta,
                txtNumComponentes
        };

        JPanel formulario = SolicitudBecaFrame.crearFormulario(labels, fields);

        JPanel barraBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        barraBotones.setBackground(SolicitudBecaFrame.COLOR_FONDO);

        JButton btnAnterior = new JButton("◀ Anterior");
        btnAnterior.addActionListener(e -> frame.mostrarPantalla("ACADEMICOS"));

        JButton btnSiguiente = SolicitudBecaFrame.crearBotonPrincipal("Siguiente ▶");
        btnSiguiente.addActionListener(e -> onSiguiente());

        barraBotones.add(btnAnterior);
        barraBotones.add(btnSiguiente);

        JPanel contenido = SolicitudBecaFrame.crearPanelContenidoConTitulo(
                "Datos financieros",
                formulario,
                barraBotones
        );

        add(contenido, BorderLayout.CENTER);
    }

    private void onSiguiente() {
        String nombreP = txtNombreProgenitor.getText();
        String dniP = txtDniProgenitor.getText();
        String renta = txtRenta.getText();
        String numComp = txtNumComponentes.getText();

        if (nombreP == null || nombreP.isBlank()
                || dniP == null || dniP.isBlank()
                || renta == null || renta.isBlank()
                || numComp == null || numComp.isBlank()) {
            JOptionPane.showMessageDialog(this,
                    "Todos los campos financieros son obligatorios.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Validador.esDniONieValido(dniP)) {
            JOptionPane.showMessageDialog(this,
                    "El DNI/NIE del padre/madre no es válido.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Validador.esNumeroDecimalPositivo(renta)) {
            JOptionPane.showMessageDialog(this,
                    "La renta debe ser un número positivo (ej. 25000.50).",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Validador.esEnteroPositivo(numComp)) {
            JOptionPane.showMessageDialog(this,
                    "El nº de componentes debe ser un entero positivo.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        SolicitudBeca s = frame.getSolicitud();
        s.setNombreProgenitor(nombreP.trim());
        s.setDniProgenitor(dniP.trim());
        s.setRentaFamiliar(renta.trim());
        s.setNumComponentes(numComp.trim());

        frame.mostrarPantalla("RESUMEN");
    }
}
