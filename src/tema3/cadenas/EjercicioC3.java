package tema3.cadenas;

public class EjercicioC3 {
    static void main(String[] args) {
        String frase = IO.readln("Dime la frase ");
        String[] palabras=frase.split(" ");
        for (int i=0;i< palabras.length;i++){
            IO.println( "La palabra " + palabras[i] + " esta en la posición " + (i+1) + " en esta frase");

        }
    }
}
