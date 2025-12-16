package src.tarefa4;

public class Mesa {
    private enum Estado { PENSANDO, FAMINTO, COMENDO }
    private final Estado[] estados;
    private final int N;

    public Mesa(int n) {
        this.N = n;
        this.estados = new Estado[N];
        for (int i = 0; i < N; i++) estados[i] = Estado.PENSANDO;
    }

    public synchronized void pegarGarfos(int i) throws InterruptedException {
        estados[i] = Estado.FAMINTO;
        testar(i);
        while (estados[i] != Estado.COMENDO) {
            wait();
        }
    }

    public synchronized void devolverGarfos(int i) {
        estados[i] = Estado.PENSANDO;
        testar((i + N - 1) % N); // Vizinho esquerda
        testar((i + 1) % N);     // Vizinho direita
    }

    private void testar(int i) {
        int esq = (i + N - 1) % N;
        int dir = (i + 1) % N;
        if (estados[i] == Estado.FAMINTO && 
            estados[esq] != Estado.COMENDO && 
            estados[dir] != Estado.COMENDO) {
            
            estados[i] = Estado.COMENDO;
            notifyAll();
        }
    }
}