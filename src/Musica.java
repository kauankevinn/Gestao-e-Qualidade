public class Musica {
    private String titulo;
    private String artista;
    private double duracao;

    //construtor
    public Musica(String titulo, String artista, double duracao){
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

}
