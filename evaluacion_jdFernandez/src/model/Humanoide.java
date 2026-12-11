package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Humanoide {
    protected String nombre;
    protected LocalDate fechaNacimiento;
    protected String DEI;
    protected String planetaOrigen;
    protected String numIdentificacion;

    private final DateTimeFormatter formato= DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Humanoide (String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String numIdentificacion){
        this.nombre=nombre;
        this.fechaNacimiento=fechaNacimiento;
        this.DEI=DEI;
        this.planetaOrigen=planetaOrigen;
        this.numIdentificacion=numIdentificacion;

    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getDEI() {
        return DEI;
    }

    public String getPlanetaOrigen() {
        return planetaOrigen;
    }

    public String getNumIdentificacion() {
        return numIdentificacion;
    }

    public String calcularEdad(){
        String edad = "La edad es "+(LocalDate.now().getYear()- this.fechaNacimiento.getYear());
        return edad;
    }
    protected String muestra(){
        StringBuilder sb= new StringBuilder();
        sb.append("Nombre:").append(this.nombre).append("\n");
        sb.append("Fecha de nacimiento ").append(this.fechaNacimiento.format(formato)).append("\n");
        sb.append("DEI ").append(this.DEI).append("\n");
        sb.append(" Planeta de origen ").append(this.planetaOrigen).append("\n");
        sb.append("Numero de identificacion ").append(this.numIdentificacion).append("\n");
        return sb.toString();
    }


}
