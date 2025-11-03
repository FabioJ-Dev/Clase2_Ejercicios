public class TiposDatos {

    public static void main(String[] args) throws Exception {
        //ejercicios1();
        //ejercicios2();
        //ejercicio3();
        //ejercicio4();
        // ejercicio5();
        // ejercicio6();

    }
    public static void ejercicios1(){
        //Como declarar variables y imprimirlas en consola
        int cantidad = 20;
        double precioUnitario = 45.7;
        boolean estaActivo = true;
        char inicial = 'J';

        System.out.println("Cantidad: " + cantidad);
        System.out.println("precio unitario: " + precioUnitario);
        System.out.println("Esta activo: " + estaActivo);
        System.out.println("Inicial: " + inicial);
    }
    public static void ejercicios2(){
        //Como funcionan los Strings 
        String nombre = "Fabio Jordan C";
        String mensaje = "Hola" + nombre + "bienvenido";
        String emoji = "\uD83D";

        System.out.println(mensaje);
        System.out.println(emoji);
    }

    public static void ejercicio3(){
        //Como funciona los String multilinea
        String cadenaMultilinea = """
                Hola, yo soy fabio jordan c
                estoy estudiando la carrera de ingenieria informatica
                ademas estoy haciendo un curso de java
                ya que es el lenguaje que menos me gusta
                """;
        System.out.println(cadenaMultilinea);
    }

    public static void ejercicio4(){
        //Como se usa la palabra clave (var) y cuando se utiliza
        var nombreCompleto = "Fabio Jordan Cañaveral";
        var edad = 22;
        var temperatura = 33.4;
        //Se utiliza para que el compilador infiera el tipo de dato
        //Solo se usa var cuando el tipo de dato en muy evidente
        //Se evita usar en clases, parametros de metodos, tipos de retorno de metodos

        System.out.println("Nombre Completo: " + nombreCompleto);
        System.out.println("Edad Usuario: " + edad);
        System.out.println("Temperatura de el Usuario: " + temperatura);
    }

    public static void ejercicio5(){
        // Este ejercicio muestra como utiliza la palabra clave final para 
        // para usar las constantes.
        
        final double PI = 3.15167;
        final int DISTANCIA = 20_000_000;
        final double IMPUESTO = 0.45;

        int numero = 30;
        double operacion = (DISTANCIA * IMPUESTO) / PI;
        double resultado = operacion / numero;

        System.out.println("El resultado de la operacion es: " + resultado);
    }

    public static void ejercicio6(){
        // Convercion de tipos de datos (Type Casting) de forma explicta e implicita 
        // ========================================================================

        // Forma implicita: Consiste en pasar de un tipo de dato con menos capacida a 
        // un tipo de dato de mayor capacidad 
        
        int miNumero = 480; 
        double miDouble = miNumero;

        System.out.println("================= Implicita (Cast) =================");
        System.out.println("Numero original en int: " + miNumero);
        System.out.println("Numero convertido a double: " + miDouble);

        // Forma explicita: Consiste en pasar de un tipo de dato mayor a uno menor
        // esto tiene sus complicaciones por que hay riesgo de perdida informacion
        // se usa el operador de Casting (tipoDato)
        
        double otroDouble = 9.85;
        int otroInt = (int) otroDouble;

        System.out.println("================= Explicita ==================");
        System.out.println("Numero double original: " + otroDouble);
        System.out.println("Numero double convertido en int: " + otroInt);

        // Otro ejemplo en donde puede causar errores o falta de presicion a la hora de 
        // de hace casting de forma explicita

        int numGrande = 300;
        byte numPequeño = (byte) numGrande;

        System.out.println("======================= Otro ejemplo =========================");
        System.out.println("Numero grande original: " + numGrande);
        System.out.println("Numero int (Grande) convertido a byte (pequeño):" + numPequeño);
    }
}
