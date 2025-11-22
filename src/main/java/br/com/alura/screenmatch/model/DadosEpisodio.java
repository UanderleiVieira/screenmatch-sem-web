package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosEpisodio(@JsonAlias("Title") String titulo,
                            @JsonAlias("Released") String lancamento,
                            @JsonAlias("Episode") Integer numeroEpidosio,
                            @JsonAlias("imdbRating") String classificacao) {
}
