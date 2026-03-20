import java.util.ArrayList;

/**
 * Clase Curso
 *
 */
public class Curso {


    private String nombre;
    private ArrayList<Alumno> alumnos;
    private ArrayList<Asignatura> asignaturas;
    private ArrayList<Profesor> profesores;

    /**
     *
     * @param nombre nombre del curso
     */
    public Curso(String nombre) {
        this.nombre = nombre;
        alumnos = new ArrayList<>();
        asignaturas = new ArrayList<>();
        profesores = new ArrayList<>();
    }

    /**
     *
     * @param a Alumno que sera añadido a la lista alumnos
     */

    public void agregarAlumno(Alumno a) {
        alumnos.add(a);
    }

    /**
     *
     * @param asignatura Asignatura añadida a la lista asignaturas
     */

    public void agregarAsignatura(Asignatura asignatura) {
        asignaturas.add(asignatura);
    }

    /**
     *
     * @param profesor Profesor añadido a la lista refactorizacion
     */

    public void agregarProfesor(Profesor profesor) {
        profesores.add(profesor);
    }

    /**
     * Metodo para mostrar los alumnos, asignatura y el profesor
     */

    public void mostrarTodo() {
        System.out.println("CURSO: " + nombre);

        mostrarAlumnos();

        mostrarAsignatura();

        mostrarProfesor();
    }

    /**
     * muestra el profesor
     */

    private void mostrarProfesor() {
        for (Profesor p : profesores) {
            System.out.println("Profesor: " + p.getNombre());
        }
    }

    /**
     * muestra la asignatura
     */

    private void mostrarAsignatura() {
        for (Asignatura as : asignaturas) {
            System.out.println("Asignatura: " + as.getNombre());
        }
    }

    /**
     * muestra los alumnos
     */

    private void mostrarAlumnos() {
        for (Alumno a : alumnos) {
            System.out.println("Alumno: " + a.getNombre());
        }
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public ArrayList<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    public ArrayList<Profesor> getProfesores() {
        return profesores;
    }
}
