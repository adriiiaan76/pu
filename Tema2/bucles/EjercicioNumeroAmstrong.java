package Tema2.bucles;

public class EjercicioNumeroAmstrong {
    public static void main(String[] args) {

        int acumulador;
        int contador;
        int digito;
        int numero;
        int numTeclado;
    
        
        numTeclado =  Integer.parseInt(IO.readln("Dime algun numero:"));
        numero = numTeclado;

        
          while(numero !=0){
            numero = numero /10;
            contador++;
        }

        IO.println("El numero de digitos es :" + contador);
    
          
        numero = numTeclado;

        while(numero != 0){
        
            digito = digito % 10;

            acumulador += Math.pow(digito , contador);

             IO.println(digito);
             numero = numero /10;
        
    }
    IO.println("La suma es : " + acumulador);

    if (numTeclado == acumulador){

        IO.println("Es un numero de Amstrong");
    } else {
        IO.println("No es un numero de Amstrong");
    }
     

     
}
}
