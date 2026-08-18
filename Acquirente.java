public class Acquirente implements Runnable {
    private String nome;
    private BancoBiglietti banco;

    public Acquirente(String nome, BancoBiglietti banco) {
        this.nome = nome;
        this.banco = banco;
    }

    @Override
    public void run() {
        try {
      
            Thread.sleep((long) (Math.random() * 500));
            banco.compraBiglietto(nome);
        } catch (InterruptedException e) {
            System.err.println("Thread interrotto per l'acquirente: " + nome);
            Thread.currentThread().interrupt();
        }
    }
}