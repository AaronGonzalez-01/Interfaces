package Trabajos.Beca;

import javax.swing.*;
import java.awt.*;

public class PanelDatosPersonales extends JPanel {

    private final SolicitudBecaFrame frame;

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtDni;
    private JTextField txtDireccion;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JTextField txtFechaNacimiento;

    public PanelDatosPersonales(SolicitudBecaFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(SolicitudBecaFrame.COLOR_FONDO);

        // Campos
        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtDni = new JTextField();
        txtDireccion = new JTextField();
        txtCorreo = new JTextField();
        txtTelefono = new JTextField();
        txtFechaNacimiento = new JTextField();

        JLabel[] labels = {
                new JLabel("Nombre:"),
                new JLabel("Apellidos:"),
                new JLabel("DNI/NIE:"),
                new JLabel("Dirección:"),
                new JLabel("Correo electrónico:"),
                new JLabel("Teléfono:"),
                new JLabel("Fecha nacimiento:")
        };

        JComponent[] fields = {
                txtNombre,
                txtApellidos,
                txtDni,
                txtDireccion,
                txtCorreo,
                txtTelefono,
                txtFechaNacimiento
        };

        JPanel formulario = SolicitudBecaFrame.crearFormulario(labels, fields);

        // Botones
        JPanel barraBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        barraBotones.setBackground(SolicitudBecaFrame.COLOR_FONDO);

        JButton btnSiguiente = SolicitudBecaFrame.crearBotonPrincipal("Siguiente ▶");
        btnSiguiente.addActionListener(e -> onSiguiente());

        barraBotones.add(btnSiguiente);

        JPanel contenido = SolicitudBecaFrame.crearPanelContenidoConTitulo(
                "Datos personales",
                formulario,
                barraBotones
        );

        add(contenido, BorderLayout.CENTER);
    }

    private void onSiguiente() {
        String nombre = txtNombre.getText();
        String apellidos = txtApellidos.getText();
        String dni = txtDni.getText();
        String correo = txtCorreo.getText();

        if (nombre == null || nombre.isBlank()
                || apellidos == null || apellidos.isBlank()
                || dni == null || dni.isBlank()
                || correo == null || correo.isBlank()) {
            JOptionPane.showMessageDialog(this,
                    "Nombre, apellidos, DNI/NIE y correo son obligatorios.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Validador.esDniONieValido(dni)) {
            JOptionPane.showMessageDialog(this,
                    "El DNI/NIE no tiene un formato válido.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Validador.esEmailValido(correo)) {
            JOptionPane.showMessageDialog(this,
                    "El correo electrónico debe tener un '@' y un dominio válido.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Guardar
        SolicitudBeca s = frame.getSolicitud();
        s.setNombre(nombre.trim());
        s.setApellidos(apellidos.trim());
        s.setDni(dni.trim());
        s.setDireccion(txtDireccion.getText().trim());
        s.setCorreo(correo.trim());
        s.setTelefono(txtTelefono.getText().trim());
        s.setFechaNacimiento(txtFechaNacimiento.getText().trim());

        frame.mostrarPantalla("ACADEMICOS");
    }
}
