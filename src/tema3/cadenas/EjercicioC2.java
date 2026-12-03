package tema3.cadenas;

public class EjercicioC2 {
    static int contarVocales(StringBuilder sb){
        int contador=0;
        for ( int i=0;i<sb.length();i++){
            if (sb.charAt(i)=='a' || sb.charAt(i)=='e' || sb.charAt(i)=='i' ||sb.charAt(i)=='o' || sb.charAt(i)=='u' ){
              contador++;
            }
        }
     return contador;
    }
    static String pasarAMinusculas(String mensaje){
        mensaje=mensaje.toLowerCase();
        return mensaje;
    }
    static void main(String[] args) {
        int vocales=0;
        String mensaje = IO.readln("Dime la frase ");

        StringBuilder sb = new StringBuilder(mensaje);
        mensaje=pasarAMinusculas(mensaje);
        vocales=contarVocales(sb);
        IO.println("Hay " + vocales + " vocales en esta frase. ");

    }
}
