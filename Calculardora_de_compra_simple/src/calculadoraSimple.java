import java.util.Scanner;
public class calculadoraSimple {
    public static void main(String[] args) throws Exception {
        calculadora();
    }
    public static void calculadora() {
        Scanner sc = new Scanner(System.in);
        final double IMPUESTO = 0.19;

        System.out.println("====== Calculadora Simple ======\n");
        System.out.print("Nombre de el articulo: ");
        String articulo = sc.nextLine();
        System.out.print("Precio unitario de cada articulo: ");
        double PrecioUnitario = sc.nextDouble();
        System.out.print("Cantidad de articulos comprados: ");
        int cantidadArticulos = sc.nextInt();
        sc.nextLine();

        double subTotal = PrecioUnitario * cantidadArticulos;
        double montoImpuesto = subTotal * IMPUESTO; 
        double totalCompra = subTotal + montoImpuesto; 
        
        // datos de la compra 
        System.out.println("====== Recibo ======\n");
        System.out.printf("Nombre de el articulo: %s%n",articulo);
        System.out.printf("Precio unitario de el articulo: %.2f%n",PrecioUnitario);
        System.out.printf("Cantidad de articulos: %d%n",cantidadArticulos);
        System.out.printf("Subtotal de la compra (antes de impuestos): %.2f%n",subTotal);
        System.out.printf("Total a pagar por la compra: %.2f%n",totalCompra);
        System.out.print("Cantidad de dinero la que va a pagar: ");
        double dineroPagado = sc.nextDouble();
        System.out.println("");

        double cantidadRegresada = dineroPagado - totalCompra;

        System.out.println("======= Gracias por su compra! =======\n");
        System.out.printf("Su cambio es: %.2f",cantidadRegresada);

        sc.close();
    }
}
