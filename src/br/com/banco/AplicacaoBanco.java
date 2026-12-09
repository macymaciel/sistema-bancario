package br.com.banco;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class AplicacaoBanco {

    private List<Cliente> clientes = new ArrayList<>();
    private List<Conta> contas = new ArrayList<>();
    private Scanner entrada = new Scanner(System.in)
            .useLocale(Locale.forLanguageTag("pt-BR"));

    public static void main(String[] args) {
        new AplicacaoBanco().executar();
    }

    private void executar() {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            System.out.println();
            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> criarConta();
                case 3 -> consultarContas();
                case 4 -> consultarConta();
                case 5 -> depositar();
                case 6 -> sacar();
                case 7 -> transferirPeloMenu();
                case 0 -> System.out.println("Encerrando o sistema.");
                default -> System.out.println("Opção inválida.");
            }
        }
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

    private void cadastrarCliente() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        Cliente cliente = new Cliente(clientes.size() + 1, nome, cpf);
        clientes.add(cliente);
        System.out.println("Cliente cadastrado: " + cliente.descrever());
    }

    private void criarConta() {
        Cliente titular = buscarCliente(lerInteiro("ID do cliente: "));
        if (titular == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        Conta conta = new Conta(contas.size() + 1, titular);
        contas.add(conta);
        System.out.println("Conta criada: " + conta.descrever());
    }

    private void consultarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }
        for (Conta conta : contas) {
            System.out.println(conta.descrever());
        }
    }

    private void consultarConta() {
        Conta conta = buscarConta(lerInteiro("Número da conta: "));
        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }
        System.out.println(conta.descrever());
    }

    private void depositar() {
        Conta conta = buscarConta(lerInteiro("Número da conta: "));
        BigDecimal valor = lerValor("Valor: ");
        if (conta == null) {
            System.out.println("Conta não encontrada.");
        } else if (conta.depositar(valor)) {
            System.out.println("Depósito realizado. " + conta.descrever());
        } else {
            System.out.println("Depósito não realizado. Valor inválido.");
        }
    }

    private void sacar() {
        Conta conta = buscarConta(lerInteiro("Número da conta: "));
        BigDecimal valor = lerValor("Valor: ");
        if (conta == null) {
            System.out.println("Conta não encontrada.");
        } else if (conta.sacar(valor)) {
            System.out.println("Saque realizado. " + conta.descrever());
        } else {
            System.out.println("Saque não realizado. Valor inválido ou saldo insuficiente.");
        }
    }

    private void transferirPeloMenu() {
        int origem = lerInteiro("Conta de origem: ");
        int destino = lerInteiro("Conta de destino: ");
        BigDecimal valor = lerValor("Valor: ");
        if (transferir(origem, destino, valor)) {
            System.out.println("Transferência realizada.");
        } else {
            System.out.println("Transferência não realizada.");
        }
    }

    private Cliente buscarCliente(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    private Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }

    private boolean transferir(int contaOrigem, int contaDestino, BigDecimal valor) {
        Conta origem = buscarConta(contaOrigem);
        Conta destino = buscarConta(contaDestino);
        if (origem == null || destino == null) {
            System.out.println("Conta de origem ou de destino não encontrada.");
            return false;
        }
        if (origem == destino) {
            System.out.println("Origem e destino devem ser contas diferentes.");
            return false;
        }
        // Saca primeiro: se falhar, nada foi alterado em nenhuma das contas.
        if (!origem.sacar(valor)) {
            System.out.println("Valor inválido ou saldo insuficiente na origem.");
            return false;
        }
        destino.depositar(valor);
        return true;
    }

    private String lerTexto(String rotulo) {
        System.out.print(rotulo);
        return entrada.nextLine().trim();
    }

    private int lerInteiro(String rotulo) {
        System.out.print(rotulo);
        while (!entrada.hasNextInt()) {
            entrada.next();
            System.out.print("Valor inválido. " + rotulo);
        }
        int numero = entrada.nextInt();
        entrada.nextLine();
        return numero;
    }

    private BigDecimal lerValor(String rotulo) {
        System.out.print(rotulo);
        while (!entrada.hasNextBigDecimal()) {
            entrada.next();
            System.out.print("Valor inválido. " + rotulo);
        }
        BigDecimal valor = entrada.nextBigDecimal();
        entrada.nextLine();
        return valor;
    }
}