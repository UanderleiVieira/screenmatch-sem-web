package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.DadosEpisodio;
import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.service.ConsumoApi;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {

        SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoApi();
        var json = consumoApi.obterDados("http://www.omdbapi.com/?t=supernatural&episode=1&apikey=410352f3");
        System.out.println(json);

        ConverteDados conversor = new ConverteDados();

        DadosSerie dados = conversor.buscaDados(json, DadosSerie.class);
        System.out.println(dados);

        var json1 = consumoApi.obterDados("http://www.omdbapi.com/?t=supernatural&Season=1&Episode=2&apikey=410352f3");
        DadosEpisodio dadosEpisodio = conversor.buscaDados(json1, DadosEpisodio.class);
        System.out.println(dadosEpisodio);

    }
}
