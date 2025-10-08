import java.util.Scanner;

public class TiendaRopa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion, cantidad;
        double precio = 0, subtotal = 0, descuento = 0, iva = 0, total = 0;
        double totalPagar = 0; // acumulador del total de todas las compras

        do {
            System.out.println("Menú de Compras:");
            System.out.println("1. Camisetas - $25.000");
            System.out.println("2. Pantalones - $45.000");
            System.out.println("3. Chaquetas - $65.000");
            System.out.println("4. Salir");
            System.out.print("Digite su opción: ");
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                System.out.print("Ingrese la cantidad: ");
                cantidad = sc.nextInt();

                // Asignar el precio según la opción
                switch (opcion) {
                    case 1:
                        precio = 25000;
                        break;
                    case 2:
                        precio = 45000;
                        break;
                    case 3:
                        precio = 65000;
                        break;
                }

                // Cálculos
                subtotal = precio * cantidad;

                if (cantidad >= 3 && cantidad <= 4) {
                    descuento = subtotal * 0.10;
                } else if (cantidad > 4) {
                    descuento = subtotal * 0.15;
                } else {
                    descuento = 0;
                }

                iva = subtotal * 0.19;
                total = subtotal - descuento + iva;

                // Mostrar resultados del producto
                System.out.println("------------------------------------");
                if (opcion == 1) System.out.println("Producto: Camisetas");
                if (opcion == 2) System.out.println("Producto: Pantalones");
                if (opcion == 3) System.out.println("Producto: Chaquetas");

                System.out.println("Subtotal: $" + subtotal);
                System.out.println("Descuento: $" + descuento);
                System.out.println("IVA (19%): $" + iva);
                System.out.println("Total producto: $" + total);
                System.out.println("------------------------------------");

                // Acumular el total general
                totalPagar += total;
            } 
            else if (opcion == 4) {
                System.out.println("Saliendo del programa...");
            } 
            else {
                System.out.println("Opción inválida, intente nuevamente.");
            }

        } while (opcion != 4);

        // Mostrar el total general de todas las compras
        System.out.println("=====================================");
        System.out.println("TOTAL GENERAL A PAGAR: $" + totalPagar);
        System.out.println("=====================================");

        sc.close(); // cerrar el Scanner
    }
}
