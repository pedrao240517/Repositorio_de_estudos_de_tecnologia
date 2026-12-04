package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class somaDeNNúmeros {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int soma = 0 ;
        for (int i = 1; i <= n1; i++) {
            soma += i;
        }
        System.out.println(soma);


    }
}

