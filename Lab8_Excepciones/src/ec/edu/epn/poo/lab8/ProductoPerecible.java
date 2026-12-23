package ec.edu.epn.poo.lab8;

public class ProductoPerecible extends ProductoFisico {
    public static final double DESCUENTO_POR_VENCER = 0.30;   // 30 %
    public static final int DIAS_ALERTA = 3;

    private int diasParaVencer;              // lo propio del hijo

    public ProductoPerecible(String nombre, double precio, int stock,
                             int diasParaVencer) {
        super(nombre, precio, stock);        // el padre valida lo suyo
        if (diasParaVencer < 0) {            // el hijo valida lo suyo
            throw new IllegalArgumentException(
                    "Días inválidos: " + diasParaVencer);
        }
        this.diasParaVencer = diasParaVencer;
    }

    // Segundo constructor: sin stock inicial (Parte III)
    public ProductoPerecible(String nombre, double precio, int diasParaVencer) {
        this(nombre, precio, 0, diasParaVencer);
    }

    // Lab S8 · Parte IV: vender() ahora lanza una verificada. Aquí se
    // vende justo lo que hay, así que el fallo no debería ocurrir: si
    // ocurre, es un error de programación (no verificada)
    public void descartar() {
        if (getStock() == 0) {
            return;                          // nada que descartar
        }
        try {
            vender(getStock());
        } catch (StockInsuficienteException e) {
            throw new IllegalStateException(e);
        }
    }


    public int getDiasParaVencer() {
        return diasParaVencer;
    }

    public boolean estaPorVencer() {
        return diasParaVencer <= DIAS_ALERTA;
    }

    // Solución provisional (S6): un método aparte para el descuento
   /* public double calcularSubtotalConDescuento(int cantidad) {
        double subtotal = calcularSubtotal(cantidad);    // heredado
        if (estaPorVencer()) {
            return subtotal * (1 - DESCUENTO_POR_VENCER);
        }
        return subtotal;
    }*/
    @Override
    public double calcularSubtotal(int cantidad) {      // T mayúscula
        double subtotal = super.calcularSubtotal(cantidad);
        if (estaPorVencer()) {
            return subtotal * (1 - DESCUENTO_POR_VENCER);
        }
        return subtotal;
    }

    @Override
    public String toString() {
        return super.toString() + " · vence en " + diasParaVencer + " días";
    }

}
