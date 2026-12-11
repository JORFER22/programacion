package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Piloto extends Humanoide {
    private TipoNave nave;
    private Rango rango;
    private int idPiloto;
    private String indicativo;
    private LocalDate fechaAlta;
    private int horasVuelo;
    private double punteria;
    private double maniobra;
    private static int contadorPiloto=0;

    private final DateTimeFormatter formato= DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Piloto(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String numIdentificacion, TipoNave nave, Rango rango, String indicativo, int horasVuelo, double punteria, double maniobra) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen, numIdentificacion);
        this.nave=nave;
        this.rango=rango;
        this.idPiloto=++contadorPiloto;
        this.indicativo=indicativo;
        this.fechaAlta= LocalDate.now();
        this.horasVuelo=horasVuelo;
        this.punteria=punteria;
        this.maniobra=maniobra;
    }

    @Override
    public String getDEI() {
        return super.getDEI();
    }

    public TipoNave getNave() {
        return this.nave;
    }

    public Rango getRango() {
        return this.rango;
    }

    public int getIdPiloto() {
        return this.idPiloto;
    }

    public String getIndicativo() {
        return this.indicativo;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public int getHorasVuelo() {
        return this.horasVuelo;
    }

    public double getPunteria() {
        return this.punteria;
    }

    public double getManiobra() {
        return this.maniobra;
    }

    public static int getContadorPiloto() {
        return contadorPiloto;
    }

    public double calcularEficiencia(){
        double eficiencia= ((this.punteria+maniobra)/2+Math.min(this.horasVuelo/100.0,10));
        return eficiencia;
    }

    @Override
    public String muestra() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Nave: ").append(nave).append("\n");
        sb.append("Rango: ").append(rango).append("\n");
        sb.append("idPiloto. ").append(idPiloto).append("\n");
        sb.append("Indicativo; ").append(indicativo).append("\n");
        sb.append("Fecha de alta: ").append(this.fechaAlta.format(formato)).append("\n");
        sb.append("Horas de vuelo: ").append(horasVuelo).append("\n");
        sb.append("Punteria: ").append(punteria).append("\n");
        sb.append("Maniobra: ").append(maniobra).append("\n");
        sb.append("Eficiencia: ").append(calcularEficiencia()).append("\n");
        return sb.toString();
    }
}
