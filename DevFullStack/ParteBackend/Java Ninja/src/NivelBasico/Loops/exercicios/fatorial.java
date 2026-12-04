package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class fatorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        long fat = 1;

        for (int i = 1; i <= n1; i++) {
            fat*= i ;
        }
        System.out.println(fat);


    }
}
