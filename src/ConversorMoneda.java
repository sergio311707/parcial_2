import java.util.Scanner;

public class ConversorMoneda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Preguntar qué tipo de conversión quiere hacer
        System.out.println("¿Qué conversión desea realizar?");
        System.out.println("1. Dólares a Pesos Colombianos");
        System.out.println("2. Pesos Colombianos a Dólares");
        int opcion = sc.nextInt();

        // 2. Pedir el valor
        System.out.print("Ingrese la cantidad a convertir: ");
        double cantidad = sc.nextDouble();

        // 3. Guardar en variables
        System.out.println("Ha elegido la opción " + opcion + " y la cantidad " + cantidad);

        sc.close();
    }
}
