package NivelIntermediario.POO;

public class plantaDaCasa {
    // atributos
    int metragem;
    int numeroDeQuartos;
    int  numeroDeBanheiros;
    String cor;
    String material;

    public void construir(){
        System.out.println("A casa foi construida");
        System.out.println("As carascterísticas da casa são:");
        System.out.println("Metragem: " + metragem);
        System.out.println("Número de quartos " + numeroDeQuartos);
        System.out.println("Número de banheiros " + numeroDeBanheiros);
        System.out.println("Material: " + material);
    }
    public void pintar(){
        System.out.println("A casa foi pintada de: ");
        System.out.println("Cor: " + cor);
    }

    public void mudarCorDaParede(String novaCor){
        cor = novaCor;
    }

    public int somarMetragem(){
        return metragem * (numeroDeQuartos + numeroDeBanheiros);
    }

}
