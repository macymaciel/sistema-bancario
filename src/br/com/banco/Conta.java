package br.com.banco;

import java.math.BigDecimal;

public class Conta {

    private int numero;
    private Cliente titular;
    private BigDecimal saldo;

    public Conta() {

    }

    public int getNumero() {
        return 0;
    }

    public Cliente getTitular() {
        return null;
    }

    public boolean depositar() {
        return false;

    }

    public boolean sacar() {

        return false;
    }

    public BigDecimal consultarSaldo() {
        return BigDecimal.ZERO;
    }

    public String descrever() {
        return null;
    }

}