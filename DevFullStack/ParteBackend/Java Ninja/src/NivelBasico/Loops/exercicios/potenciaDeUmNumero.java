package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class potenciaDeUmNumero {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int resultado=1;
        for (int i = 0; i < n2; i++) {
            resultado *=n1;

        }
        System.out.println(resultado);


    }
}
