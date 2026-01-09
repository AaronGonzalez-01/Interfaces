package Trabajos.Beca;
import java.util.regex.Pattern;

public class Validador {


    private static final Pattern EMAIL_REGEX =
            Pattern.compile("^.+@.+\\..+$");


    private static final Pattern DNI_REGEX =
            Pattern.compile("^[0-9]{8}[A-Za-z]$");


    private static final Pattern NIE_REGEX =
            Pattern.compile("^[XYZxyz][0-9]{7}[A-Za-z]$");

    public static boolean esEmailValido(String email) {
        return email != null && EMAIL_REGEX.matcher(email.trim()).matches();
    }

    public static boolean esDniONieValido(String doc) {
        if (doc == null) return false;
        String t = doc.trim();
        return DNI_REGEX.matcher(t).matches() || NIE_REGEX.matcher(t).matches();
    }

    public static boolean esEnteroPositivo(String valor) {
        if (valor == null) return false;
        try {
            int n = Integer.parseInt(valor.trim());
            return n > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean esNumeroDecimalPositivo(String valor) {
        if (valor == null) return false;
        try {
            double d = Double.parseDouble(valor.trim().replace(",", "."));
            return d >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}


