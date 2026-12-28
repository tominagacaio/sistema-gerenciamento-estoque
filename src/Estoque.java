    import java.util.ArrayList;
    import java.util.List;

    public class Estoque {

        // Atributos / listas

        private List<Produto> produtos;

        public Estoque() {
            produtos = new ArrayList<>();
        }

        // metodos

        public void adicionarProduto(Produto produto) {

            if (produto == null) {
                throw new IllegalArgumentException(
                        "O produto nao pode ser nulo"
                );
            }

            for (Produto p : produtos) {
                if (p.getId() == produto.getId()) {
                    throw new IllegalArgumentException(
                            "Ja existe um produto cadastrado com esse ID"
                    );
                }
            }
            produtos.add(produto);
        }

        public Produto buscarProduto(int id) {
            for (Produto p : produtos) {
                if (p.getId() == id) {
                    return p;
                }
            }
            return null;
        }

        public void listarProdutos() {
            if (produtos.isEmpty()) {
                System.out.println("Nenhum produto cadastrado.");
                return;
            }

            for (Produto produto : produtos) {
                System.out.printf(
                        "ID: %d | Nome: %s | Categoria: %s | Preço: R$ %.2f | Quantidade: %d | Descrição: %s%n",
                        produto.getId(),
                        produto.getNome(),
                        produto.getCategoria(),
                        produto.getPreco(),
                        produto.getQuantidade(),
                        produto.getDescricao()
                );
            }
        }

        public void removerProduto(int id) {
            Produto produto = buscarProduto(id);

            if (produto != null) {
                produtos.remove(produto);
            } else  {
                throw new IllegalArgumentException(
                        "Produto com ID \" + id + \" não encontrado."
                );
            }
        }

        public void atualizarPreco(int id, double preco) {
            Produto produto = buscarProduto(id);

            if (produto != null) {
                produto.atualizarPreco(preco);
            } else {
                throw new IllegalArgumentException(
                        "Produto com ID \" + id + \" não encontrado."
                );
            }
        }

        public double calcularPrecoTotal() {

            double soma = 0;

            for (Produto p : produtos) {
                soma += p.getPreco() * p.getQuantidade();
            }
            return soma;
        }

        public void atualizarQuantidade(int id, int quantidade) {
            Produto produto = buscarProduto(id);
            if (produto != null) {
                produto.atualizarQuantidade(quantidade);
            } else {
                throw new IllegalArgumentException(
                        "Produto com ID \" + id + \" não encontrado."
                );
            }
        }

        public void removerQuantidade(int id, int quantidade) {
            Produto produto = buscarProduto(id);
            if (produto != null) {
                produto.removerQuantidade(quantidade);
            } else {
                throw new IllegalArgumentException(
                        "Produto com ID \" + id + \" não encontrado."
                );
            }
        }
    }
