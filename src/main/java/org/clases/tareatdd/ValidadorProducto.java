package org.clases.tareatdd;

public class ValidadorProducto {

    public static void validar(ProductoDTO dto) {
        validarNombre(dto.nombre());
        validarCodigo(dto.codigo(), dto.nombre());
        validarStock(dto.stock());
        validarPrecio(dto.precio());
        validarRut(dto.rut());
        validarEmail(dto.email());
    }

    private static void validarNombre(String nombre) {
        if (nombre.length() > 30) {
            throw new ValidacionException("El nombre no debe superar los 30 caracteres");
        }
    }

    private static void validarCodigo(String codigo, String nombre) {
        if (!codigo.substring(0, 1).equalsIgnoreCase(nombre.substring(0, 1))) {
            throw new ValidacionException("El código no comienza con la inicial del nombre");
        }
        String resto = codigo.substring(1);
        if (!resto.matches("\\d{10}")) {
            throw new ValidacionException("El código no tiene un formato de fecha y hora válido");
        }
    }

    private static void validarStock(int stock) {
        if (stock < 0) {
            throw new ValidacionException("El stock debe ser un número positivo");
        }
    }

    private static void validarPrecio(int precio) {
        if (precio < 0) {
            throw new ValidacionException("El precio debe ser un número positivo");
        }
    }

    private static void validarRut(String rut) {
        if (!rut.matches("\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]")) {
            throw new ValidacionException("El RUT tiene un formato inválido");
        }
        if (!verificarRut(rut)) {
            throw new ValidacionException("El RUT tiene un formato inválido o no es verificable");
        }
    }

    private static void validarEmail(String email) {
        if (!email.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            throw new ValidacionException("El correo del proveedor no es válido");
        }
    }

    private static boolean verificarRut(String rut) {
        try {
            String[] partes = rut.split("-");
            String numero = partes[0].replace(".", "");
            String digito = partes[1].toLowerCase();

            int suma = 0;
            int factor = 2;
            for (int i = numero.length() - 1; i >= 0; i--) {
                suma += Character.getNumericValue(numero.charAt(i)) * factor;
                factor = factor == 7 ? 2 : factor + 1;
            }
            int dvEsperado = 11 - (suma % 11);
            String dvCalculado = switch (dvEsperado) {
                case 10 -> "k";
                case 11 -> "0";
                default -> String.valueOf(dvEsperado);
            };
            return digito.equals(dvCalculado);
        } catch (Exception e) {
            return false;
        }
    }
}
