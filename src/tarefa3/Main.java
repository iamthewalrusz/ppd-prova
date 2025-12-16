package src.tarefa3;
import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int qtd = 5;
        Semaphore semaforo = new Semaphore(4); // N-1
        Garfo[] garfos = new Garfo[qtd];
        Filosofo[] filosofos = new Filosofo[qtd];
        Thread[] threads = new Thread[qtd];

        for (int i = 0; i < qtd; i++) garfos[i] = new Garfo(i);
        for (int i = 0; i < qtd; i++) {
            filosofos[i] = new Filosofo("Filosofo " + i, garfos[i], garfos[(i + 1) % qtd], semaforo);
            threads[i] = new Thread(filosofos[i]);
            threads[i].start();
        }

        System.out.println("Executando Tarefa 3 por 5 minutos...");
        Thread.sleep(300_000); 

        for (Thread t : threads) t.interrupt();
        Thread.sleep(1000);

        // Mesma lógica de relatório da Tarefa 2 (Copiar método imprimirRelatorio ou adaptar)
        imprimirRelatorio(filosofos);
    }
    
    private static void imprimirRelatorio(Filosofo[] filosofos) {
        System.out.println("\n=== RELATÓRIO TAREFA 3 (SEMÁFORO) ===");
        double totalRef = 0, totalEspera = 0;
        for (Filosofo f : filosofos) {
            double mediaEsp = f.getVezesComeu() > 0 ? (double)f.getTempoTotalEsperando()/f.getVezesComeu() : 0;
            System.out.printf("%s | Comeu: %d | Espera Média: %.2fms\n", f.getNome(), f.getVezesComeu(), mediaEsp);
            totalRef += f.getVezesComeu();
            totalEspera += f.getTempoTotalEsperando();
        }
        double media = totalRef / 5;
        double variancia = 0;
        for (Filosofo f : filosofos) variancia += Math.pow(f.getVezesComeu() - media, 2);
        double cv = (Math.sqrt(variancia / 5) / media) * 100;
        System.out.printf("Total Refeições: %.0f\nCV (Justiça): %.2f%%\nTempo Médio Espera Global: %.2fms\n", totalRef, cv, (totalEspera/totalRef));
    }
}