package org.dominio;

public enum CoresSemaforo {

    VERMELHO(3L),
    AMARELO(2L),
    VERDE(1L);

    private final Long tempo;

    public Long getTempo() {
        return tempo;
    }

    CoresSemaforo(Long tempo) {
        this.tempo = tempo;
    }
}
