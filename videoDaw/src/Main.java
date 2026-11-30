import java.util.Scanner;
import model.Pelicula;
import model.Cliente;
import model.TIPO;

void main(String[] args){
    Scanner sc= new Scanner(System.in);
    String formatoFecha="^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$";
    DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd/MM/yyyy");
    String fechaBaja= sc.nextLine();
    String digito = fechaBaja.substring(fechaBaja.length()-4);
    int valor= Integer.parseInt(digito);
    if (fechaBaja.matches(formatoFecha) || (valor-2026)>=18){
        LocalDate fecha = LocalDate.parse(fechaBaja,formatter);
    }else if





}