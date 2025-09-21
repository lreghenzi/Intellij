import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Inserisci il numero di persone nel gruppo: ");
        int numPersone = input.nextInt();
        input.nextLine(); //consuma l'invio

        System.out.print("Inserisci il nome del gruppo: ");
        String nome= input.nextLine();
        Gruppo gruppo = new Gruppo(nome,numPersone);

        for (int i = 0; i < numPersone; i++) {
            System.out.print("Inserisci il nome della persona " + (i + 1) + ": ");
            String nomePersona = input.nextLine();
            Persona persona = new Persona(nomePersona);
            gruppo.aggiungiPersona(persona,i);
        }

        gruppo.stampaGruppo();
    }
}