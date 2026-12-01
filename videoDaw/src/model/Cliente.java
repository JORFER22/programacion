package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.PrimitiveIterator;

public class Cliente {


    private final String DNI;
    private final String nombre;
    private String numSocio;
    private String direccion;
    private final LocalDate fechaNacimiento;
    private LocalDate fechaBaja;

    private Pelicula[] peliculasAlquiladas;
    private int numAlquiladas;

    private final DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Cliente(String DNI, String nombre, String numSocio, LocalDate fechaNacimiento, String direccion) {
        this.DNI = DNI;
        this.nombre = nombre;
        this.numSocio = numSocio;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;

        this.fechaBaja=null;
        this.peliculasAlquiladas= new Pelicula[5];
    }

    public Pelicula[] getPeliculasAlquiladas() {
        return peliculasAlquiladas;
    }

    public void setPeliculasAlquiladas(Pelicula[] peliculasAlquiladas) {
        this.peliculasAlquiladas = peliculasAlquiladas;
    }

    public String getDNI() {

        return this.DNI;
    }

    public String getNombre() {

        return this.nombre;
    }

    public String getNumSocio() {

        return this.numSocio;
    }

    public String getDireccion() {

        return this.direccion;
    }

    public LocalDate getFechaNacimiento() {

        return this.fechaNacimiento;
    }

    public LocalDate getFechaBaja() {

        return this.fechaBaja;
    }

    public int getNumAlquiladas() {
        return this.numAlquiladas;
    }

    public void setDireccion(String direccion) {

        this.direccion = direccion;
    }

    public void setFechaBaja(LocalDate fechaBaja) {

        this.fechaBaja = fechaBaja;
    }

    public void setNumAlquiladas(int numAlquiladas) {
        this.numAlquiladas = numAlquiladas;
    }

    public boolean alquilerPelicula (Pelicula pelicula, Cliente cliente){
        boolean resultado= false;
        if (pelicula !=null || cliente != null){
            if (pelicula.getFechaBaja()==null || pelicula.isAlquilada()==false){
                peliculasAlquiladas[numAlquiladas]=pelicula;
                numAlquiladas++;
                resultado=true;
            }
        }
        return resultado;
    }


    private void ampliarPeliculasAlquiladas(){
        Pelicula[] aux=new Pelicula[this.peliculasAlquiladas.length+10];
        for (int i = 0; i < peliculasAlquiladas.length; i++) {
           aux[i]=this.peliculasAlquiladas[i];
        }
        this.peliculasAlquiladas=aux;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("DNI= ").append(DNI).append("\n");
        sb.append("Nombre= ").append(nombre).append("\n");
        sb.append("Numero de Socio= ").append(numSocio).append("\n");
        sb.append("Direccion= ").append(direccion).append("\n");
        sb.append("Fecha de nacimiento= ").append(fechaNacimiento.format(formatter)).append("\n");
        sb.append("Fecha de Baja= ").append(fechaBaja).append("\n");
        return sb.toString();
    }

}
