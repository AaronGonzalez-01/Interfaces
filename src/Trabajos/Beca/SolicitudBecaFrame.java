package Trabajos.Beca;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class SolicitudBecaFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardPanel;

    private SolicitudBeca solicitud;

    PanelDatosPersonales panelDatosPersonales;
    PanelDatosAcademicos panelDatosAcademicos;
    PanelDatosFinancieros panelDatosFinancieros;
    PanelResumen panelResumen;


    public static final Color COLOR_FONDO = new Color(245, 247, 250);   // gris muy claro
    public static final Color COLOR_PANEL = new Color(228, 235, 245);   // azul grisáceo
    public static final Color COLOR_BOTON = new Color(76, 132, 201);    // azul
    public static final Color COLOR_BOTON_TEXTO = Color.WHITE;          // blanco
    public static final Color COLOR_TITULO = new Color(45, 62, 80);     // azul oscuro

    public SolicitudBecaFrame() {
        super("Solicitud de Beca");
        this.solicitud = new SolicitudBeca();


        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        getContentPane().setBackground(COLOR_FONDO);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cardPanel.setBackground(COLOR_FONDO);

        panelDatosPersonales = new PanelDatosPersonales(this);
        panelDatosAcademicos = new PanelDatosAcademicos(this);
        panelDatosFinancieros = new PanelDatosFinancieros(this);
        panelResumen = new PanelResumen(this);

        cardPanel.add(panelDatosPersonales, "PERSONALES");
        cardPanel.add(panelDatosAcademicos, "ACADEMICOS");
        cardPanel.add(panelDatosFinancieros, "FINANCIEROS");
        cardPanel.add(panelResumen, "RESUMEN");

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(cardPanel, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
    }

    public void mostrarPantalla(String nombre) {
        cardLayout.show(cardPanel, nombre);
        if ("RESUMEN".equals(nombre)) {
            panelResumen.actualizarResumen();
        }
    }

    public SolicitudBeca getSolicitud() {
        return solicitud;
    }

    public void guardarXml() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new File("solicitud_beca.xml"));
            int opcion = chooser.showSaveDialog(this);
            if (opcion == JFileChooser.APPROVE_OPTION) {
                XmlUtil.guardarSolicitudComoXml(solicitud, chooser.getSelectedFile());
                JOptionPane.showMessageDialog(this, "XML guardado correctamente.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al guardar XML: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static JButton crearBotonPrincipal(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(COLOR_BOTON);
        b.setForeground(COLOR_BOTON_TEXTO);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        return b;
    }

    public static JPanel crearPanelContenidoConTitulo(String titulo, JComponent contenido, JComponent barraBotones) {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(COLOR_FONDO);

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 18f));
        lblTitulo.setForeground(COLOR_TITULO);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_FONDO);
        header.add(lblTitulo, BorderLayout.WEST);

        JPanel contenidoWrapper = new JPanel(new BorderLayout());
        contenidoWrapper.setBackground(COLOR_PANEL);
        contenidoWrapper.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        contenidoWrapper.add(contenido, BorderLayout.CENTER);

        panel.add(header, BorderLayout.NORTH);
        panel.add(contenidoWrapper, BorderLayout.CENTER);
        if (barraBotones != null) {
            JPanel southWrapper = new JPanel(new BorderLayout());
            southWrapper.setBackground(COLOR_FONDO);
            southWrapper.add(barraBotones, BorderLayout.EAST);
            panel.add(southWrapper, BorderLayout.SOUTH);
        }

        return panel;
    }

    public static JPanel crearFormulario(JLabel[] labels, JComponent[] fields) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_PANEL);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0;
            gbc.anchor = GridBagConstraints.EAST;
            labels[i].setForeground(new Color(70, 70, 70));
            panel.add(labels[i], gbc);

            gbc.gridx = 1;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            panel.add(fields[i], gbc);
        }
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SolicitudBecaFrame().setVisible(true));
    }
}
