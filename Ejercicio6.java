import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número (puede tener signo o decimales): ");
        String in = sc.nextLine().trim();

        String digits = in.replaceAll("\\D", "");
        if (digits.isEmpty()) {
            System.out.println("No se detectaron dígitos.");
            sc.close();
            return;
        }

        System.out.println("Cantidad de dígitos: " + digits.length());
        sc.close();
    }
}
