import model.Cliente;
import model.Pelicula;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class videoDaw {
    private String CIF;
    private String direccion;
    private LocalDate fechaAlta;

    private Pelicula[] peliculas ;
    private Cliente[] clientes;
    private int numPeliculas;
    private int numClientes;

    private final DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public videoDaw(String CIF, String direccion){
        this.CIF= CIF;
        this.direccion=direccion;
        this.fechaAlta=LocalDate.now();

        this.peliculas= new Pelicula[100];
        this.clientes= new Cliente[100];
        this.numPeliculas=0;
        this.numClientes= 0;

    }

    public String getCIF() {
        return this.CIF;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    @Override
    public String toString() {
        StringBuilder sb= new StringBuilder();
        sb.append("CIF: ").append(this.CIF).append("\n");
        sb.append("Direccion: ").append(this.direccion).append("\n");
        sb.append("Fecha de alta: ").append(this.fechaAlta.format(formatter)).append("\n");
        return super.toString();
    }
    /*metodo para alquilar una pelicula*/
    public boolean alquilar(Cliente cliente,Pelicula pelicula){
        boolean resultado = false;
        if (cliente.alquilerPelicula(pelicula, cliente)== true){
            pelicula.setFechaAlquiler(LocalDateTime.now());
            pelicula.setAlquilada(true);
            resultado=true;
        }
        return resultado;
    }

    /*metodo para devolver una pelicula */
    public boolean devolverPelicula(Cliente cliente,Pelicula pelicula) {
        boolean resultado = false;
        for (int i = 0; i < cliente.getPeliculasAlquiladas().length; i++) {
            if (cliente.getPeliculasAlquiladas()[i] == pelicula) {
                if (pelicula.isAlquilada() == true) {
                    pelicula.setAlquilada(false);
                    pelicula.setFechaAlquiler(null);
                    resultado = true;
                }

            }
        }
        return resultado;
    }


/* metodo para ampliar la dimension*/
    public boolean registroCl(Cliente registroCliente){
        boolean resultado= false;
        for (int i =0; i<clientes.length; i++){
            if (clientes)
            if(this.numClientes<this.clientes.length){
                this.clientes[numClientes]=registroCliente;
                numClientes++;
                resultado=true;
            }else if (this.numClientes>=this.clientes.length){
                this.ampliarDimensionCliente();
                this.clientes[numClientes]=registroCliente;
                numClientes++;
                resultado=true;
            }
        }

        return resultado;
    }


    public boolean registroPe(Pelicula registroPelicula ){
        boolean resultado = false;
        if (this.numPeliculas<this.peliculas.length){
            this.peliculas[numPeliculas]=registroPelicula;
            numPeliculas++;
            resultado=true;
        }else if (this.numPeliculas>=this.peliculas.length){
             ampliarDimensionPelicula();
             this.peliculas[numPeliculas]=registroPelicula;
             numPeliculas++;
             resultado=true;
        }
        return resultado;
    }



    /*Ampliar dimension del array de cliente */
    private void ampliarDimensionCliente(){
        /*Aca se crea un auxiliar el cual va a sumar la longitud del array anterior y sumando 100 espacios mas a esa longitud*/
        Cliente [] clAux= new Cliente[this.clientes.length+100];
        for (int i =0 ; i < clientes.length; i++){
            clAux[i]=this.clientes[i];
        }
        this.clientes=clAux;
    }


    /*Ampliar dimension del array de pelicula*/
    private void ampliarDimensionPelicula(){
        Pelicula[] peAux= new Pelicula[this.peliculas.length+100];
        for (int i = 0 ; i < peliculas.length; i++){
            peAux[i]=this.peliculas[i];
        }
        this.peliculas=peAux;
    }

}
