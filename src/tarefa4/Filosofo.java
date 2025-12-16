package src.tarefa4;
import java.util.Random;

public class Filosofo implements Runnable {
    private final Random random = new Random();
    private final int id;
    private final String nome;
    private final Mesa mesa;

    // Métricas
    private int vezesComeu = 0;
    private long tempoTotalEsperando = 0;
    private long tempoTotalComendo = 0;

    public Filosofo(int id, String nome, Mesa mesa) {
        this.id = id;
        this.nome = nome;
        this.mesa = mesa;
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
                
                mesa.pegarGarfos(this.id); // Monitor controla
                
                long fimEspera = System.currentTimeMillis();
                this.tempoTotalEsperando += (fimEspera - inicioEspera);

                System.out.println(this.nome + " COMENDO.");
                long tempoComendo = random.nextInt(2001) + 1000;
                this.tempoTotalComendo += tempoComendo;
                Thread.sleep(tempoComendo);
                
                this.vezesComeu++;
                mesa.devolverGarfos(this.id);
            }
        } catch (InterruptedException e) { }
    }
}