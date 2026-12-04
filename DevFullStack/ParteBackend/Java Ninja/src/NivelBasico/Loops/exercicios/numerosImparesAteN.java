package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class numerosImparesAteN {
    public static void main(String[] args) {



        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for (int i = 0; i <= n1; i+=1) {
            if (i % 2 == 0) {
                // nada
            }else  {
                System.out.println(i);
            }

        }

    }
}
