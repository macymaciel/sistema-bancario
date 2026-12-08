package br.com.banco;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AplicacaoBanco {

    private List<Cliente> clientes = new ArrayList<>();
    private List<Conta> contas = new ArrayList<>();

    public static void main(String[] args) {
        new AplicacaoBanco().executar();
    }

    private void executar() {
        System.out.println("Esqueleto: menu ainda não implementado.");
    }

    private Conta buscarConta(int numero) {
        return null;
    }

    private boolean transferir(int contaOrigem, int contaDestino, BigDecimal valor) {
        return false;
    }
}