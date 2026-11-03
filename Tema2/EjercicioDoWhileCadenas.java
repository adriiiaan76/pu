package Tema2;

public class EjercicioDoWhileCadenas {

    public static void main(String[] args) {

        String usuarioBD = "javgui709";
        String passwordBD = "69696969";

        String usuario , password;
        int numIntentos = 3;
        boolean accesoConcedido = false;

        do{
            usuario = IO.readln("Dime tu usuario:");
            password = IO.readln("Dime tu contraseña:");

            if (usuario.equals(usuarioBD) && password.equals(passwordBD)) {
                accesoConcedido = true;
                IO.println("Bienvenido");
                
                
            } else {
                numIntentos = numIntentos - 1;
                IO.println("Error en las creedenciales");
                
            }




        } 
        while (numIntentos > 0 && accesoConcedido == false);

        
    } 
   
    
}
