package ed_jUnit_Ej3;

public class Producto {
	public String name;
	public float precio;
	public int cantidad;
	public Producto(String name, float precio, int cantidad) {
		this.name = name;
		this.precio = precio;
		this.cantidad = cantidad;
	}
	public String getNombre() {
        return name;
    }

    public float getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

	public float precioTotal() {
		return  cantidad * precio;
	}
	@Override
	public String toString() {
		return "Prodcuto name=" + name + ", precio=" + precio + ", cantidad=" + cantidad;
	}
	
	
	

}
