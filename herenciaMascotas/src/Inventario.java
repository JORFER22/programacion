public class Inventario {
    private Mascotas[]inventario= new Mascotas[10];

    private String nombre;
    private int numMascotas;

    public Inventario(String nombre){
        this.nombre=nombre;
        this.numMascotas=0;
    }

    public String getNombre() {
        return nombre;
    }
    public Mascotas getMacotasByNombre(String nombre){
        if (this.numMascotas>0){
            for (int i = 0; i < this.numMascotas; i++) {
                if (this.inventario[i].nombre.equalsIgnoreCase(nombre)){
                    return this.inventario[i];
                }

            }
        }
        return null;
    }
    
    public String getInfoInventarip(){
        StringBuilder info= new StringBuilder();
        if (this.numMascotas>0){
            for (int i = 0; i < this.numMascotas; i++) {
                info.append(this.inventario[i].muestra()).append("\n");
            }
        }
        return info.toString();
    }

}
