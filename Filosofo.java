import java.util.Random;
import java.util.concurrent.Semaphore;

public class Filosofo implements Runnable {
    private Object garfoEsquerdo;
    private Object garfoDireito;
    private int filosofo;
    private Semaphore garcom;
    private long tempoComendo;
    private long tempoFilosofando;
    private long vezesComendo;
    private long vezesFilosofando;
    Random random = new Random();

    public Filosofo(int filosofo, Object garfoEsquerdo, Object garfoDireito, Semaphore garcom) {
        this.garfoDireito = garfoDireito;
        this.garfoEsquerdo = garfoEsquerdo;
        this.filosofo = filosofo;
        this.garcom = garcom;
        this.tempoComendo = 0;
        this.tempoFilosofando = 0;
        this.vezesComendo = 0;
        this.vezesFilosofando = 0;
    }

    public void comendo() throws InterruptedException {
        int tempo = random.nextInt(2500) + 1000;

        System.out.println("Filosofo " + this.filosofo + " esta comendo");
        long inicio = System.currentTimeMillis();
        try {
            Thread.sleep(tempo);
        } finally {
            tempoComendo += System.currentTimeMillis() - inicio;
            vezesComendo++;
        }
    }

    public void filosofando() throws InterruptedException {
        int tempo = random.nextInt(2500) + 1000;

        System.out.println("Filosofo " + this.filosofo + " esta filosofando");
        long inicio = System.currentTimeMillis();
        try {
            Thread.sleep(tempo);
        } finally {
            tempoFilosofando += System.currentTimeMillis() - inicio;
            vezesFilosofando++;
        }
    }

    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                filosofando();
                garcom.acquire();
                try {
                    switch (random.nextInt(2)){
                        case 0:
                            synchronized (garfoEsquerdo) {
                                System.out.println("Filosofo " + filosofo + " pegou o garfo ESQUERDO");
                                try {
                                    synchronized (garfoDireito) {
                                        System.out.println("Filosofo " + filosofo + " pegou o garfo DIREITO");
                                        try {
                                            comendo();
                                        } finally {
                                            System.out.println("Filosofo " + filosofo + " devolveu o garfo DIREITO");
                                        }
                                    }
                                } finally {
                                    System.out.println("Filosofo " + filosofo + " devolveu o garfo ESQUERDO");
                                }
                            }
                            break;
                        case 1:
                            synchronized (garfoDireito) {
                                System.out.println("Filosofo " + this.filosofo + " pegou o garfo DIREITO");
                                try {
                                    synchronized (garfoEsquerdo) {
                                        System.out.println("Filosofo " + this.filosofo + " pegou o garfo ESQUERDO");
                                        try {
                                            comendo();
                                        } finally {
                                            System.out.println("Filosofo " + this.filosofo + " devolveu o garfo ESQUERDO");
                                        }
                                    }
                                } finally {
                                    System.out.println("Filosofo " + this.filosofo + " devolveu o garfo DIREITO");
                                }
                            }
                            break;
                    }
                } finally {
                    garcom.release();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public long getVezesComendo() {
        return vezesComendo;
    }

    public long getVezesFilosofando() {
        return vezesFilosofando;
    }

    public long getTempoFilosofando() {
        return tempoFilosofando;
    }

    public long getTempoComendo() {
        return tempoComendo;
    }
}