import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        String in = sc.nextLine().trim();
        int n;
        try {
            n = Integer.parseInt(in);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
            sc.close();
            return;
        }

        if (n < 1) {
            System.out.println("El número debe ser positivo y mayor o igual a 1.");
            sc.close();
            return;
        }

        System.out.print("Secuencia: ");
        for (int i = n; i >= 1; i--) {
            System.out.print(i + (i > 1 ? " " : ""));
        }
        System.out.println();
        sc.close();
    }
}
