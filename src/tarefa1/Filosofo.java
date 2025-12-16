package src.tarefa1;
import java.util.Random;

public class Filosofo implements Runnable {

    private final Random random = new Random();
    private final String nome;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;

    public Filosofo(String nome, Garfo esquerdo, Garfo direito) {
        this.nome = nome;
        this.garfoEsquerdo = esquerdo;
        this.garfoDireito = direito;
    }

    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }

    private void pensar() throws InterruptedException {
        long tempoPensando = random.nextInt(2001) + 1000;
        
        System.out.println(this.nome + " começou a PENSAR (" + tempoPensando + "ms).");
        Thread.sleep(tempoPensando);
    }

    private void comer() throws InterruptedException {
        System.out.println(this.nome + " está com fome e tentando pegar o garfo esquerdo (" + garfoEsquerdo.getId() + ")...");

        synchronized (garfoEsquerdo) {
            System.out.println(this.nome + " PEGOU o garfo esquerdo (" + garfoEsquerdo.getId() + ").");
            
            Thread.sleep(500); 

            System.out.println(this.nome + " tentando pegar o garfo direito (" + garfoDireito.getId() + ")...");

            synchronized (garfoDireito) {
                System.out.println(this.nome + " PEGOU o garfo direito (" + garfoDireito.getId() + "). COMEÇANDO A COMER.");
                
                long tempoComendo = random.nextInt(2001) + 1000;
                Thread.sleep(tempoComendo);

                System.out.println(this.nome + " TERMINOU de comer e soltou os garfos.");
            }
        }
    }
}