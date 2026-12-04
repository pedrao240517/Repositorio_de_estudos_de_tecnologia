package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class MultiploDeTres {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int cont = 0 ;
        for (int i = 1; i <= n1; i++) {
            if (i%3==0){
                cont++;
            }
        }
        System.out.println(cont);
    }
}

