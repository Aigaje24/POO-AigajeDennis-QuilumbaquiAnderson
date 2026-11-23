package epn.edu.ec.poo.lab6;
public class PruebaDigital {

    public static void main(String[] args) {

        ProductoDigital tarjeta = new ProductoDigital("Tarjeta de regalo", 10.00, "ABC123");

        System.out.println(tarjeta);

        System.out.println("¿Está agotado? " + tarjeta.isAvailable());

        System.out.println("¿Se puede vender? " + tarjeta.vender(1));

        tarjeta.reponerStock(1000);

        System.out.println("¿Se puede vender después de reponer? "
                + tarjeta.vender(1));

        System.out.println(tarjeta);
    }
}
