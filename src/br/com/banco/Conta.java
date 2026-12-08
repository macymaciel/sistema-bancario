package br.com.banco;

import java.math.BigDecimal;
import java.util.Locale;


public class Conta {

    private int numero;
    private Cliente titular;
    private BigDecimal saldo;

    public Conta(int numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = BigDecimal.ZERO;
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
    
  
    public boolean sacar(BigDecimal valor) {
        if (!valorValido(valor) || valor.compareTo(saldo) > 0) {
            return false;
        }
        saldo = saldo.subtract(valor);
        return true;
    }

    public BigDecimal consultarSaldo() {
        return saldo;
    }

   public String descrever() {
        return "Conta " + numero + " - titular: " + titular.getNome()
                + " - saldo: " + formatar(saldo);
    }

    private String formatar(BigDecimal valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %,.2f", valor);
    }


    // Maior que zero e com no máximo duas casas decimais.
    private boolean valorValido(BigDecimal valor) {
        return valor != null
                && valor.compareTo(BigDecimal.ZERO) > 0
                && valor.scale() <= 2;
    }

}