package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class tamanhoDeNumero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int contador = 0;
        do {
            n1 /= 10;
            contador++;
        }while (n1 > 0);
        System.out.println(contador);


    }
}

