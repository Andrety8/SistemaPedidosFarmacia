package sistemapedidosfarmacia;

public class ValidadorPedido {

    public static String validar(String nombre, String tipo, String cantidad,
                                 String distribuidor, boolean principal, boolean secundaria) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre del medicamento no puede estar vacío.";
        }

        for (int i = 0; i < nombre.length(); i++) {
            char c = nombre.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != ' ') {
                return "El nombre del medicamento solo puede contener letras, números y espacios.";
            }
        }

        if (tipo == null || tipo.equals("-- Seleccione un tipo --")) {
            return "Debe seleccionar un tipo de medicamento.";
        }

        try {
            int num = Integer.parseInt(cantidad.trim());
            if (num <= 0) {
                return "La cantidad debe ser un número entero positivo.";
            }
        } catch (NumberFormatException e) {
            return "La cantidad debe ser un número entero válido.";
        }

        if (distribuidor == null || distribuidor.isEmpty()) {
            return "Debe seleccionar un distribuidor.";
        }

        if (!principal && !secundaria) {
            return "Debe seleccionar al menos una sucursal.";
        }

        return null;
    }
}