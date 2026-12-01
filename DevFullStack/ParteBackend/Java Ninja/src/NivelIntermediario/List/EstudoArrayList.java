package NivelIntermediario.List;
import java.util.ArrayList;
import java.util.List;

public class EstudoArrayList {
    public static void main(String[] args) {

        // alt +enter - importar classe
        List<String> listaDeCompras = new ArrayList<>();

        listaDeCompras.add("Picanha");
        listaDeCompras.add("Carvão");
        listaDeCompras.add("Pão de alho");
        listaDeCompras.add("Coca-Cola");
        listaDeCompras.add(1, "Sal Grosso");


        // interar arraylist que nem os array
        for(String s: listaDeCompras){
            System.out.println(s);
        }
         boolean eVazia = listaDeCompras.isEmpty();
        System.out.println("Lista Vazia? " + eVazia);

        System.out.println(listaDeCompras.size());
        listaDeCompras.add("Arroz");
        System.out.println(listaDeCompras.contains("Arroz"));
        System.out.println("------------------------");
        System.out.println(listaDeCompras);
        listaDeCompras.forEach(produto -> System.out.println(produto));
        System.out.println("------------------------");
        listaDeCompras.clear();
        System.out.println(listaDeCompras);






    }
}
