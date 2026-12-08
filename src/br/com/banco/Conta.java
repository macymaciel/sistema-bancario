package br.com.banco;

import java.math.BigDecimal;
import java.util.Locale;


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

    public boolean depositar(BigDecimal valor) {
        if (!valorValido(valor)) {
            return false;
        }
        saldo = saldo.add(valor);
        return true;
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

    // Maior que zero e com no máximo duas casas decimais.
    private boolean valorValido(BigDecimal valor) {
        return valor != null
                && valor.compareTo(BigDecimal.ZERO) > 0
                && valor.scale() <= 2;
    }

}