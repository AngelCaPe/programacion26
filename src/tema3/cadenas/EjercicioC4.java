package tema3.cadenas;

import java.lang.reflect.Array;

import static java.lang.String.join;

public class EjercicioC4 {
    static String nombreOrdenado(String nombre) {
        String temp = "xd";
        String nombreFinal = "";
        for (int i = 0; i < nombre.length(); i++) {
            if (nombre.charAt(i) == ',') {
                temp = nombre.substring(i + 1, nombre.length());
                StringBuilder sb = new StringBuilder(nombre);
                StringBuilder sb2= new StringBuilder();
                sb.delete(i, nombre.length());
                sb2.append(temp).append(" ").append(sb);


                nombreFinal = sb2.toString();
            }

        }
        return nombreFinal;
    }
            static void main (String[]args){
                String frase = IO.readln("Dime el nombre en este formato: Apellido1 Apellido2, Nombre ");
               IO.println(nombreOrdenado(frase));

            }
        }
