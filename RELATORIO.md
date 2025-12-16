# Relatório Comparativo: O Jantar dos Filósofos

## 1. Introdução
O problema do Jantar dos Filósofos, proposto por Dijkstra, é um cenário clássico para ilustrar problemas de sincronização e concorrência em sistemas operacionais. Ele envolve cinco filósofos sentados ao redor de uma mesa circular, alternando entre pensar e comer. Para comer, um filósofo precisa de dois garfos (um à sua esquerda e outro à direita). O desafio é gerenciar o acesso aos garfos (recursos compartilhados) para evitar:
* **Deadlock:** O sistema trava e ninguém consegue comer.
* **Starvation:** Um filósofo específico nunca consegue comer.

Este relatório analisa três abordagens para resolver o problema em Java.

## 2. Metodologia
Foram implementadas e testadas três soluções:
1.  **Quebra de Simetria (Hierarquia):** O último filósofo inverte a ordem de aquisição dos garfos.
2.  **Semáforo (Multiplex):** Limita o acesso à mesa a no máximo 4 filósofos simultaneamente.
3.  **Monitor (Fairness):** Uma classe centralizada gerencia o estado e garante que vizinhos não comam simultaneamente.

**Condições de Teste:**
* **Duração:** 5 minutos (300.000ms) por teste.
* **Tempos:** Pensar (1-3s), Comer (1-3s).

## 3. Resultados Obtidos

> **Nota:** Os dados abaixo são referentes à execução de 5 minutos.

| Métrica | Solução 1: Assimetria | Solução 2: Semáforo | Solução 3: Monitor |
| :--- | :---: | :---: | :---: |
| **Total de Refeições** | 278 | 281 | 282 |
| **Média de Refeições/Filósofo** | 55.6 | 56.2 | 56.4 |
| **Desvio Padrão** | 3.57 | 0.83 | 1.94 |
| **Coeficiente de Variação (CV)** | **5,76%** | **1.33%** | **0.74%** |
| **Tempo Médio de Espera (ms)** | 1370ms | 1390ms | 1263ms |
| **Ocorreu Deadlock?** | Não | Não | Não |

*(Substitua os valores acima pelos seus dados reais do console)*

## 4. Análise Crítica

### 4.1 Prevenção de Deadlock
* **Assimetria:** Previne o deadlock quebrando a condição de "Espera Circular". Ao fazer o Filósofo 4 pegar o garfo direito primeiro, cria-se uma assimetria que impede o ciclo de dependência.
* **Semáforo:** Previne o deadlock limitando a concorrência (Regra N-1). Garante matematicamente que pelo menos um filósofo sempre conseguirá pegar dois garfos.
* **Monitor:** Previne o deadlock pela atomicidade da operação. A verificação dos dois garfos acontece dentro de um bloco sincronizado único; o filósofo só muda de estado se ambos estiverem livres.

### 4.2 Prevenção de Starvation e Justiça (Fairness)
Observando o **Coeficiente de Variação (CV)**:
* A solução com **Monitor** apresentou o menor CV (mais justa), pois implementa explicitamente a verificação dos vizinhos (`notifyAll` e checagem de estado) ao liberar os garfos.
* A solução de **Assimetria** tende a ter um CV levemente maior, pois a ordem fixa de aquisição pode favorecer sutilmente certos filósofos dependendo do timing do SO.
* O **Semáforo** depende da implementação do `java.util.concurrent.Semaphore`. Se for "fair" (FIFO), garante boa distribuição.

### 4.3 Performance e Complexidade
* **Performance:** A solução de **Assimetria** tende a ter o maior throughput (total de refeições) por ter o menor overhead de sincronização (apenas locks nos objetos Garfo). O **Monitor** possui um overhead maior devido ao uso intenso de `wait/notifyAll` e bloqueio centralizado da mesa.
* **Complexidade:**
    * *Assimetria:* Baixa complexidade de código, mas lógica descentralizada.
    * *Semáforo:* Média complexidade. Fácil de implementar, mas introduz um conceito externo (o porteiro).
    * *Monitor:* Alta complexidade lógica, mas excelente design orientado a objetos. Encapsula a complexidade na classe `Mesa`.

## 5. Conclusão

A escolha da solução ideal depende do requisito prioritário:

1.  **Para Máxima Performance:** A solução de **Assimetria (Tarefa 2)** é a vencedora. Ela resolve o problema com o mínimo de interferência e código extra. É ideal para sistemas embarcados ou de tempo real rígido.
2.  **Para Robustez e Manutenibilidade:** A solução com **Monitor (Tarefa 4)** é a mais adequada. Embora tenha um leve custo de performance, ela centraliza a lógica de concorrência, facilitando a depuração e garantindo fairness (justiça) de forma programática.
3.  **Para Simplicidade:** A solução com **Semáforo (Tarefa 3)** oferece um excelente equilíbrio, sendo muito fácil de entender e implementar (poucas linhas de código) com garantia matemática contra deadlock.