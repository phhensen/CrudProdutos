package conexao;
public class Produto {
    private int id;
    private String codigo;
    private String descricao;
    private double preco;
    private int estoque;

    // Construtor vazio (útil para montar objetos vindos do banco)
    public Produto() {
    }

    // Construtor completo
    public Produto(int id, String codigo, String descricao, double preco, int estoque) {
        this.id = id;
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) { this.estoque = estoque; }
}