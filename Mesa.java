import trabalhoSo.test.Filosofo;

import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Mesa {
    public static void main(String[] args) throws InterruptedException {
        int quant = 5;
        Scanner sc = new Scanner(System.in);
        Object garfo[] = new Object[quant];
        Semaphore garcom = new Semaphore(quant - 1, true);
        Filosofo[] filosofos = new Filosofo[quant];
        Thread[] thread = new Thread[quant];

        for (int a = 0; a < quant; a++) {
            garfo[a] = new Object();
        }

        for (int b = 0; b < quant; b++) {
            Filosofo f = new Filosofo(b, garfo[b], garfo[(b + 1) % quant], garcom);
            filosofos[b] = f;
            thread[b] = new Thread(f);
        }
        long finalizar = 0;
        while (finalizar <= 0) {
            System.out.print("Digite tempo em segundos para finalizar: ");
            if (sc.hasNextInt()) {
                finalizar = sc.nextInt();
                if (finalizar <= 0) System.out.println("Digite um numero maior que zero.");
            } else {
                System.out.println("Valor invalido. Digite apenas numeros.");
                sc.next();
            }
        }

        inicialThreads(thread);

        Thread.sleep((finalizar*1000));

        matarThreads(thread);

        System.out.println("------Status dos filosofos------");
        long vezesGeralFilosofando = geralFilosofando(filosofos);
        long vezesGeralComendo= geralComendo(filosofos);
        for (int c = 0; c < quant; c++) {
            double isonomiaIndividualFilosofando= ((double) filosofos[c].getVezesFilosofando()/ vezesGeralFilosofando)*100;
            double isonomiaIndividualComendo= ((double) filosofos[c].getVezesComendo()/vezesGeralComendo)*100;
            System.out.println("FILOSOFO " + c + " comeu "+filosofos[c].getVezesComendo()+" vezes e consumiu " + String.format("%.3f", filosofos[c].getTempoComendo()/1000.0) + " segundos comendo (Isonomia do total de vezes comendo: "+ String.format("%.2f",isonomiaIndividualComendo)+"%) e filosofou "+ filosofos[c].getVezesFilosofando()
                    +" vezes e ficou "+ String.format("%.3f", filosofos[c].getTempoFilosofando()/1000.0) + " segundos filosofando (Isonomia do total de vezes filosofando "+String.format("%.2f",isonomiaIndividualFilosofando)+"%)");
        }
    }

    public static long geralComendo(Filosofo[] f){
        long total=0;
        for (int i = 0; i < f.length; i++) {
            total+= f[i].getVezesComendo();
        }
        return total;
    }
    public static long geralFilosofando(Filosofo[] f){
        long total=0;
        for (int i = 0; i < f.length; i++) {
            total+= f[i].getVezesFilosofando();
        }
        return total;
    }
    public static void inicialThreads(Thread[] thread){
        for (int i = 0; i < thread.length; i++) {
            thread[i].start();
        }
    }

    public static void matarThreads(Thread[] thread) throws InterruptedException {
        for (int i = 0; i < thread.length; i++) {
            thread[i].interrupt();
        }
        for (int i = 0; i < thread.length; i++) {
            thread[i].join();
        }
    }
}