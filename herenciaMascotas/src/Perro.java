import java.time.LocalDate;

public class Perro extends Mascotas {

    private String raza;
    private boolean pulgas;


    public Perro(String nombre, int edad, String estado, LocalDate fechaNacimientento, String raza) {
        super(nombre, edad, estado, fechaNacimientento);
        this.raza=raza;
        this.pulgas=false;
    }

    public String getRaza() {
        return this.raza;
    }

    public boolean isPulgas() {
        return this.pulgas;
    }

    public void setPulgas(boolean pulgas) {
        this.pulgas = pulgas;
    }

    @Override
    protected String muestra() {
        StringBuilder sb= new StringBuilder();
        sb.append(super.muestra());
        sb.append("Raza ").append(this.raza).append("\n");
        String s = this.pulgas ? "SI" : "NO";

        sb.append("Pulgas ").append(s).append("\n");
        return sb.toString();
    }

    @Override
    public String hablar() {
        return "wau wau";
    }
}
