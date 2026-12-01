package Tema3.cadenas;

public class Ejercicio1 {
static void main(){

    String cadena =" En un lugar de la mancha de cuyo nombre no quiero de acordarme";

    //busca todas las veces que aparece la subcadena "de" en el texto
    //indicando la posicion donde aparece

    int indice = 0;

    do {
        indice = cadena.indexOf("de", indice);

        if(indice != -1){

            IO.println("Encontrado en :" + indice);
            indice += 2;
        }

    } while(indice != -1);


}
}
