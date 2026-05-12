package ed_jUnit_Ej3;

import java.util.Vector;

public class Factura{
	private Vector<Producto>productos;

	 public Factura() {
	        this.productos = new Vector<>();
	    }
	public void meterProducto(Producto p) {
			productos.add(p);
	}
	public float totalFactura() {
		float precioTotal =0;
		for(Producto p : productos) {
			precioTotal += p.precioTotal();
		}
		return precioTotal;
		
		
	}
	 public float aplicarIva(float iva) {
	        return totalFactura() * (1 + iva / 100);
	    }
	

}
