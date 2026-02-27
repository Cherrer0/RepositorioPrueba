import java.util.Scanner;

public class CalculadoraSimple {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;
        double num1, num2, resultado;

        do {
            // Mostrar el menú
            System.out.println("\n--- MENÚ CALCULADORA ---");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();

            if (opcion >= 1 && opcion <= 2) {
                System.out.print("Introduce el primer número: ");
                num1 = teclado.nextDouble();
                System.out.print("Introduce el segundo número: ");
                num2 = teclado.nextDouble();

                if (opcion == 1) {
                    resultado = num1 + num2;
                    System.out.println("El resultado de la suma es: " + resultado);
                } else {
                    resultado = num1 - num2;
                    System.out.println("El resultado de la resta es: " + resultado);
                }
            } else if (opcion != 3) {
                System.out.println("Opción no válida, intenta de nuevo.");
            }

        } while (opcion != 3);

        System.out.println("¡Gracias por usar la calculadora! Hasta pronto.");
        teclado.close();
    }
}
