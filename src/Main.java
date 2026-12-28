import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Estoque estoque = new Estoque();
        int proximoId = 1;

        int opcao;
        do {
            System.out.println("==== Sistema de Estoque ====");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Atualizar quantidade");
            System.out.println("4 - Buscar produto por id");
            System.out.println("5 - Remover produto");
            System.out.println("6 - Consultar valor total do estoque");
            System.out.println("7 - Registrar saida de quantidade do produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            while (!input.hasNextInt()) {
                System.out.print("Digite um número válido: ");
                input.nextLine();
            }
            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    try {
                        System.out.print("Nome: ");
                        String nome = input.nextLine();
                        System.out.print("Categoria: ");
                        String categoria = input.nextLine();
                        System.out.print("Descrição: ");
                        String descricao = input.nextLine();
                        System.out.print("Preço: ");
                        double preco = Double.parseDouble(input.nextLine());
                        System.out.print("Quantidade: ");
                        int quantidade = Integer.parseInt(input.nextLine());

                        Produto produto = new Produto(proximoId, nome, categoria,
                                descricao, preco, quantidade);
                        estoque.adicionarProduto(produto);
                        System.out.println("Produto cadastrado com ID " + proximoId + ".");
                        proximoId++;
                    } catch (NumberFormatException e) {
                        System.out.println("Preço ou quantidade inválidos. Tente novamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Não foi possível cadastrar: " + e.getMessage());
                    }
                    break;
                case 2:
                    estoque.listarProdutos();
                    break;
                case 3:
                    try {
                        System.out.println("Qual o id do produto que deseja atualizar?");
                        int id = input.nextInt();
                        input.nextLine();
                        System.out.println("Qual a quantidade que deseja adicionar ?");
                        int quantidadeP =  input.nextInt();
                        input.nextLine();

                        estoque.atualizarQuantidade(id, quantidadeP);
                        System.out.println("Quantidade atualizada com sucesso!");

                    } catch (InputMismatchException e) {
                        input.nextLine();
                        System.out.println("Numero invalido ! Coloque um numero valido");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Nao foi possivel atualizar a quantidade !" + e.getMessage());
                    }
                    break;
                case 4:
                    try {

                        System.out.println("Qual o id do produto que esta procurando ?");
                        int idProcura = input.nextInt();
                        input.nextLine();

                        Produto produto = estoque.buscarProduto(idProcura);

                        if (produto != null) {
                            System.out.println(
                                    "| ID: " + produto.getId()
                                    + " | Nome: " + produto.getNome()
                                    + " | Categoria: " + produto.getCategoria()
                                    + " | Descricao: " + produto.getDescricao()
                                    + " | Quantidade: " + produto.getQuantidade()
                            );
                            System.out.printf(" | Preco: R$ %.2f%n", produto.getPreco());
                        } else {
                            System.out.println("Nenhum produto encontrado.");
                        }
                    }catch (InputMismatchException e) {
                        input.nextLine();
                        System.out.println("Numero invalido ! Coloque um numero valido");
                    }
                    break;
                case 5:
                    try {
                        System.out.println("Qual o id do produto que deseja remover ?");
                        int idRemove = input.nextInt();
                        input.nextLine();

                        estoque.removerProduto(idRemove);

                        System.out.println("Produto removido com sucesso!");
                    }catch (InputMismatchException e) {
                        input.nextLine();
                        System.out.println("Coloque um id valido");
                    }catch (IllegalArgumentException e) {
                        System.out.println("Nao foi possivel remover a produto: " + e.getMessage());
                    }
                    break;
                case 6:
                    System.out.printf("Valor total do estoque: R$ %.2f%n",
                            estoque.calcularPrecoTotal());
                    break;
                case 7:
                    try {
                        System.out.println("Qual o id do produto ?");
                        int idQuantidade = input.nextInt();
                        input.nextLine();
                        System.out.println("Qual a quantidade deseja remover ?");
                        int removeQ = input.nextInt();
                        input.nextLine();


                        estoque.removerQuantidade(idQuantidade, removeQ);
                        System.out.println("Quantidade removida com sucesso!");
                    } catch (InputMismatchException e) {
                        input.nextLine();
                        System.out.println("Numero invalido ! Coloque um numero valido");
                    }catch (IllegalArgumentException e) {
                        System.out.println("Nao foi possivel registrar a saida: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Saindo.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        input.close();
    }
}
