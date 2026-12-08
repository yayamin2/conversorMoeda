package Conversor;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Moeda {
    protected String nome;
    protected String simbolo;
    protected BigDecimal valorCotacao;

    public Moeda(String nome, String simbolo, BigDecimal valorCotacao) {
        this.nome = nome;
        this.simbolo = simbolo;
        this.valorCotacao = valorCotacao;
    }
    public String getNome() {
        return nome;
    }
    public String getSimbolo() {
        return simbolo;
}
    public BigDecimal getValorCotacao() {
        return valorCotacao;
    }
    public BigDecimal converterDeReal(BigDecimal valorEmReal) {
        return valorEmReal.divide(valorCotacao, 2, RoundingMode.HALF_UP);
    }
    public BigDecimal converterParaReal(BigDecimal valorEmMoeda) {
        return valorEmMoeda.multiply(valorCotacao).setScale(2, RoundingMode.HALF_UP);
    }
}