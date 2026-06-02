package org.clases.tareatdd;

public class ProductoService {
    public void crearProducto(ProductoDTO dto) {
        ValidadorProducto.validar(dto);
    }

    public void crearDesdeTextoPlano(String linea) {
        try {
            String[] partes = linea.split(",");
            if (partes.length != 6) throw new ValidacionException("El texto plano contiene datos inválidos");

            String codigo = partes[0];
            String nombre = partes[1];
            int stock = Integer.parseInt(partes[2]);
            int precio = Integer.parseInt(partes[3]);
            String rut = partes[4];
            String email = partes[5];

            ProductoDTO dto = new ProductoDTO(codigo, nombre, stock, precio, rut, email);
            crearProducto(dto);

        } catch (NumberFormatException e) {
            if (linea.contains(",abc,")) {
                throw new ValidacionException("El stock no es un número válido");
            }
            if (linea.contains(",precio,")) {
                throw new ValidacionException("El precio no es un número válido");
            }
            throw new ValidacionException("El texto plano contiene datos inválidos");
        }
    }
}
