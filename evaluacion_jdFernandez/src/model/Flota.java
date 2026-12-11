package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Flota {
    private String nombre;
    private String codigo;
    private LocalDate fechaCreacion;
    private Comandante almirante;
    private int maximoEscuadrones;
    private Escuadron[] escuadrones;
    private Piloto[] reserva;

    private static int contadorreserva;
    private static int contadorEscuadrones;
    private final DateTimeFormatter formato= DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Flota(String nombre, String codigo, int maximoEscuadrones) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.fechaCreacion= LocalDate.now();
        this.almirante = getAlmirante();
        this.maximoEscuadrones = maximoEscuadrones;
        this.escuadrones = new Escuadron[maximoEscuadrones];
        this.reserva=new Piloto[10];
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public Comandante getAlmirante() {
        return almirante;
    }

    public int getMaximoEscuadrones() {
        return maximoEscuadrones;
    }

    public static int getContadorEscuadrones() {
        return contadorEscuadrones;
    }

    public static int getContadorreserva() {
        return contadorreserva;
    }

    public Piloto[] getReserva() {
        return this.reserva;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Codigo: ").append(codigo).append("\n");
        sb.append("FechaCreacion. ").append(fechaCreacion).append("\n");
        sb.append("Almirante: ").append(almirante).append("\n");
        sb.append("Maximo de escuadrones: ").append(maximoEscuadrones).append("\n");
        return sb.toString();
    }


    public int buscarPilotoDIEindentificativo(Piloto piloto){
        int index=-1;
        if (contadorreserva>0){
            for (int i = 0; i < contadorreserva; i++) {
                if (reserva[i].getDEI().equalsIgnoreCase(piloto.getDEI()) && reserva[i].getIndicativo().equalsIgnoreCase(piloto.getIndicativo())){
                    index=i;
                    break;
                }
            }
        }
        return index;
    }

    public boolean asignarPilotoEscuadron(Piloto piloto, Escuadron escuadron){
        boolean resultado= false;
        if (piloto!=null && escuadron!=null){
            int index= buscarPilotoDIEindentificativo(piloto);
            if (escuadron.getNumPilotos()<escuadron.getPilotosRegistrados().length){
                if (index!=-1){
                    ;
                }
            }
        }
        return resultado;
    }

    public boolean registrarPiloto(Piloto piloto){
        boolean resultado =false;
        if (piloto!=null){
            int index= buscarPilotoDIEindentificativo(piloto);
            if (index==-1){
                if (contadorreserva==reserva.length){
                    aumentarReserva();
                }
                this.reserva[contadorreserva]=piloto;
                contadorreserva++;
                resultado = true;
            }
        }
        return resultado;
    }


    public void aumentarReserva(){
        Piloto[]aux= new Piloto[this.reserva.length*2];
        for (int i = 0; i < contadorreserva; i++) {
            aux[i]=reserva[i];
        }
        this.reserva=aux;
    }


}
