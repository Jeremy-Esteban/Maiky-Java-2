import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        String in = sc.nextLine().trim();
        int num;
        try {
            num = Integer.parseInt(in);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
            sc.close();
            return;
        }

        if (num <= 1) {
            System.out.println(num + " NO es primo");
            sc.close();
            return;
        }

        int limite = (int) Math.sqrt(num);
        boolean esPrimo = true;
        for (int i = 2; i <= limite; i++) {
            if (num % i == 0) {
                esPrimo = false;
                break;
            }
        }

        System.out.println(esPrimo ? num + " es primo" : num + " NO es primo");
        sc.close();
    }
}
