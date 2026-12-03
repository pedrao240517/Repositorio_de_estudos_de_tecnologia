package NivelBasico.HashMapETreemap;

import java.util.TreeMap;

public class estudoDoTreeMap {
    public static void main(String[] args) {

        TreeMap<String, Double> notasAlunos = new TreeMap<>();
        notasAlunos.put("Pedro", 9.5);
        notasAlunos.put("Lucas", 8.0);
        notasAlunos.put("Alice", 7.0);

        for (String aluno : notasAlunos.keySet()){
            double nota = notasAlunos.get(aluno);
            System.out.println(aluno + " - " + nota);
        }

        System.out.println("Primeira chave: " + notasAlunos.firstKey());
        System.out.println("Última chave: " + notasAlunos.lastKey());


    }
}
