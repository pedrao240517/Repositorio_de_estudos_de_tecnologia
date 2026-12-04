package NivelBasico.Loops.exercicios;

import java.util.Scanner;

public class somaDeDigitos {
    public static void main(String[] args) {

        int soma = 0 ;

        Scanner sc = new Scanner(System.in);
        System.out.print("Número desejado: ");
        int n1 = sc.nextInt();
        int temp = Math.abs(n1);

        while (temp > 0) {
            int digitoAtual = temp % 10;
            temp /= 10;
            soma = soma + digitoAtual;

        }
        System.out.println("A soma dos dígitos desse número é: "+soma);
    }
}
