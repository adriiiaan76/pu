package Tema2.bucles;

public class EjercicioPintarDigitos {
    public static void main(String[] args) {

        int numero;
        int digito = 0;
         numero =  Integer.parseInt(IO.readln("Dime algun numero:"));

        while(numero !=0){
        
            digito = digito % 10;
            numero = numero /10;
             IO.println(digito);
            
            

        
        }
        
        
    }
    
}
