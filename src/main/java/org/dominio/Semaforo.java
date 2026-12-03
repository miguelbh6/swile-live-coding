package org.dominio;

import java.util.List;

public class Semaforo {

    private CoresSemaforo coresSemaforo;

    public Semaforo() {
        this.coresSemaforo = CoresSemaforo.VERMELHO;
    }

    public void iniciarTrocarCores() throws InterruptedException {
        while (true) {
            if (CoresSemaforo.VERMELHO == this.coresSemaforo) {
                aguardarTempoCor(CoresSemaforo.VERMELHO);
                this.coresSemaforo = CoresSemaforo.AMARELO;
            }

            if (CoresSemaforo.AMARELO == this.coresSemaforo) {
                aguardarTempoCor(CoresSemaforo.AMARELO);
                this.coresSemaforo = CoresSemaforo.VERDE;
            }

            if (CoresSemaforo.VERDE == this.coresSemaforo) {
                aguardarTempoCor(CoresSemaforo.VERDE);
                this.coresSemaforo = CoresSemaforo.VERMELHO;
            }
        }
    }


    public void iniciarTrocarCoresAbstracao(List<Cor> cores) throws InterruptedException {
        while (true) {
            for (Cor c : cores) {
                System.out.println(" Aguardando sinal em " + c.nome() + " por " + c.tempo() + "s");
                Thread.sleep(c.tempo() * 1000);
            }
        }
    }

    private void aguardarTempoCor(CoresSemaforo pCoresSemaforo) throws InterruptedException {
        System.out.println(" Aguardando sinal em " + pCoresSemaforo.name() + " por " + pCoresSemaforo.getTempo() + "s");
        Thread.sleep(pCoresSemaforo.getTempo() * 1000);
    }

    public static void main(String[] args) {
        try {
            // new Semaforo().iniciarTrocarCores();

            Cor verde = new Cor("verde", 1L);
            Cor amarelo = new Cor("amarelo", 2L);
            Cor vermelho = new Cor("vermelho", 3L);
            new Semaforo().iniciarTrocarCoresAbstracao(List.of(verde, amarelo, vermelho));
        } catch (InterruptedException e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }
}
