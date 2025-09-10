import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n1 = leerDouble(sc, "Ingrese primer número: ");
        double n2 = leerDouble(sc, "Ingrese segundo número: ");

        System.out.print("Ingrese operación (+, -, *, /): ");
        String op = sc.nextLine().trim(); // leemos la operación como String
        switch (op) {
            case "+" -> System.out.println("Resultado: " + (n1 + n2));
            case "-" -> System.out.println("Resultado: " + (n1 - n2));
            case "*" -> System.out.println("Resultado: " + (n1 * n2));
            case "/" -> {
                if (n2 == 0) {
                    System.out.println("Error: división por 0");
                } else {
                    System.out.println("Resultado: " + (n1 / n2));
                }
            }
            default -> System.out.println("Operación no válida");
        }

        sc.close();
    }

    private static double leerDouble(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Usa un número (ej. 12.34 o 12,34).");
            }
        }
    }
}
