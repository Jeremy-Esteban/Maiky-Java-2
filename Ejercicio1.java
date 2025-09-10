import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese temperatura en °C: ");
        String in = sc.nextLine().trim().replace(',', '.');
        double celsius;
        try {
            celsius = Double.parseDouble(in);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Usa formato numérico (ej. 23.5)");
            sc.close();
            return;
        }

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        double kelvin = celsius + 273.15;

        System.out.printf("Fahrenheit: %.2f\nKelvin: %.2f\n", fahrenheit, kelvin);
        sc.close();
    }
}
