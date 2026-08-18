public class BancoBiglietti {
    private int bigliettiDisponibili;

    public BancoBiglietti(int bigliettiIniziali) {
        this.bigliettiDisponibili = bigliettiIniziali;
    }

    public synchronized boolean compraBiglietto(String nomeAcquirente) {
        if (bigliettiDisponibili > 0) {
            System.out.println("[ESITO POSITIVO] " + nomeAcquirente + " ha acquistato un biglietto! (Rimasti: " + (bigliettiDisponibili - 1) + ")");
            bigliettiDisponibili--;
            return true;
        } else {
            System.out.println("[ESITO NEGATIVO] " + nomeAcquirente + ": Biglietti esauriti!");
            return false;
        }
    }

    public synchronized int getBigliettiDisponibili() {
        return bigliettiDisponibili;
    }
}