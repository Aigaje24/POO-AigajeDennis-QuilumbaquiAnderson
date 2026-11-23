package epn.edu.ec.poo.lab6;

public class pruebaHerencia {

	public pruebaHerencia() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		
		ProductoPerecible y = new ProductoPerecible("Yogur", 1.20, 8, 2);
        System.out.println(y.vender(3));            // heredado
        System.out.println(y.getStock());           // heredado
        System.out.println(y);                      // toString() heredado
        System.out.println(Producto.getCreados());  // static compartido

        y.vender(y.getStock());
        System.out.println(y.getStock());
        
        ProductoPerecible m = new ProductoPerecible("leche", 0.9, 5);
        System.out.println(m.vender(3));            // heredado
        System.out.println(m.getStock());           // heredado
        System.out.println(m);                      // toString() heredado
        
        
        

	}
	


}
