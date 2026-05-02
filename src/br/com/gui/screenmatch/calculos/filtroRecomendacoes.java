package br.com.gui.screenmatch.calculos;

public class filtroRecomendacoes {
    public void filtrar(Classificavel classificavel){
        if(classificavel.getClassificacao() > 4){
            System.out.println("Muito bom");
        }else if(classificavel.getClassificacao() > 2){
            System.out.println("Bom");
        } else {
            System.out.println("Fora de hype");
        }
    }
}
