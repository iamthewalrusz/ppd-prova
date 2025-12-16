package src.tarefa1;
public class Main {

    public static void main(String args[]) {
        
        int quantidade = 5;
        Garfo[] garfos = new Garfo[quantidade];
        Filosofo[] filosofos = new Filosofo[quantidade];

         for (int i = 0; i < quantidade; i++) {
            garfos[i] = new Garfo(i);
        }

        for (int i = 0; i < quantidade; i++) {
            Garfo garfoEsquerdo = garfos[i];
            Garfo garfoDireito = garfos[(i + 1) % quantidade]; // O módulo faz fechar o círculo (o último pega o garfo 0)

            filosofos[i] = new Filosofo("Filosofo " + (i + 1), garfoEsquerdo, garfoDireito);
        }

        System.out.println("Iniciando o Jantar...");
        for (int i = 0; i < quantidade; i++) {
            new Thread(filosofos[i]).start();
        }
    }
}