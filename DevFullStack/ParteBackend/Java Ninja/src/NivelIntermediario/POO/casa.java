package NivelIntermediario.POO;

public class casa {
    public static void main(String[] args) {
        // Criando o objeto casa
        plantaDaCasa casa = new plantaDaCasa();

        // Iniciando os atributos (variaveis) (caracteristicas)
        casa.numeroDeBanheiros = 2;
        casa.numeroDeQuartos = 4;
        casa.metragem = 100;
        casa.material = "Tijolo";
        casa.cor = "Azul";


        // inicializando os métodos (comportamento) (ações)
        casa.construir();
        System.out.println("------------------------");
        casa.pintar();
    }
}
