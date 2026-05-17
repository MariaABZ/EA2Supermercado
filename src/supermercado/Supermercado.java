package supermercado;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * @author María Alejandra
 */
public class Supermercado {
    public static void main(String[] args) throws InterruptedException {
        Producto leche = new Producto("Leche", 3500);
        Producto pan = new Producto("Pan", 2000);
        Producto arroz = new Producto("Arroz", 4500);
        Producto huevos = new Producto("Huevos", 8000);
        Producto jugo = new Producto("Jugo", 3000);
        Producto cafe = new Producto("Café", 5000);

        Cliente cliente1 = new Cliente("Carlos");
        cliente1.agregarProducto(leche);
        cliente1.agregarProducto(pan);
        cliente1.agregarProducto(arroz);

        Cliente cliente2 = new Cliente("Ana");
        cliente2.agregarProducto(huevos);
        cliente2.agregarProducto(jugo);

        Cliente cliente3 = new Cliente("Luis");
        cliente3.agregarProducto(cafe);
        cliente3.agregarProducto(pan);
        cliente3.agregarProducto(leche);
        cliente3.agregarProducto(huevos);

        Cajera cajera1 = new Cajera("Cajera 1", cliente1);
        Cajera cajera2 = new Cajera("Cajera 2", cliente2);
        Cajera cajera3 = new Cajera("Cajera 3", cliente3);

        System.out.println("====== SUPERMERCADO INICIANDO ======");
        long tiempoInicio = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(3);
        executor.execute(cajera1);
        executor.execute(cajera2);
        executor.execute(cajera3);

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        long tiempoFin = System.currentTimeMillis();
        System.out.println("\n====== TIEMPO TOTAL DEL SUPERMERCADO: " + 
                          (tiempoFin - tiempoInicio) + "ms ======");
    }
}
    
