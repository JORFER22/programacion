package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Escuadron {
    private String nombre;
    private String codigo;
    private LocalDate fechaCreacion;
    private int maximoPilotos;
    private Piloto[] pilotosRegistrados;

    private int numPilotos;
    private final DateTimeFormatter formato= DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public Escuadron(String nombre, String codigo, int maximoPilotos) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.fechaCreacion = LocalDate.now();
        this.maximoPilotos = maximoPilotos;
        this.pilotosRegistrados = new Piloto[maximoPilotos];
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

    public int getMaximoPilotos() {
        return maximoPilotos;
    }

    public Piloto[] getPilotosRegistrados() {
        return pilotosRegistrados;
    }

    public int getNumPilotos() {
        return numPilotos;
    }

    public void setPilotosRegistrados(Piloto[] pilotosRegistrados) {
        this.pilotosRegistrados = pilotosRegistrados;
    }

    private void registrarPilotoEscuadron(Piloto piloto){
        if (piloto != null ){
            int index;
        }
    }

    public int buscarPilotoDIEindentificativo(Piloto piloto){
        int index=-1;
        if (Flota.getContadorreserva()>0){
            for (int i = 0; i < Flota.getContadorreserva(); i++) {
                if (Flota.getReserva[i].getDEI().equalsIgnoreCase(piloto.getDEI()) && reserva[i].getIndicativo().equalsIgnoreCase(piloto.getIndicativo())){
                    index=i;
                    break;
                }
            }
        }
        return index;
    }



    private String mostrarInfoPilotosAsignados(){
        StringBuilder sb= new StringBuilder();
        if (this.numPilotos>0){
            for (int i = 0; i < this.numPilotos; i++) {
                sb.append(this.pilotosRegistrados[i].toString());
            }
        }else {
            sb.append("AUN NO HAY PILOTOS REGISTRADOS EN EL ESCUADRON");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Codigo: ").append(codigo).append("\n");
        sb.append("Fecha de creacion: ").append(fechaCreacion.format(formato)).append("\n");
        sb.append("Maximo de pilotos: ").append(maximoPilotos).append("\n");
        return sb.toString();
    }
}
