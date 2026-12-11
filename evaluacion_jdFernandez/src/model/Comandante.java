package model;

import java.time.LocalDate;

public class Comandante extends Piloto {
    private String codComandante;
    private double estrategia;
    private double liderazgo;

    private static int contador=1000;

    public Comandante(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String numIdentificacion, TipoNave nave, Rango rango, String indicativo, int horasVuelo, double punteria, double maniobra, double estrategia, double liderazgo) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen, numIdentificacion, nave, rango, indicativo, horasVuelo, punteria, maniobra);
        this.codComandante=String.format("CMD",contador++);
        this.estrategia=estrategia;
        this.liderazgo=liderazgo;
    }

    public String getCodComandante() {
        return this.codComandante;
    }

    public double getEstrategia() {
        return this.estrategia;
    }

    public double getLiderazgo() {
        return this.liderazgo;
    }

    @Override
    public Rango getRango() {
        return super.getRango();
    }

    @Override
    public double calcularEficiencia() {
        double calcularEficiencia= (((super.calcularEficiencia())/(estrategia+liderazgo))/2);
        return calcularEficiencia();
    }

    @Override
    public String muestra() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("codComandante='").append(this.codComandante).append("\n");
        sb.append("estrategia=").append(this.estrategia).append("\n");
        sb.append("liderazgo=").append(this.liderazgo).append("\n");
        sb.append("Eficiencia: ").append(calcularEficiencia()).append("\n");
        return sb.toString();
    }
}
