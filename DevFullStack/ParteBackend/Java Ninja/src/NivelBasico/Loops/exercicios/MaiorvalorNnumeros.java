package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class MaiorvalorNnumeros {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Quantidade de dígitos desejados: ");
        int n1 = sc.nextInt();
        int maior = Integer.MIN_VALUE;
        for (int i = 1; i <= n1; i++) {
            System.out.print(i + ": ");
            int n2 = sc.nextInt();
            if (n2 > maior) {
                maior = n2;
            }
        }
        System.out.println("O maior número é: "+maior);








    }
}
