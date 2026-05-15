package feitv.controller;

// import da ListaDAO porque é ele quem conversa diretamente com o noosso banco
import feitv.dao.ListaDAO;

// arraylist será usado para armazenar as listas e vídeos retornados
import java.util.ArrayList;

public class ListaController {

    // cria uma nova lista para o usuário
    public void criarLista(
            String nome,
            int usuarioId
    ) {

        // cria um objeto DAO para acessar o banco
        ListaDAO listaDAO = new ListaDAO();

        // chamamos o método do dao que salva a lista no banco
        listaDAO.criarLista(nome, usuarioId);
    }

    //listar todas as listas do usuário
    public ArrayList<String[]> listarListas(
            int usuarioId
    ) {

        ListaDAO listaDAO = new ListaDAO();

        // devove todas as listas encontradas no banco
        return listaDAO.listarListas(usuarioId);
    }

    //  retorna os vídeos de uma lista específica
    public ArrayList<String[]> listarVideosDaLista(
            int listaId
    ) {

        ListaDAO listaDAO = new ListaDAO();

        // busca os vídeos que se relacionados à lista selecionada
        return listaDAO.listarVideosDaLista(listaId);
    }

    // responsável por adicionar um vídeo em uma lista
    public void adicionarVideoNaLista(
            int listaId,
            String nomeVideo
    ) {

        ListaDAO listaDAO = new ListaDAO();

        // Envia para o DAO qual lista receberá o vídeo
        listaDAO.adicionarVideoNaLista(
                listaId,
                nomeVideo
        );
    }

    // responsável por remover um vídeo que vc seleciona da lista
    public void removerVideoDaLista(
            int listaId,
            String nomeVideo
    ) {

        ListaDAO listaDAO = new ListaDAO();

        // remove o vídeo selecionado da lista
        listaDAO.removerVideoDaLista(
                listaId,
                nomeVideo
        );
    }

    // responsável por excluir uma lista inteira
    public void excluirLista(int listaId) {

        ListaDAO listaDAO = new ListaDAO();

        // exclui a lista complet do banco
        listaDAO.excluirLista(listaId);
    }
}