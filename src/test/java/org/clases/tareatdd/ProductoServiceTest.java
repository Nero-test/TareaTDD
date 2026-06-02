package org.clases.tareatdd;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ProductoServiceTest {

    private ProductoService servicio;

    @BeforeAll
    void inicializarSuite() {
        System.out.println("== Iniciando suite de pruebas ProductoService ==");
    }

    @AfterAll
    void finalizarSuite() {
        System.out.println("== Finalizando suite de pruebas ProductoService ==");
    }

    @BeforeEach
    void inicializarPrueba() {
        servicio = new ProductoService();
        System.out.println("-- Iniciando prueba --");
    }

    @AfterEach
    void finalizarPrueba() {
        System.out.println("-- Finalizando prueba --\n");
    }

    // Casos para el código del producto

    @Test
    void deberiaFallarSiCodigoNoEmpiezaConInicialNombre() {
        ProductoDTO dto = new ProductoDTO("X1011221226", "Jabon", 10, 1000, "16.827.524-1", "proveedor@moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El código no comienza con la inicial del nombre", ex.getMessage());
    }

    @Test
    void deberiaFallarSiCodigoNoTieneFormatoFechaHoraCorrecto() {
        ProductoDTO dto = new ProductoDTO("JXXX", "Jabon", 10, 1000, "16.827.524-1", "proveedor@moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El código no tiene un formato de fecha y hora válido", ex.getMessage());
    }

    // Casos para el nombre del producto

    @Test
    void deberiaFallarSiNombreEsMayorA30Caracteres() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Nombre de producto demasiado largo para validar", 10, 1000, "16.827.524-1", "proveedor@moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El nombre no debe superar los 30 caracteres", ex.getMessage());
    }

    @Test
    void deberiaAceptarNombreCon30Caracteres() {
        ProductoDTO dto = new ProductoDTO("N1011221226", "NombreValidoCon30Caracteres!!", 10, 1000, "16.827.524-2", "proveedor@moiko.com");
        assertDoesNotThrow(() -> servicio.crearProducto(dto));
    }

    @Test
    void deberiaAceptarNombreValidoConMenosDe30Caracteres() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon Copito", 10, 1000, "16.827.524-2", "proveedor@moiko.com");
        assertDoesNotThrow(() -> servicio.crearProducto(dto));
    }

    // Casos para el stock

    @Test
    void deberiaFallarSiStockEsNegativo() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", -5, 1000, "16.827.524-1", "proveedor@moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El stock debe ser un número positivo", ex.getMessage());
    }

    @Test
    void deberiaFallarSiStockNoEsNumerico() {
        String linea = "J1011221226,Jabon,abc,1000,16.827.524-1,proveedor@moiko.com";
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearDesdeTextoPlano(linea));
        assertEquals("El stock no es un número válido", ex.getMessage());
    }

    @Test
    void deberiaAceptarStockNumericoPositivo() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 5, 1000, "16.827.524-2", "proveedor@moiko.com");
        assertDoesNotThrow(() -> servicio.crearProducto(dto));
    }

    // Casos para el precio

    @Test
    void deberiaFallarSiPrecioEsNegativo() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 10, -100, "16.827.524-1", "proveedor@moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El precio debe ser un número positivo", ex.getMessage());
    }

    @Test
    void deberiaFallarSiPrecioNoEsNumerico() {
        String linea = "J1011221226,Jabon,10,precio,16.827.524-1,proveedor@moiko.com";
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearDesdeTextoPlano(linea));
        assertEquals("El precio no es un número válido", ex.getMessage());
    }

    @Test
    void deberiaAceptarPrecioNumericoValido() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 10, 1000, "16.827.524-2", "proveedor@moiko.com");
        assertDoesNotThrow(() -> servicio.crearProducto(dto));
    }

    // Casos para el rut del proveedor

    @Test
    void deberiaFallarSiRutTieneFormatoInvalido() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 10, 1000, "168275241", "proveedor@moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El RUT tiene un formato inválido", ex.getMessage());
    }

    @Test
    void deberiaFallarSiRutNoEsValido() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 10, 1000, "16.827.524-1", "proveedor@moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El RUT tiene un formato inválido o no es verificable", ex.getMessage());
    }

    @Test
    void deberiaAceptarRutValido() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 10, 1000, "16.827.524-2", "proveedor@moiko.com");
        assertDoesNotThrow(() -> servicio.crearProducto(dto));
    }

    // Casos para el email del proveedor

    @Test
    void deberiaFallarSiEmailTieneFormatoInvalido() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 10, 1000, "16.827.524-2", "proveedor#moiko.com");
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearProducto(dto));
        assertEquals("El correo del proveedor no es válido", ex.getMessage());
    }

    @Test
    void deberiaAceptarEmailValido() {
        ProductoDTO dto = new ProductoDTO("J1011221226", "Jabon", 10, 1000, "16.827.524-2", "proveedor@moiko.com");
        assertDoesNotThrow(() -> servicio.crearProducto(dto));
    }

    // Caso general: entrada completa desde texto plano

    @Test
    void deberiaFallarSiTextoPlanoTieneCamposInvalidos() {
        String linea = "X0000,NombreMuyLargoConErrores,apd,-1000,malrut,correo#mal.com";
        Exception ex = assertThrows(ValidacionException.class, () -> servicio.crearDesdeTextoPlano(linea));
        assertEquals("El texto plano contiene datos inválidos", ex.getMessage());
    }

    @Test
    void deberiaAceptarTextoPlanoValidoYCrearProducto() {
        String linea = "J1011221226,Jabon Copito,200,990,99.999.999-9,proveedor@copito.com";
        assertDoesNotThrow(() -> servicio.crearDesdeTextoPlano(linea));
    }
}
