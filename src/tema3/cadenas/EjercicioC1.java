package tema3.cadenas;

public class EjercicioC1 {
    static boolean esPalindromo(StringBuilder sb){
        boolean palindromo=false;
       String mensaje = sb.toString();
       String mensaje2= sb.reverse().toString();
        mensaje=mensaje.toLowerCase().strip();
        mensaje2=mensaje2.toLowerCase().strip();
       if (mensaje.equals(mensaje2)) {
           palindromo = true;


       }
        return palindromo;

    }
    static void main(String[] args) {
        String palabra = IO.readln("Dime una palabra ");
        StringBuilder sb = new StringBuilder(palabra);
        boolean palindromo= false;

        palindromo=esPalindromo(sb);
      if (palindromo){
          IO.println("La palabra " + palabra + " es un palindromo. ");
      }else {
          IO.println("La palabra " + palabra + " no es un palindromo. ");
      }


    }
}
