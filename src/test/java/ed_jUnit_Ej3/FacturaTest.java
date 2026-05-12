package ed_jUnit_Ej3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class FacturaTest {
	@Test
    public void testTotalFacturaCorrecto() {
        Factura factura = new Factura();

        factura.meterProducto(new Producto("pan",   0.50f, 2)); 
        factura.meterProducto(new Producto("leche", 1.20f, 3)); 

        assertEquals(4.60f, factura.totalFactura(), 0.001f);
    }

    @Test
    public void testTotalFacturaFalla() {
        Factura factura = new Factura();

        factura.meterProducto(new Producto("pan",   0.50f, 2)); 
        factura.meterProducto(new Producto("leche", 1.20f, 3));
        assertEquals(99.99f, factura.totalFactura(), 0.001f);
    }
    @Test
    public void testAplicarIva() {
        Factura factura = new Factura();

        Producto p1 = new Producto("pan",   0.50f, 2);  // 1.00
        Producto p2 = new Producto("leche", 1.20f, 3);  // 3.60

        factura.meterProducto(p1);
        factura.meterProducto(p2);

        float totalSinIva = 1.00f + 3.60f;
        float iva = 21.0f;
        float esperado = totalSinIva * (1 + iva / 100);

        assertEquals(esperado, factura.aplicarIva(iva), 0.001f);
    }

}
