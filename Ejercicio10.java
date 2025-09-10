import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String secreta = "java";

        System.out.println("Adivina la palabra secreta (escribe 'salir' para terminar):");
        while (true) {
            System.out.print("Tu intento: ");
            String intento = sc.nextLine().trim().toLowerCase();
            if (intento.equals("salir")) {
                System.out.println("Has salido. La palabra era '" + secreta + "'.");
                break;
            }
            if (intento.equals(secreta)) {
                System.out.println("¡Correcto! 🎉");
                break;
            }
            System.out.println("Incorrecto, intenta otra vez.");
        }
        sc.close();
    }
}
