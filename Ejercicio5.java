import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        String in = sc.nextLine().trim();

        boolean negative = false;
        if (in.startsWith("-")) {
            negative = true;
            in = in.substring(1);
        } else if (in.startsWith("+")) {
            in = in.substring(1);
        }

        // mantener solo dígitos
        in = in.replaceAll("\\D+", "");
        if (in.isEmpty()) {
            System.out.println("No se detectaron dígitos válidos.");
            sc.close();
            return;
        }

        String reversed = new StringBuilder(in).reverse().toString();
        // quitar ceros a la izquierda excepto si el número es "0"
        reversed = reversed.replaceFirst("^0+(?!$)", "");

        if (negative) reversed = "-" + reversed;
        System.out.println("Número invertido: " + reversed);
        sc.close();
    }
}
