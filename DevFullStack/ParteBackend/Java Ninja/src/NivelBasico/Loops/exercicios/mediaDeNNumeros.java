package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class mediaDeNNumeros {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de números pra média : ");
        int n1 = sc.nextInt();
        double soma = 0;
        for (int i = 1; i <= n1; i++) {
            System.out.println("Digite o da média: ");
            soma += sc.nextDouble();
        }
        System.out.println("Media dos números: "+soma/ n1);
        sc.close();




    }
}
