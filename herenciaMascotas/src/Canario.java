import java.time.LocalDate;

public class Canario extends Aves{

    private String color;
    private boolean canta;

    public Canario(String nombre, int edad, String estado, LocalDate fechaNacimientento, String pico, boolean vuela,String color, boolean canta) {
        super(nombre, edad, estado, fechaNacimientento, pico, vuela);
        this.color=color;
        this.canta=canta;
    }


    public String getColor() {
        return color;
    }

    public boolean isCanta() {
        return canta;
    }

    public void setCanta(boolean canta) {
        this.canta = canta;
    }

    @Override
    public String volar() {
        return this.vuela ? "SI" : "NO";
    }

    @Override
    public String hablar() {
        return "pio pio";
    }

    @Override
    protected String muestra() {
        StringBuilder sb= new StringBuilder();
        sb.append(super.muestra());
        sb.append("Pico").append(pico).append("\n");
        sb.append("Vuela ").append(vuela?"SI":"NO").append("\n");
        sb.append("COlor").append(color).append("\n");
        sb.append("canta").append(canta?"SI":"NO").append("\n");
        return super.muestra();
    }
}
