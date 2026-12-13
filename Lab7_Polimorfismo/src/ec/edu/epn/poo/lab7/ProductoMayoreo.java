
package ec.edu.epn.poo.lab7;

public class ProductoMayoreo extends ProductoFisico {

    private final int unidadesMayoreo;
    private final double descuentoMayoreo;

    public ProductoMayoreo(String nombre, double precio, int stock,
            int unidadesMayoreo, double descuentoMayoreo) {

        super(nombre, precio, stock);

        if (unidadesMayoreo < 2) {
            throw new IllegalArgumentException(
                    "Las unidades de mayoreo deben ser al menos 2");
        }

        if (descuentoMayoreo <= 0 || descuentoMayoreo >= 1) {
            throw new IllegalArgumentException(
                    "El descuento debe estar entre 0 y 1");
        }

        this.unidadesMayoreo = unidadesMayoreo;
        this.descuentoMayoreo = descuentoMayoreo;
    }

    @Override
    public double calcularSubtotal(int cantidad) {

        double subtotal = super.calcularSubtotal(cantidad);

        if (cantidad >= unidadesMayoreo) {
            return subtotal * (1 - descuentoMayoreo);
        }

        return subtotal;
    }
}
