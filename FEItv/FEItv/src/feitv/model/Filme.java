package feitv.model;

// classe filme herda tudo da classe video
public class Filme extends Video {

    // atributo especifico de filme
    private int duracao;

    // construtor responsavel por criar um filme
    public Filme(String nome, String descricao, int duracao) {

        // chama o construtor da classe pai video
        super(nome, descricao);

        // define a duracao do filme
        this.duracao = duracao;
    }

    // retorna a duracao do filme
    public int getDuracao() {
        return duracao;
    }
}