public class Profesor {
    /**
     * Clase profesor
     */
    private String nombre;
    private String especialidad;

    public Profesor(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    /**
     * Muestra el profesor y su especialidad
     */
    public void mostrar() {
        System.out.println("Profesor: " + nombre + " - " + especialidad);
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }
}
