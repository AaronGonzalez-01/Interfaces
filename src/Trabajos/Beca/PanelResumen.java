package Trabajos.Beca;
import javax.swing.*;
import java.awt.*;

public class PanelResumen extends JPanel {

    private final SolicitudBecaFrame frame;
    private JTextArea txtResumen;

    public PanelResumen(SolicitudBecaFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(SolicitudBecaFrame.COLOR_FONDO);

        txtResumen = new JTextArea();
        txtResumen.setEditable(false);
        txtResumen.setBackground(SolicitudBecaFrame.COLOR_PANEL);
        txtResumen.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel barraBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        barraBotones.setBackground(SolicitudBecaFrame.COLOR_FONDO);

        JButton btnAnterior = new JButton("◀ Anterior");
        btnAnterior.addActionListener(e -> frame.mostrarPantalla("FINANCIEROS"));

        JButton btnGuardar = SolicitudBecaFrame.crearBotonPrincipal("Guardar XML");
        btnGuardar.addActionListener(e -> frame.guardarXml());

        barraBotones.add(btnAnterior);
        barraBotones.add(btnGuardar);

        JPanel contenido = SolicitudBecaFrame.crearPanelContenidoConTitulo(
                "Resumen y confirmación",
                new JScrollPane(txtResumen),
                barraBotones
        );

        add(contenido, BorderLayout.CENTER);
    }

    public void actualizarResumen() {
        SolicitudBeca s = frame.getSolicitud();
        StringBuilder sb = new StringBuilder();

        sb.append("DATOS PERSONALES\n");
        sb.append("Nombre: ").append(s.getNombre()).append("\n");
        sb.append("Apellidos: ").append(s.getApellidos()).append("\n");
        sb.append("DNI: ").append(s.getDni()).append("\n\n");

        sb.append("DATOS ACADEMICOS\n");
        sb.append("Centro: ").append(s.getCentroEstudios()).append("\n");
        sb.append("Titulación: ").append(s.getTitulacion()).append("\n");
        sb.append("Año: ").append(s.getAnio()).append("\n\n");

        sb.append("DATOS FINANCIEROS\n");
        sb.append("Nombre padre/madre: ").append(s.getNombreProgenitor()).append("\n");
        sb.append("DNI padre/madre: ").append(s.getDniProgenitor()).append("\n");
        sb.append("Renta total U.F.: ").append(s.getRentaFamiliar()).append("\n");
        sb.append("Nº componentes U.F.: ").append(s.getNumComponentes()).append("\n");

        txtResumen.setText(sb.toString());
    }
}
