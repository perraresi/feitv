package feitv.model;

// usado para armazenar os videos dentro da lista
import java.util.ArrayList;

public class ListaReproducao {

    // nome da lista
    private String nome;

    // usuario dono da lista
    private Usuario usuario;

    // lista que armazena os videos
    private ArrayList<Video> videos;

    // construtor responsavel por criar a lista
    public ListaReproducao(String nome, Usuario usuario) {

        this.nome = nome;
        this.usuario = usuario;

        // inicia a lista vazia
        this.videos = new ArrayList<>();
    }

    // adiciona um video na lista
    public void adicionarVideo(Video video) {

        videos.add(video);
    }

    // remove um video da lista
    public void removerVideo(Video video) {

        videos.remove(video);
    }

    // mostra todos os videos da lista
    public void listarVideos() {

        System.out.println("Lista: " + nome);

        // percorre todos os videos da lista
        for (Video video : videos) {

            System.out.println(
                    "- " + video.getNome()
            );
        }
    }

    // retorna o nome da lista
    public String getNome() {
        return nome;
    }

    // retorna o usuario dono da lista
    public Usuario getUsuario() {
        return usuario;
    }
}