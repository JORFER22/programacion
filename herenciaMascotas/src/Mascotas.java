import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Mascotas {

    protected String nombre;
    protected int edad;
    protected String estado;
    protected LocalDate fechaNacimientento;

    private final DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Mascotas(String nombre, int edad, String estado, LocalDate fechaNacimientento) {
        this.nombre = nombre;
        this.edad = LocalDate.now().getYear()-fechaNacimientento.getYear();
        this.estado = estado;
        this.fechaNacimientento = fechaNacimientento;
    }


    /*mestra*/
    protected String muestra(){
        StringBuilder s= new StringBuilder();
        s.append("Nombre ").append(this.nombre).append("\n");
        s.append("Edad").append(this.edad).append("\n");
        s.append("Estado").append(this.estado).append("\n");
        s.append("Fecha de nacimiento ").append(this.fechaNacimientento.format(formatter)).append("\n");

        return s.toString();
    }

    /*hablar*/
    public abstract String hablar();

    /*cumpleaños*/
    public String cumpleanos(){
        String cumpleanos="La mascota "+this.nombre+" celebra su cumpleaños "+this.fechaNacimientento;
        this.estado="feliz";
        return cumpleanos;
    }

    /*morir*/

    public String morir() {
        String morir = "La mascota " + this.nombre + " ha fallecido hoy " + LocalDate.now();
        this.estado="Fallecido";
        return morir;
    }




}
