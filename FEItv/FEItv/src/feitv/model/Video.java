package feitv.model;

// classe abstrata usada como base para filme e serie
public abstract class Video {

    // nome do video
    private String nome;

    // descricao do video
    private String descricao;

    // quantidade de curtidas
    private int curtidas;

    // id do video no banco
    private int id;

    // construtor responsavel por criar um video
    public Video(String nome, String descricao) {

        this.nome = nome;
        this.descricao = descricao;

        // todo video começa com 0 curtidas
        this.curtidas = 0;
    }

    // adiciona uma curtida
    public void curtir() {

        curtidas++;
    }

    // remove uma curtida
    public void descurtir() {

        // impede que fique negativo
        if (curtidas > 0) {

            curtidas--;
        }
    }

    // retorna o nome do video
    public String getNome() {
        return nome;
    }

    // retorna a descricao do video
    public String getDescricao() {
        return descricao;
    }

    // retorna a quantidade de curtidas
    public int getCurtidas() {
        return curtidas;
    }

    // retorna o id do video
    public int getId() {
        return id;
    }

    // altera o id do video
    public void setId(int id) {
        this.id = id;
    }
}