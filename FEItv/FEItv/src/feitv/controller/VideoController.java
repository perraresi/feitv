package feitv.controller;

// importamos o VideoDAOque é responsável por acessar os dados dos vídeos no banco
import feitv.dao.VideoDAO;

// arrayList será usado para armazenar os vídeos retornados
import java.util.ArrayList;

public class VideoController {

    // responsável por listar todos os vídeos cadastrados
    public ArrayList<String[]> listarVideos() {

        // cria um DAO para acessar o banco
        VideoDAO videoDAO = new VideoDAO();

        // retorna todos os vídeos encontrados
        return videoDAO.listarVideos();
    }

    //responsável por buscar vídeos pelo nome
    public ArrayList<String[]> buscarVideosPorNome(
            String nome
    ) {

        VideoDAO videoDAO = new VideoDAO();

        // busca os vídeos que possuem apenas o nome ou partes pesquisado
        return videoDAO.buscarVideosPorNome(nome);
    }

    // responsável por adicionar uma curtida no vídeo
    public void curtirVideo(String nomeVideo) {

        VideoDAO videoDAO = new VideoDAO();

        //chama o método que aumenta as curtidas do vídeo
        videoDAO.curtirVideo(nomeVideo);
    }

    // responsável por remover uma curtida do vídeo
    public void descurtirVideo(String nomeVideo) {

        VideoDAO videoDAO = new VideoDAO();

        //chama o método que diminui as curtidas do vídeo
        videoDAO.descurtirVideo(nomeVideo);
    }
}