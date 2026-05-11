package br.com.alura.minhasmusicas.principal;

import br.com.alura.minhasmusicas.modelos.MinhasPreferidas;
import br.com.alura.minhasmusicas.modelos.Musica;
import br.com.alura.minhasmusicas.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {
        Musica musica = new Musica();
        musica.setTitulo("Lonely");
        musica.setArtista("Akon");

        for (int i = 0; i < 1000; i++) {
            musica.reproduzir();
        }
        for (int i = 0; i < 50; i++) {
            musica.curtir();
        }
        Podcast podcast = new Podcast();
        podcast.setTitulo("podcast");
        podcast.setHost("rapaz");
        for (int i = 0; i < 5000; i++) {
            podcast.reproduzir();
        }
        for (int i = 0; i < 1000; i++) {
            podcast.curtir();
        }
    MinhasPreferidas minhasPreferidas = new MinhasPreferidas();
        minhasPreferidas.inclui(podcast);
        minhasPreferidas.inclui(musica);


    }

}
