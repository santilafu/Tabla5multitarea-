public class Tabla5 {
    public static void main(String[] args) {

        Thread hiloPrincipal = Thread.currentThread();

        System.out.println("Antes de empezar: " + hiloPrincipal);

        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("El hilo fue interrumpido.");
            }
        }

        hiloPrincipal.setName("Hilo-Principal-Tabla5");
        hiloPrincipal.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Al final del programa: " + hiloPrincipal);
    }
}
