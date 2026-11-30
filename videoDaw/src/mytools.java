import java.util.Scanner;
public class mytools {
    Scanner sc= new Scanner(System.in);


    public static String leerTextoPantalla(String mensaje){
        Scanner sc = new Scanner(System.in);
        IO.println(mensaje);
        return sc.nextLine();
    }

    public static boolean comprobarPatron(String patron, String texto){
        boolean isOk = false;
        isOk = texto.matches(patron);
        return isOk;
    }

    /*comprobacion de patrones*/
    public static String comprobarPatronRepetidamente(String patron, String mensaje){
        boolean isOk = false;
        String texto = "";

        do{
            texto = mytools.leerTextoPantalla(mensaje);
            isOk = mytools.comprobarPatron(patron, texto);
            if(!isOk){
                IO.println("El formato es incorrecto, vuelva a intentarlo");
            }
        }while(!isOk);

        return texto;
    }

}
