package ejercicio1;

public class InvalidLineFormatException extends Exception{

    public InvalidLineFormatException(int counter, String message) {

         super("Error en la línea: " + counter + message);

    }


}
