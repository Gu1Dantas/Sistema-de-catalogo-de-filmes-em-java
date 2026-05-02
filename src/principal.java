import br.com.gui.screenmatch.calculos.filtroRecomendacoes;
import modelo.Episodio;
import modelo.Filme;
import modelo.Serie;

public class principal {
    static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.setNome("The batman");
        meuFilme.setAnoDeLancamento(2019);
        meuFilme.setDuracaoEmMinutos(120);

        meuFilme.exibirFichaTecnica();
        meuFilme.avalia(9);
        meuFilme.avalia(10);
        meuFilme.avalia(8);
        System.out.println("Total de avaliações: "+meuFilme.getTotalDeAvaliacoes());
        System.out.println("Nota: "+meuFilme.media());

        Serie minhaSerie = new Serie();
        minhaSerie.setNome("Breaking Bad");
        minhaSerie.setAnoDeLancamento(2013);
        minhaSerie.exibirFichaTecnica();
        minhaSerie.setTemporadas(9);
        minhaSerie.setEpPortemporada(12);
        minhaSerie.setMinutosPorEpisodio(50);

        Episodio primeiro = new Episodio();
        primeiro.setNumero(1);
        primeiro.setSerie(minhaSerie);
        primeiro.setTotalDeVizualizacoes(200);

        filtroRecomendacoes filtro =  new filtroRecomendacoes();
        filtro.filtrar(primeiro);

    }
}
