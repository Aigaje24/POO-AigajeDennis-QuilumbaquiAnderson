
package epn.edu.ec.poo.lab6;

import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {

    private Producto[] catalogo;
    private int[] carrito;

    public CajaRegistradora() {

        cargarCatalogoInicial();

        // El carrito tiene una posición por cada producto
        carrito = new int[catalogo.length];
    }

    private void cargarCatalogoInicial() {

        catalogo = new Producto[] {
            new Producto("Cuaderno", 2.50, 15),       // 1
            new Producto("Boligrafo", 0.80, 30),       // 2
            new Producto("Mochila", 18.00, 10),        // 3
            new Producto("Calculadora", 6.20, 12),     // 4
            new Producto("Regla", 1.10, 25),           // 5
            new ProductoPerecible("Yogur", 1.20, 8, 2) // 6
        };

    }

    public void listarCatalogo() {

        System.out.println("\n--- CATALOGO DE PRODUCTOS ---");

        for (int i = 0; i < catalogo.length; i++) {

            Producto p = catalogo[i];

            System.out.printf(Locale.US,
                    "%d. %s - $%.2f (Stock: %d)%n",
                    i + 1,
                    p.getNombre(),
                    p.getPrecio(),
                    p.getStock());
        }
    }

    public void agregarProducto(Scanner sc) {

        int indice = leerEntero(sc, "Ingrese numero de producto: ") - 1;

        if (indice < 0 || indice >= catalogo.length) {
            System.out.println("Producto no valido.");
            return;
        }

        Producto seleccionado = catalogo[indice];

        int cantidad = leerEntero(sc, "Ingrese cantidad: ");

        if (seleccionado.vender(cantidad)) {

            carrito[indice] += cantidad;

            System.out.printf(Locale.US,
                    "Agregado: %d x %s%n",
                    cantidad,
                    seleccionado.getNombre());

        } else {

            System.out.println(
                    "No se pudo agregar (cantidad invalida o stock insuficiente).");
        }
    }

    public void mostrarRecibo() {

        double subtotal = 0.0;
        double descuento = 0.0;

        System.out.println("\n========== RECIBO ==========");

        for (int i = 0; i < catalogo.length; i++) {

            Producto p = catalogo[i];

            if (carrito[i] > 0) {

                double linea;

                // Si es un producto perecible, aplica su descuento
                if (p instanceof ProductoPerecible pp) {

                    linea = pp.calcularSubtotalConDescuento(carrito[i]);

                } else {

                    linea = p.calcularSubtotal(carrito[i]);

                }

                subtotal += linea;

                System.out.printf(Locale.US,
                        "%d x %-12s $%.2f%n",
                        carrito[i],
                        p.getNombre(),
                        linea);
            }
        }

        double baseImponible = subtotal - descuento;

        double iva = baseImponible * Producto.IVA;

        double total = baseImponible + iva;

        System.out.println("----------------------------");

        System.out.printf(Locale.US, "Subtotal : $%.2f%n", subtotal);
        System.out.printf(Locale.US, "Descuento: $%.2f%n", descuento);
        System.out.printf(Locale.US, "IVA (15%%): $%.2f%n", iva);
        System.out.printf(Locale.US, "TOTAL    : $%.2f%n", total);

        System.out.println("============================");
    }

    private int leerEntero(Scanner sc, String mensaje) {

        while (true) {

            System.out.print(mensaje);

            if (sc.hasNextInt()) {

                int valor = sc.nextInt();

                return valor;

            } else {

                String invalido = sc.next();

                System.out.println(
                        "Entrada invalida ('" + invalido + "'). Intente de nuevo.");
            }
        }
    }

    public void ejecutar() {

        Scanner sc = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n=== CAJA REGISTRADORA ===");
            System.out.println("1. Listar productos");
            System.out.println("2. Agregar producto al carrito");
            System.out.println("3. Mostrar recibo");
            System.out.println("0. Salir");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {

                case 1 -> listarCatalogo();

                case 2 -> agregarProducto(sc);

                case 3 -> mostrarRecibo();

                case 0 -> System.out.println("Saliendo del sistema...");

                default -> System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    public static void main(String[] args) {

        new CajaRegistradora().ejecutar();

    }
}
