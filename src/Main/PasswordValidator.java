public class PasswordValidator {

    public static String clasificarContrasena(String password) {
        if (password.length() < 8) return "Insegura";

        boolean tieneNumero = false, tieneMayuscula = false;

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) tieneNumero = true;
            if (Character.isUpperCase(c)) tieneMayuscula = true;
            if (tieneNumero && tieneMayuscula) break;
        }

        if (tieneNumero && tieneMayuscula) return "Fuerte";
        if (tieneNumero) return "Moderada";
        return "Insegura";
    }
}
