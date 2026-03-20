import java.util.ArrayList;

/**
 * Clase Alumno donde se crean los alumnos del programa
 * @author Alejandro
 * @version 1.0
 */
public class Alumno {

    private String nombre;
    private int edad;
    private ArrayList<Matricula> matriculas;

    /**
     *
     * @param nombre Nombre del alumno
     * @param edad Edad del alumno
     */
    public Alumno(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.matriculas = new ArrayList<>();

    }


    public Alumno() {

    }

    /**
     *
     * @param m Matricula que se añade a la lista matriculas
     */
    public void matricular(Matricula m) {
        matriculas.add(m);
    }

    /**
     * Muestra los datos del alumno
     */
    public void mostrarDatos() {
        System.out.println("Alumno: " + nombre);

        for (Matricula m : matriculas) {
            System.out.println("Asignatura: " + m.getAsignatura().getNombre()+
                    " Profesor: " + m.getProfesor().getNombre() +
                    " Nota: " + m.getNota());
        }
    }

    /**
     * Calcula la media
     * @return Devuelve la nota media de los estudiantes
     *
     */
    public double calcularMedia() {
        double suma = 0;

        suma = SumaNotas(suma);

        if (matriculas.size() == 0) return 0;

        return suma / matriculas.size();
    }

    /**
     *
     * @param suma Suma total de las notas
     * @return Devuelve el total de la suma de todas las notas
     */
    private double SumaNotas(double suma) {
        for (Matricula m : matriculas) {
            suma += m.getNota();
        }
        return suma;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public ArrayList<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setMatriculas(ArrayList<Matricula> matriculas) {
        this.matriculas = matriculas;
    }
}
