package NivelBasico.HashMapETreemap;

import java.util.HashMap;
import java.util.Map;

public class EstuidoDeHashMap {
    public static void main(String[] args) {

        HashMap<String, Double> notasAlunos = new HashMap<>();

        // adicionar valor
        notasAlunos.put("Pedro", 9.5);
        notasAlunos.put("Lucas", 8.0);
        notasAlunos.put("Alice", 7.0);

        //buscar chave
        notasAlunos.get("Pedro");


        //iterar no Hashmap

        // iteração através da chave (key set )
        for (String aluno : notasAlunos.keySet()){
            double nota = notasAlunos.get(aluno);
            System.out.println(aluno + " - " + nota);
        }

       /* System.out.println("------------------------------");
        double  nota1 = notasAlunos.get("ALice");
        System.out.println("Nota da Alice" + " - " + nota1);*/

        System.out.println("------------------------------");


        // iteraração atrávez do entryset pegando a chave e o valor
        for (Map.Entry<String, Double> nota : notasAlunos.entrySet()){
            String nome = nota.getKey();
            double valor = nota.getValue();
            System.out.println(nome + " - " + valor);
        }

        int tamanho = notasAlunos.size();
        System.out.println(tamanho);



    }
}
