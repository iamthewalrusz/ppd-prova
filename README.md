# Projeto: O Jantar dos Filósofos (Programação Paralela)

Este projeto contém implementações em Java para o clássico problema de concorrência "O Jantar dos Filósofos", demonstrando diferentes técnicas de sincronização e prevenção de Deadlock.

## Estrutura do Projeto

* `src/tarefa1/`: Implementação básica propositalmente falha (demonstração de Deadlock).
* `src/tarefa2/`: Solução usando Quebra de Simetria (Resource Hierarchy).
* `src/tarefa3/`: Solução usando Semáforos (`java.util.concurrent.Semaphore`).
* `src/tarefa4/`: Solução robusta usando Monitores (wait/notify) e garantia de Fairness.
* `RELATORIO.md`: Análise comparativa detalhada das soluções.
* `test/`: Arquivos de texto com os logs de execução.
* `docs/`: Arquivos de texto com explicações dos códigos de cada tarefa.

## Como Executar

### Pré-requisitos
* Java JDK 8 ou superior instalado.

### Compilação e Execução
Navegue até a pasta da tarefa desejada via terminal e compile os arquivos `.java`. Exemplo para a Tarefa 4:

```bash
cd src/tarefa4
javac *.java
java Main