import java.util.Scanner;
public class calculadora_IMC {
    public static void main(String[] args) throws Exception {
        ejecutar();
    }
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("---- Calculadora de IMC ----\n");
        
        //Nombre completo de el usuario
        System.out.print("Nombre completo: ");
        String nombreCompleto = sc.nextLine();

        //Datos de el usuario
        System.out.print("Ingrese su peso (kilogramos): ");
        double kilogramos = sc.nextDouble();
        System.out.print("Ingrese su altura (Metros): ");
        double altura = sc.nextDouble();
        sc.nextLine();

        // Calcular IMC
        double imc = kilogramos / (altura * altura);

        //Condiciones de el IMC utilizando booleanos
        boolean condicion1 = imc <= 18.5;
        boolean condicion2 = imc >= 18.5 && imc < 25;
        boolean condicion3 = imc >= 25 && imc < 30;
        boolean condicion4 = imc >= 30;

        // Resultados finales 
        System.out.println("\n" + "---- Datos de el usuario ----\n");
        System.out.println("Nombre de el usuario: " + nombreCompleto);
        System.out.printf("Su IMC es: %.2f%n%n", imc);

        // Que dice tu IMC sobre ti
        System.out.println("---- Que dice tu IMC sobre ti ----");
        System.out.println("¿Tu IMC es menor que 18.5?(Bajo peso): " + condicion1);
        System.out.println("¿Tu IMC esta entre 18.5 y menor que 25?(Peso Normal): " + condicion2);
        System.out.println("¿Tu IMC esta entre 25 y menor que 30? (Sobrepeso): " + condicion3);
        System.out.println("¿Tu IMC es mayor o igual que 30? (Obesidad): " + condicion4);
        
        sc.close();
    }
}
