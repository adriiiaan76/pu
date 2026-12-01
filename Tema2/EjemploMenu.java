package Tema2;
 public class EjemploMenu {

    public static void main(String[] args) {

        double saldo = 5500.0;
        double ingreso = 0;

        int opcion = 9;

        do{
            
            IO.println("1. Consultar Saldo");
            IO.println("2. Depositar Dinero");
            IO.println("3. Saludar al director");
            IO.println("4. Salir");

            opcion = Integer.parseInt(IO.readln("Elige una opcion (1-4): "));

            switch(opcion){

                case 1 -> {
                    IO.println("Tu saldo es de " + saldo + "euros");

        } 
        case 2 ->{
            ingreso = Double.parseDouble(IO.readln("Cunato quieres ingresar?"));
            if(ingreso > 0){
                 saldo = saldo + ingreso;

            } else {
                IO.println("Cantidad de ingreso incorrecta");
            }
          
        }
        case 3 ->{
            IO.println("Hola que tal todo, ¿mi dinero esta creciendo?");

        } 
        case 4 ->{
            IO.println("Hasta otro dia");
        }
        default ->{
            IO.println("opcion incorrecta, elige entre 1,2,3,4");
        }

        }

        } while (opcion != 4); 

        
    }

    
}