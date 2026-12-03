package tema3.cadenas;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MasterMind {
    static int generarNumero(int min, int max) {

        return (int) (Math.random() * (max - min + 1)) + min;
    }
    static void pintaNumero(int[] arry){

    }
     /*
        El ordenador genera aleatoriamente un número de 4 cifras
        Tenéis 10 intentos para adivinarlo
        En cada intento el ordenador te responde con:
        - Números de muertos: de tús números cuántos coinciden en la misma posición
        - Números de heridos: de tús números cuáles están, pero no en la misma posición

    */


    static void main() {
        int[]numero={generarNumero(1,9),generarNumero(1,9),generarNumero(1,9),generarNumero(1,9)};
        String numerojug= (IO.readln("Dime un numero de 4  cifras"));
        StringBuilder sb = new StringBuilder(numerojug);
        for (int i=0;i<sb.length();i++)
         sb.insert(i, )

        }
        }

        }

