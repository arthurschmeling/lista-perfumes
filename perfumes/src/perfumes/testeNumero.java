package perfumes;

import java.util.Scanner;
import java.util.ArrayList;

public class testeNumero {

    public static void main(String[] args) {

        gerenciadorPerfume lista = new gerenciadorPerfume();
        Scanner ler = new Scanner(System.in);

        ArrayList<String> copia = new ArrayList<>();

        int op = 1;

        while (op != 0) {

            System.out.println("O que você deseja fazer? \n------------------------");
            System.out.println("1-adicionar um perfume");
            System.out.println("2-listar perfumes");
            System.out.println("3-editar a lista");
            System.out.println("4-excluir um item");
            System.out.println("5-ordenar em ordem alfabetica");
            System.out.println("6-quantidade de perfumes");
            System.out.println("7-pesquisar perfume");
            System.out.println("8-limpar lista");
            System.out.println("9-ver lista antiga");
            System.out.println("0-sair");

            op = ler.nextInt();
            ler.nextLine();

            if (op == 1) {
                System.out.println("informe o nome do novo item");
                lista.adicionar(ler.nextLine());

            } else if (op == 2) {
                lista.exibirNomes();

            } else if (op == 3) {
                lista.exibirNomes();

                System.out.println("informe o nome de qual produto deseja editar");
                String velho = ler.nextLine();

                System.out.println("qual sera novo nome");
                String novo = ler.nextLine();

                lista.editar(velho, novo);

            } else if (op == 4) {
                lista.exibirNomes();

                System.out.println("qual item deseja apagar?");
                String nome = ler.nextLine();

                System.out.println("tem certeza que deseja apagar o item? \n1-sim 2-nao");
                int opcao = ler.nextInt();
                ler.nextLine();

                if (opcao == 1) {
                    lista.excluir(nome);
                } else {
                    System.out.println("cancelado");
                }

            } else if (op == 5) {

                if (lista.contar() == 0) {
                    System.out.println("lista vazia");
                } else {

                    copia = new ArrayList<>(lista.getLista());

                    System.out.println("lista original:");
                    for (String p : copia) {
                        System.out.println("- " + p);
                    }

                    lista.ordenarLista();

                    System.out.println("lista ordenada:");
                    lista.exibirNomes();
                }

            } else if (op == 6) {
                System.out.println("quantidade de perfumes: " + lista.contar());

            } else if (op == 7) {
                System.out.println("digite o nome para pesquisar:");
                String nome = ler.nextLine();

                if (lista.buscarNome(nome) != -1) {
                    System.out.println("perfume encontrado");
                } else {
                    System.out.println("perfume nao encontrado");
                }

            } else if (op == 8) {
                System.out.println("tem certeza que deseja apagar toda a lista? (S/N)");
                String confirm = ler.nextLine();

                if (confirm.equalsIgnoreCase("S")) {
                    lista.esvaziarLista();
                } else {
                    System.out.println("cancelado");
                }

            } else if (op == 9) {
                System.out.println("você quer ver a lista original? (S/N)");
                String confirm = ler.nextLine();

                if (confirm.equalsIgnoreCase("S")) {

                    if (copia.isEmpty()) {
                        System.out.println("nenhuma lista original salva");
                    } else {
                        System.out.println("lista original:");
                        for (String p : copia) {
                            System.out.println("- " + p);
                        }
                    }

                } else {
                    System.out.println("cancelado");
                }

            } else if (op == 0) {
                System.out.println("encerrando...");

            } else {
                System.out.println("opcao invalida");
            }
        }

        ler.close();
    }
}