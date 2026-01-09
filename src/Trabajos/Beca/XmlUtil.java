package Trabajos.Beca;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class XmlUtil {

    public static void guardarSolicitudComoXml(SolicitudBeca s, File fichero) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.newDocument();

        Element root = doc.createElement("solicitudBeca");
        doc.appendChild(root);


        Element datosPersonales = doc.createElement("datosPersonales");
        root.appendChild(datosPersonales);

        crearElemento(doc, datosPersonales, "nombre", s.getNombre());
        crearElemento(doc, datosPersonales, "apellidos", s.getApellidos());
        crearElemento(doc, datosPersonales, "dni", s.getDni());
        crearElemento(doc, datosPersonales, "direccion", s.getDireccion());
        crearElemento(doc, datosPersonales, "correo", s.getCorreo());
        crearElemento(doc, datosPersonales, "telefono", s.getTelefono());
        crearElemento(doc, datosPersonales, "fechaNacimiento", s.getFechaNacimiento());


        Element datosAcademicos = doc.createElement("datosAcademicos");
        root.appendChild(datosAcademicos);

        crearElemento(doc, datosAcademicos, "centroEstudios", s.getCentroEstudios());
        crearElemento(doc, datosAcademicos, "titulacion", s.getTitulacion());
        crearElemento(doc, datosAcademicos, "anio", s.getAnio());


        Element datosFinancieros = doc.createElement("datosFinancieros");
        root.appendChild(datosFinancieros);

        crearElemento(doc, datosFinancieros, "nombreProgenitor", s.getNombreProgenitor());
        crearElemento(doc, datosFinancieros, "dniProgenitor", s.getDniProgenitor());
        crearElemento(doc, datosFinancieros, "rentaFamiliar", s.getRentaFamiliar());
        crearElemento(doc, datosFinancieros, "numComponentes", s.getNumComponentes());

        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(fichero);
        transformer.transform(source, result);
    }

    private static void crearElemento(Document doc, Element padre, String nombre, String valor) {
        Element e = doc.createElement(nombre);
        e.setTextContent(valor != null ? valor : "");
        padre.appendChild(e);
    }
}

