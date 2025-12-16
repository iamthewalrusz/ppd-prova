package src.tarefa3;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Filosofo implements Runnable {
    private final Random random = new Random();
    private final String nome;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;
    private final Semaphore semaforo;

    // Métricas
    private int vezesComeu = 0;
    private long tempoTotalEsperando = 0;
    private long tempoTotalComendo = 0;

    public Filosofo(String nome, Garfo esquerdo, Garfo direito, Semaphore semaforo) {
        this.nome = nome;
        this.garfoEsquerdo = esquerdo;
        this.garfoDireito = direito;
        this.semaforo = semaforo;
    }

    public int getVezesComeu() { return vezesComeu; }
    public long getTempoTotalEsperando() { return tempoTotalEsperando; }
    public String getNome() { return nome; }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(random.nextInt(2001) + 1000); // Pensar

                long inicioEspera = System.currentTimeMillis();
                
                semaforo.acquire(); // Limita a 4 filósofos
                try {
                    synchronized (garfoEsquerdo) {
                        synchronized (garfoDireito) {
                            long fimEspera = System.currentTimeMillis();
                            this.tempoTotalEsperando += (fimEspera - inicioEspera);
                            
                            System.out.println(this.nome + " COMENDO.");
                            long tempoComendo = random.nextInt(2001) + 1000;
                            this.tempoTotalComendo += tempoComendo;
                            Thread.sleep(tempoComendo);
                            this.vezesComeu++;
                        }
                    }
                } finally {
                    semaforo.release();
                }
            }
        } catch (InterruptedException e) { }
    }
}