import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una palabra o frase: ");
        String texto = sc.nextLine().toLowerCase();

        String vocalesSet = "aeiouáéíóúü";
        int vocales = 0, consonantes = 0;
        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                if (vocalesSet.indexOf(c) >= 0) vocales++;
                else consonantes++;
            }
        }

        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
        sc.close();
    }
}
