package perfumes;

import java.util.Scanner;

public class testeNumero {

    public static void main(String[] args) {

        gerenciadorPerfume lista = new gerenciadorPerfume();
        Scanner ler = new Scanner(System.in);

        int op = 1;

        while (op != 0) {

             System.out.println("\nO que você deseja fazer?");
            System.out.println("1 - Adicionar perfume");
            System.out.println("2 - Listar perfumes");
            System.out.println("3 - Editar perfume");
            System.out.println("4 - Excluir perfume");
            System.out.println("5 - Ordenar lista");
            System.out.println("6 - Contar perfumes");
            System.out.println("7 - Pesquisar perfume");
            System.out.println("8 - Limpar lista");
            System.out.println("0 - Sair");
            
            op = ler.nextInt();
            ler.nextLine();

            if (op == 1) {
                System.out.println("informe o nome do novo item");
                lista.adicionar(ler.nextLine());

            } else if (op == 2) {
                lista.exibirNomes();

            } else if (op == 3) {
                lista.exibirNomes();

                String novo, velho;

                System.out.println("informe o nome de qual produto deseja editar");
                velho = ler.nextLine();

                System.out.println("qual sera novo nome");
                novo = ler.nextLine();

                lista.editar(velho, novo);

            } else if (op == 4) {
                lista.exibirNomes();

                String nome;
                int opcao;

                System.out.println("qual item deseja apagar?");
                nome = ler.nextLine();

                System.out.println("tem certeza que deseja apagar o item? \n1-sim 2-nao");
                opcao = ler.nextInt();
                ler.nextLine();

                if (opcao == 1) {
                    lista.excluir(nome);
                } else {
                    System.out.println("cancelado");
                }

            } else if (op == 5) {
                lista.ordenarLista();

            } else if (op == 6) {
                String confirm;

                System.out.println("tem certeza que deseja apagar toda a lista? (S/N)");
                confirm = ler.nextLine();

                if (confirm.equalsIgnoreCase("S")) {
                    lista.esvaziarLista();
                } else {
                    System.out.println("cancelado");
                }

            } else if (op == 0) {
                System.out.println("encerrando...");

            } else {
                System.out.println("opcao invalida");
            }
        }

       
    }
}