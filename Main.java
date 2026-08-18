import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int postiTotali = 10;
        int numeroAcquirenti = 15;

        BancoBiglietti banco = new BancoBiglietti(postiTotali);
        List<Thread> listaThread = new ArrayList<>();

        System.out.println("=== Inizio vendita biglietti concerto (Posti disponibili: " + postiTotali + ") ===");
        
        for (int i = 1; i <= numeroAcquirenti; i++) {
            Thread t = new Thread(new Acquirente("Acquirente-" + i, banco));
            listaThread.add(t);
            t.start();
        }

        for (Thread t : listaThread) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.err.println("Errore durante l'attesa dei thread.");
            }
        }

        System.out.println("=== Fine simulazione. Biglietti rimasti: " + banco.getBigliettiDisponibili() + " ===");
    }
}