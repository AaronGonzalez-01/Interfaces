package Trabajos.Beca;

import javax.swing.*;
import java.awt.*;

public class PanelDatosAcademicos extends JPanel {

    private final SolicitudBecaFrame frame;

    private JTextField txtCentro;
    private JTextField txtTitulacion;
    private JTextField txtAnio;

    public PanelDatosAcademicos(SolicitudBecaFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(SolicitudBecaFrame.COLOR_FONDO);

        txtCentro = new JTextField();
        txtTitulacion = new JTextField();
        txtAnio = new JTextField();

        JLabel[] labels = {
                new JLabel("Centro de estudios:"),
                new JLabel("Titulación:"),
                new JLabel("Año:")
        };

        JComponent[] fields = {
                txtCentro,
                txtTitulacion,
                txtAnio
        };

        JPanel formulario = SolicitudBecaFrame.crearFormulario(labels, fields);

        JPanel barraBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        barraBotones.setBackground(SolicitudBecaFrame.COLOR_FONDO);

        JButton btnAnterior = new JButton("◀ Anterior");
        btnAnterior.addActionListener(e -> frame.mostrarPantalla("PERSONALES"));

        JButton btnSiguiente = SolicitudBecaFrame.crearBotonPrincipal("Siguiente ▶");
        btnSiguiente.addActionListener(e -> onSiguiente());

        barraBotones.add(btnAnterior);
        barraBotones.add(btnSiguiente);

        JPanel contenido = SolicitudBecaFrame.crearPanelContenidoConTitulo(
                "Datos académicos",
                formulario,
                barraBotones
        );

        add(contenido, BorderLayout.CENTER);
    }

    private void onSiguiente() {
        String centro = txtCentro.getText();
        String titulacion = txtTitulacion.getText();
        String anio = txtAnio.getText();

        if (centro == null || centro.isBlank()
                || titulacion == null || titulacion.isBlank()
                || anio == null || anio.isBlank()) {
            JOptionPane.showMessageDialog(this,
                    "Centro, titulación y año son obligatorios.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Validador.esEnteroPositivo(anio)) {
            JOptionPane.showMessageDialog(this,
                    "El año debe ser un número entero positivo.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        SolicitudBeca s = frame.getSolicitud();
        s.setCentroEstudios(centro.trim());
        s.setTitulacion(titulacion.trim());
        s.setAnio(anio.trim());

        frame.mostrarPantalla("FINANCIEROS");
    }
}
