import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaArquivos sistema = new SistemaArquivos();

        int opcao;
        do {
            System.out.println("===== SISTEMA DE ARQUIVOS ENCADEADO =====");
            System.out.println("1 - Criar arquivo");
            System.out.println("2 - Ler arquivo");
            System.out.println("3 - Excluir arquivo");
            System.out.println("4 - Listar diretório");
            System.out.println("5 - Mostrar disco");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do arquivo: ");
                    String nome = sc.nextLine();
                    System.out.print("Conteúdo do arquivo: ");
                    String conteudo = sc.nextLine();
                    sistema.criarArquivo(nome, conteudo);
                    break;

                case 2:
                    System.out.print("Nome do arquivo: ");
                    nome = sc.nextLine();
                    sistema.lerArquivo(nome);
                    break;

                case 3:
                    System.out.print("Nome do arquivo: ");
                    nome = sc.nextLine();
                    sistema.excluirArquivo(nome);
                    break;

                case 4:
                    sistema.listarArquivos();
                    break;

                case 5:
                    sistema.mostrarDisco();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
            System.out.println();
        } while (opcao != 0);

        sc.close();
    }
}
