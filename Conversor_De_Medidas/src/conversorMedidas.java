import java.util.Scanner;
public class conversorMedidas {
    public static void main(String[] args) throws Exception {
        ejercicio();
    }

    public static void ejercicio() {
        Scanner sc = new Scanner(System.in);
        System.out.println("------- ¡Bienvenido al conversor de medidas!--------\n");

        System.out.print("Ingrese candidad en metros (convercion a centimetros): ");
        int metros = sc.nextInt();
        double centimetros = metros * 100;
        System.out.printf("%d metros equivalen a %.2f centimetros.%n%n", metros, centimetros);

        System.out.print("Ingrese cantidad de kilogramos (convercion a libras): ");
        int kilogramos = sc.nextInt();
        double libras = kilogramos * 2.205;
        System.out.printf("%d kilogramos equivalen a %f libras.%n%n", kilogramos, libras);

        System.out.print("Ingrese la temperatura en grados celsius (convercion a grados fahrenheit): ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 1.8) + 32;
        System.out.printf("%.1f grados celsius equivalen a %.2f grados fahrenheit%n%n", celsius, fahrenheit);

        System.out.println("------ Converciones completadas. Gracias! ------");

        sc.close();
    
    }
}
