package ec.edu.epn.poo.lab8;

public class PruebaPerecible {
    static int ok = 0;
    static int fallas = 0;

    static void verificar(String caso, boolean condicion) {
        if (condicion) {
            ok++;
            System.out.println("OK     " + caso);
        } else {
            fallas++;
            System.out.println("FALLA  " + caso);
        }
    }

    public static void main(String[] args) {
        int antes = Producto.getCreados();
        ProductoPerecible y = new ProductoPerecible("Yogur", 1.20, 8, 2);
        ProductoPerecible q = new ProductoPerecible("Queso", 4.50, 5, 10);

     // Lo heredado funciona sin escribirlo de nuevo (Lab S8: ahora con excepciones)
        boolean lanzo = false;
        try {
            y.vender(3);
        } catch (StockInsuficienteException e) {
            lanzo = true;
        }
        verificar("1. el yogur hereda vender(3)", !lanzo);
        verificar("2. el stock del yogur baja a 5", y.getStock() == 5);
        boolean lanzo99 = false;
        try {
            y.vender(99);
        } catch (StockInsuficienteException e) {
            lanzo99 = true;
        }
        verificar("3. vender(99) lanza StockInsuficienteException (regla del padre)",
                lanzo99);


        // TODO 1: casos 4 y 5. estaPorVencer() es true para el yogur
        //         (2 días) y false para el queso (10 días)
        verificar("4. el yogur está por vencer", y.estaPorVencer());
        verificar("5. el queso no está por vencer", !q.estaPorVencer());

        // TODO 2: casos 6 y 7. subtotal con descuento:
        //         2 yogures = 1.68 (30 %); 2 quesos = 9.00 (sin descuento)
        verificar("6. 2 yogures con descuento = 1.68",
                Math.abs(y.calcularSubtotal(2) - 1.68) < 1e-9);
        verificar("7. 2 quesos sin descuento = 9.00",
                Math.abs(q.calcularSubtotal(2) - 9.00) < 1e-9);

        // TODO 3: caso 8. días negativos lanzan IllegalArgumentException
        //         (crear una "Leche" con 0.90, 10 y -1 dentro de un try)
        //oolean lanzo = false;
        try {
            new ProductoPerecible("Leche", 0.90, 10, -1);
        } catch (IllegalArgumentException e) {
            lanzo = true;
        }
        verificar("8. días negativos lanzan excepción", lanzo);

        // TODO 4: caso 9. stock negativo también lanza: lo valida el padre
        //         (crear una "Leche" con 0.90, -5 y 3 dentro de un try)
        boolean lanzoPadre = false;
        try {
            new ProductoPerecible("Leche", 0.90, -5, 3);
        } catch (IllegalArgumentException e) {
            lanzoPadre = true;
        }
        verificar("9. stock negativo lanza excepción (valida Producto)", lanzoPadre);

        verificar("10. getCreados() sum� 4 (yogur, queso y las dos leches)",
                Producto.getCreados() == antes + 4);

        System.out.printf("%n%d OK · %d FALLA%n", ok, fallas);
    }
}

