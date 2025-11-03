import java.util.Scanner;

public class Operadores {
    public static void main(){
        // ejercicio1();
        // ejercicio2();
        // ejercicio3();
        // ejercicio4();
        ejercicio5();
    }
    public static void ejercicio1(){
        // Operadores aritmeticos + , - , * , / , %
        int numero1 = 45;
        int numero2 = 19;
        byte numero3 = 78;

        // Operaciones
        int suma = numero1 + numero3;
        int resta = numero2 - numero1;
        int multiplicacion = numero3 * numero2;
        double divicion1 = numero3 / numero1;
        int divicion2 = numero2 / numero3;
        int residuo = numero1 / numero3;

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("multiplicacion: " + multiplicacion);
        System.out.println("Divicion (double): " + divicion1);
        System.out.println("Divicion (int): " + divicion2);
        System.out.println("Modulo (residuo): " + residuo);
    }

    public static void ejercicio2(){
    // Operadores de acumulacion de incremento y decremento (prefijo y sufijo)
    int a = 10;
    int b = 10;
    System.out.println("===================== Incremento =======================");
    // Prefijo de incremento
    System.out.println("++a: " + ++a);
    // sufijo de incremento 
    System.out.println("b++: " + b++);
    // Despues
    System.out.println("Despues de haberse utilizado: " + b);

    System.out.println("======================= Decremento ======================");
    int c = 5;
    int d = 5;
    //Prefijo de decremento 
    System.out.println("--c: " + --c );
    //Sufijo de decremento 
    System.out.println("d--: " + d-- );
    // Despues
    System.out.println("d despues de haberse utilizado: " + d);
    }

    public static void ejercicio3(){
        //Operadores de asignacion compuesta 
        int numero4 = 60;
        int numero5 = 24;
        // ejemplo de suma compuesta numero4 = numero4 + numero5
        numero4 += numero5;
        // ejemplo de resta compuesta numero5 = numero5 - numero4
        numero5 -= numero4;
        // Ejemplo de multiplicacion compuesta numero4 = numero4 * numero5
        numero4 *= numero5;
        // Ejemplo de divicion compuesta numero4 = numero4 / numero5
        numero4 /= numero5;
        // Ejemplo de modulo (residuo) numero4 = numero4 % numero5
        numero4 %= numero5;

        System.out.println("Numero 4: " + numero4);
        System.out.println("Numero 5: " + numero5);
    }

    public static void ejercicio4() {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================== Formulario =======================\n");
        
        System.out.println("Ingrese su nombre completo: ");
        String nombreCompleto = sc.nextLine();
        
        System.out.println("Ingrese su ID: ");
        long id = sc.nextLong();
        
        System.out.println("Ingrese su salario: ");
        double salario = sc.nextDouble();
        sc.nextLine();

        System.out.println("Ciudad de residencia: ");
        String residencia = sc.nextLine();

        System.out.println("=================== Datos de el usuario =======================\n");

        System.out.println("Nombre completo: " + nombreCompleto);
        System.out.println("ID: " + id);
        System.out.println("Salario: " + salario);
        System.out.println("Residencia: " + residencia);

        sc.close();
    }
    public static void ejercicio5() {
        // En este ejercicio se usa el System.out.printf que se utiliza para imprimir texto con formato.
        String producto = "labtop";
        double precio = 2_500_000;
        int cantidad = 1;
        double subTotal = precio * cantidad;
        final double IVA = 0.19;

        // La forma de funcionamiento es poner las variables que se van a utilizar en el orden que se van a utilizar en el texto.
        // luego dentro de el texto poner los caracteres especiales, especificos para cada variable.

        System.out.printf("El producto es %s, el precio es %.2f y la cantidad del producto es %d , el subtotal de la compra es %.2f%n", producto, precio, cantidad, subTotal);

        // tambien se pueden hacer operaciones dentro de este printf , solo imprimiendo el resultado 
        System.out.printf("El total a pagar es: %.2f%n", subTotal + (subTotal * IVA) );
        
    }

}
