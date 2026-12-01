package NivelBasico.Arrays;

import java.util.Arrays;

public class array1 {
    public static void main(String[] args) {


   /*     String[] frutas;*/
        int[] numeros = {1,2,3,4,5,};

        /*frutas = new String[]{"Maça","Morango","Banana","Abacaxi"};*/



        System.out.println(numeros[0]);
        System.out.println(numeros[1]);
        System.out.println(numeros[2]);
        System.out.println(numeros[3]);
        System.out.println(numeros[4]);
        System.out.println("-----------------------------------");
        System.out.println(numeros.length);

        System.out.println("-----------------------------------");
        System.out.println(Arrays.toString(numeros));
        System.out.println("-----------------------------------");

        for (int numero: numeros){
            System.out.println(numero);
        }
        numeros[0] = 10;
        System.out.println("-----------------------------------");
        System.out.println(numeros[0]);
    }
}
