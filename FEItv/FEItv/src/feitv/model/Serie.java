package feitv.model;

// classe serie herda os atributos da classe video
public class Serie extends Video {

    // atributo especifico de serie
    private int temporadas;

    // construtor responsavel por criar uma serie
    public Serie(
            String nome,
            String descricao,
            int temporadas
    ) {

        // chama o construtor da classe pai
        super(nome, descricao);

        // define a quantidade de temporadas
        this.temporadas = temporadas;
    }

    // retorna a quantidade de temporadas
    public int getTemporadas() {
        return temporadas;
    }
}