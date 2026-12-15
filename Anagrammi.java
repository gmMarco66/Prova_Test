import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class Anagrammi {
    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            System.err.println("Uso: java Anagrammi [parola]");
            System.exit(1);
        }

        String parola;
        if (args.length == 1) {
            parola = args[0];
        } else {
            System.err.print("Inserisci una parola di 7 lettere: ");
            parola = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8)).readLine();
        }

        if (parola == null || parola.codePointCount(0, parola.length()) != 7
                || !parola.codePoints().allMatch(Character::isLetter)) {
            System.err.println("Errore: inserisci esattamente 7 lettere, senza spazi o altri caratteri.");
            System.exit(1);
        }

        genera(parola.codePoints().toArray(), 0);
    }

    private static void genera(int[] lettere, int posizione) {
        if (posizione == lettere.length) {
            System.out.println(new String(lettere, 0, lettere.length));
            return;
        }

        Set<Integer> usate = new HashSet<>();
        for (int i = posizione; i < lettere.length; i++) {
            if (usate.add(lettere[i])) {
                scambia(lettere, posizione, i);
                genera(lettere, posizione + 1);
                scambia(lettere, posizione, i);
            }
        }
    }

    private static void scambia(int[] lettere, int prima, int seconda) {
        int temporanea = lettere[prima];
        lettere[prima] = lettere[seconda];
        lettere[seconda] = temporanea;
    }
}
