package br.com.hlh.screenmatch.principal;

import br.com.hlh.screenmatch.service.ConsumoAPI;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();

    private final String ENDERECO = "https://www.omdbapi.com/?t=";
    private final String APY_KEY = "&apikey=c7fa143b";

    public void exibeMenu(){
        System.out.println("Digite o nome da séria para buscar: ");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + APY_KEY);
    }
}