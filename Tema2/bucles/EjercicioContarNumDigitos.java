package Tema2.bucles;

public class EjercicioContarNumDigitos {
    public static void main(String[] args) {

        int numero =0;
        int contador= 0;
        numero =  Integer.parseInt(IO.readln("Dime algun numero:"));

        while(numero !=0){
            numero = numero /10;
            contador++;
        }

        IO.println("El numero de digitos es: " + contador);
            
            
        }
        
    }
    

