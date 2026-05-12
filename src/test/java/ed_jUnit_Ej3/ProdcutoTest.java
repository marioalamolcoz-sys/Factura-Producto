package ed_jUnit_Ej3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ProdcutoTest {
	@Test
	 public void testNuevo() {
	Producto p = new Producto("pan", 0.50f, 1);
	 assertEquals("pan", p.getNombre());
     assertEquals(0.50f, p.getPrecio(), 0.001f);
     assertEquals(1, p.getCantidad());
 }
	 

 @Test
 public void testPrecioTotal() {
     Producto p = new Producto("leche", 1.20f, 3);

     float esperado = 1.20f * 3;
     assertEquals(esperado, p.precioTotal(), 0.001f);
 }

}
