package NivelIntermediario.POO;

public class casa implements construcao {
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

        int resultado = casa.somarMetragem();
        System.out.println("O resultado da metragem é: " + resultado);

        casa.mudarCorDaParede("Branco");
        casa.pintar();

    }

    @Override
    public void construir() {

    }

    @Override
    public void pintar(String cor) {

    }

    @Override
    public int custoPorMetro(int custoPorMetro) {
        return 0;
    }
}
