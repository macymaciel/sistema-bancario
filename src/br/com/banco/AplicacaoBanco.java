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

    private void exibirMenu() {
        System.out.println();
        System.out.println("================================");
        System.out.println("SISTEMA BANCÁRIO");
        System.out.println("================================");
        System.out.println();
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Criar conta");
        System.out.println("3 - Consultar contas");
        System.out.println("4 - Consultar conta");
        System.out.println("5 - Depositar");
        System.out.println("6 - Sacar");
        System.out.println("7 - Transferir");
        System.out.println("0 - Sair");
        System.out.println();
    }

    private Conta buscarConta(int numero) {
        return null;
    }

    private boolean transferir(int contaOrigem, int contaDestino, BigDecimal valor) {
        return false;
    }
}