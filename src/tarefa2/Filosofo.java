package src.tarefa2;
import java.util.Random;

public class Filosofo implements Runnable {
    private final Random random = new Random();
    private final int id;
    private final String nome;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;

    // Métricas
    private int vezesComeu = 0;
    private long tempoTotalEsperando = 0;
    private long tempoTotalComendo = 0;

    public Filosofo(int id, String nome, Garfo esquerdo, Garfo direito) {
        this.id = id;
        this.nome = nome;
        this.garfoEsquerdo = esquerdo;
        this.garfoDireito = direito;
    }

    public int getVezesComeu() { return vezesComeu; }
    public long getTempoTotalEsperando() { return tempoTotalEsperando; }
    public long getTempoTotalComendo() { return tempoTotalComendo; }
    public String getNome() { return nome; }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // PENSAR
                Thread.sleep(random.nextInt(2001) + 1000);

                // COMER
                long inicioEspera = System.currentTimeMillis();
                
                if (this.id == 4) { // Lógica Assimétrica (Invertida)
                    synchronized (garfoDireito) {
                        synchronized (garfoEsquerdo) {
                            comerAcao(inicioEspera);
                        }
                    }
                } else { // Lógica Padrão
                    synchronized (garfoEsquerdo) {
                        synchronized (garfoDireito) {
                            comerAcao(inicioEspera);
                        }
                    }
                }
            }
        } catch (InterruptedException e) { }
    }

    private void comerAcao(long inicioEspera) throws InterruptedException {
        long fimEspera = System.currentTimeMillis();
        this.tempoTotalEsperando += (fimEspera - inicioEspera);

        long tempoComendo = random.nextInt(2001) + 1000;
        this.tempoTotalComendo += tempoComendo;
        
        System.out.println(this.nome + " COMENDO.");
        Thread.sleep(tempoComendo);
        this.vezesComeu++;
    }
}