import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double suma = 0.0;

        for (int i = 1; i <= 5; i++) {
            double nota;
            while (true) {
                System.out.print("Ingrese nota " + i + " (0 a 5): ");
                String in = sc.nextLine().trim().replace(',', '.');
                try {
                    nota = Double.parseDouble(in);
                    if (nota < 0 || nota > 5) {
                        System.out.println("La nota debe estar entre 0 y 5.");
                        continue;
                    }
                    suma += nota; // ✅ ahora sí sumamos
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida.");
                }
            }
        }

        double promedio = suma / 5.0;
        System.out.printf("Promedio: %.2f\n", promedio);
        System.out.println(promedio >= 3.0 ? "Estado: Aprobado ✅" : "Estado: Reprobado ❌");

        sc.close();
    }
}
