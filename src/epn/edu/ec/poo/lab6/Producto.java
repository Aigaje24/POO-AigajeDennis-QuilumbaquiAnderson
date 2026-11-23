package epn.edu.ec.poo.lab6;
import java.util.Locale;

public class Producto {
	//atributos
	private String nombre; //referencia. Valor por defecto: null
	private double precio; //primitivos. Valor por defecto: 0.0
	protected int stock; //primitivos. Valor por defecto: 0 
	private static int creados=0; //variable tipo global contador de productos creados
	public static final double IVA = 0.15;
	
	
	//constructor por defecto: no tiene paràmetros de entrada
	public Producto() {
		// TODO Auto-generated constructor stub
		creados++;
	}
	
	
	//constructor personalizado con parámetros y cuerpo
	public Producto(String nombre, double precio, int stock) {
		// TODO Auto-generated constructor stub
		if (stock >= 0) {
			this.nombre = nombre;
			this.stock = stock;
			this.precio = precio;
			creados++;

		}
		if (stock < 0) {
		    throw new IllegalArgumentException("Stock inválido: " + stock);
		}
		//Excepciones
	}
	
	public Producto(String nombre, double precio){
		/*
		this.nombre = nombre;
		this.precio = precio;
		this.stock = 0;
		*/
		this(nombre,precio,0);
	}
	//metodo vender
	public boolean vender(int cantidad) {
		if (cantidad>0 && stock >= cantidad) {
			this.stock-=cantidad;
			return true;
		}
		return false;
	}
	//metodo calcularSubtotal
	public double calcularSubtotal(int cantidad) {
		return precio*cantidad;
	}
	public boolean reponerStock(int cantidad){
		if (cantidad > 0) {
			this.stock += cantidad;
			return true;
		}
		return false;
	}
	@Override //redefinir el metodo por defecto
	public String toString () {
		return String.format(Locale.US, "%s ($%.2f, stock %d)", nombre, precio, stock);
	}
	
	//metodo sin modificador de acceso 
	boolean probar (int cant) {
		return true;
	}
	
	public boolean isAvailable() {
		if (this.stock == 0) {
			return false; //producto agotado
		}
		else return true; //producto con disponibilidad
	}

	//getters y setters
	//getters.- consultar los atributos: nombre, stock, precio
	//setters.- actualizar los valores de los atributos: precio
	
	public double getPrecio() {
		return this.precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getNombre() {
		return this.nombre;
	}

	public int getStock() {
		return this.stock;
	}
	
	
	/*
	 * Migrado a catálogo
	public void getStockFromCatalog(Producto[] catalog) {
		for (Producto p:catalog) {
			System.out.println("Producto: "+p.nombre+" tiene "+p.stock+" unidades disponibles");
		}
	}
	*/
	
	public static int getCreados() {
		return creados;
	}
}