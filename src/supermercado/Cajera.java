package supermercado;

/**
 * @author María Alejandra
 */
public class Cajera implements Runnable {
    private String nombre;
    private Cliente cliente;

    public Cajera(String nombre, Cliente cliente) {
        this.nombre = nombre;
        this.cliente = cliente;
    }

    @Override
    public void run() {
        System.out.println("\n=== Cajera " + nombre + 
                          " atendiendo a: " + cliente.getNombre() + " ===");
        
        long tiempoInicio = System.currentTimeMillis();
        double total = 0;

        for (Producto p : cliente.getProductos()) {
            try {
                long tiempoProductoInicio = System.currentTimeMillis();
                Thread.sleep(500);
                long tiempoProductoFin = System.currentTimeMillis();
                
                total += p.getPrecio();
                System.out.println("  Producto: " + p.getNombre() + 
                                 " - $" + String.format("%.2f", p.getPrecio()) +
                                 " | Tiempo: " + (tiempoProductoFin - tiempoProductoInicio) + "ms");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        long tiempoFin = System.currentTimeMillis();
        System.out.println("  Total cliente " + cliente.getNombre() + 
                          ": $" + String.format("%.2f", total));
        System.out.println("  Tiempo total de cobro: " + 
                          (tiempoFin - tiempoInicio) + "ms");
    }
}