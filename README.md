# Jantar dos Filósofos — Sincronismo e Prevenção de Deadlock

Implementação em Java do problema clássico de concorrência do **Jantar dos Filósofos**, desenvolvida para a disciplina de Sistemas Operacionais.

## Sobre o Projeto

O programa simula **5 filósofos** que alternam entre pensar (filosofar) e comer, compartilhando **5 garfos** (recursos limitados) dispostos ao redor de uma mesa. O objetivo é gerenciar o acesso concorrente sem causar **deadlock** (impasse) ou **starvation** (inanição).

### Estratégias de Sincronismo Utilizadas
* **Semáforo Justo (`Semaphore(4, true)`):** Atua como um "garçom" que limita a no máximo `N - 1` (4) filósofos tentando pegar garfos simultaneamente, garantindo que pelo menos um filósofo consiga comer e evitando deadlock circular. O parâmetro `true` (*fairness*) organiza a fila por ordem de chegada (FIFO) para reduzir o starvation.
* **Exclusão Mútua (`synchronized`):** Cada garfo é representado por um `Object` bloqueado via monitor antes de o filósofo comer, impedindo que dois vizinhos usem o mesmo garfo ao mesmo tempo.
* **Ordem Aleatória de Aquisição:** Os filósofos alternam aleatoriamente entre pegar primeiro o garfo esquerdo ou o direito.

## Estrutura do Projeto

* `Mesa.java`: Classe principal que inicializa os garfos, o semáforo e as threads dos filósofos, controla o tempo total de execução e exibe o relatório final.
* `Filosofo.java`: Implementa `Runnable` com o ciclo de vida de cada thread (filosofar, adquirir permissão do garçom, bloquear os dois garfos, comer e liberar os recursos).

## Como Executar

### Pré-requisitos
* Java JDK 8 ou superior instalado.

### Passos
1. Clone este repositório:
   ```bash
   git clone <URL_DO_REPOSITORIO>
