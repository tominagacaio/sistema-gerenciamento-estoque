public class Produto {
    private int id;
    private String nome;
    private String categoria;
    private String descricao;
    private double preco;
    private int quantidade;

    public Produto(int id, String nome, String categoria, String descricao, double preco, int quantidade) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalido");
        }

        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade invalida");
        }

        if (!Double.isFinite(preco) || preco <= 0) {
            throw new IllegalArgumentException("Preco invalido");
        }

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome invalido");
        }

        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Metodos

    public void atualizarQuantidade(int novaQuantidade) {
        if  (novaQuantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero"
            );
        }
        this.quantidade += novaQuantidade;
    }

    public void removerQuantidade(int novaQuantidade) {
        if (novaQuantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero"
            );
        }

        if (novaQuantidade > this.quantidade) {
            throw new IllegalArgumentException(
                    "Nao ha essa quantidade disponivel no estoque"
            );
        }

        this.quantidade -= novaQuantidade;
    }

    public void atualizarPreco(double novoPreco) {
        if (!Double.isFinite(preco) || preco <= 0) {
            throw new IllegalArgumentException("Preco invalido");
        }
        this.preco = novoPreco;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
