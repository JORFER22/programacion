import java.time.LocalDate;

public class Loro extends Aves{

    private String origen;
    private boolean habla;

    public Loro(String nombre, int edad, String estado, LocalDate fechaNacimientento, String pico,boolean vuela, String origen, boolean habla) {
        super(nombre, edad, estado, fechaNacimientento, pico, vuela);
        this.origen=origen;
        this.habla=habla;
    }

    public String getOrigen() {
        return origen;
    }

    public boolean isHabla() {
        return habla;
    }

    public void setHabla(boolean habla) {
        this.habla = habla;
    }

    @Override
    public String volar() {
        return this.vuela ? "SI" : "NO";
    }

    @Override
    public String hablar() {
        return this.habla?"HOLA":"GRRRR";
    }

    public String saludar(){
        return this.habla?"hola, tu cara es rara":"grrrr";
    }

    @Override
    public String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb .append("Pico").append(pico).append("\n");
        sb.append("vuela").append(vuela?"SI":"NO").append("\n");
        sb.append("origen = ").append(origen).append("\n");
        sb.append("habla=").append(habla?"SI":"NO").append("\n");

        return super.muestra();
    }
}
