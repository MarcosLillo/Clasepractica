public class Mascota {
    private String nombre;
    private String especie;
    private boolean atendida = false;

    public Mascota(String nombre, String especie) {
        this.nombre = nombre;
        this.especie = especie;
        this.atendida = false;
    }

    public String getNombre() {
        return nombre;
    }
    public void isAtendida(){
        if (atendida == true){
            System.out.println("La mascota esta atendida ");
        }
    }
    public void recibirTratamiento(){
        this.atendida=false;
    }
}
