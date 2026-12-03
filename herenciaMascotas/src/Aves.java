import java.time.LocalDate;

public abstract class Aves extends Mascotas {

    protected String pico;
    protected boolean vuela;

    public Aves(String nombre, int edad, String estado, LocalDate fechaNacimientento, String pico, boolean vuela) {
        super(nombre, edad, estado, fechaNacimientento);
        this.pico=pico;
        this.vuela=vuela;
    }

    public String getPico() {
        return pico;
    }

    public boolean isVuela() {
        return vuela;
    }

    public abstract String volar();

}
