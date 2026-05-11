package br.com.alura.minhasmusicas.modelos;

public class Musica extends Audio {
    private String titulo,album, artista, genero;

    public String getAlbum() {
        return album;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public int getClassificacao() {
        if (this.getTotalReproducao() > 200) {
            return 10;
        } else {
            return 7;
        }
    }
}
