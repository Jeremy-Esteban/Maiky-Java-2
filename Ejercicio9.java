import java.text.Normalizer;
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine();

        System.out.print("Ingrese una letra: ");
        String letraInput = sc.nextLine().trim();
        if (letraInput.isEmpty()) {
            System.out.println("No ingresó una letra.");
            sc.close();
            return;
        }

        // Normalizar para que 'á' cuente como 'a', etc.
        String fraseNorm = Normalizer.normalize(frase, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
        char letraNorm = Normalizer.normalize(letraInput.substring(0,1), Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase().charAt(0);

        int contador = 0;
        for (char c : fraseNorm.toCharArray()) {
            if (c == letraNorm) contador++;
        }

        System.out.println("La letra '" + letraInput.charAt(0) + "' aparece " + contador + " veces.");
        sc.close();
    }
}
