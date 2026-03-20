import java.util.ArrayList;

public class Curso {

    private String nombre;
    private ArrayList<Alumno> alumnos;
    private ArrayList<Asignatura> asignaturas;
    private ArrayList<Profesor> profesores;

    public Curso(String nombre) {
        this.nombre = nombre;
        alumnos = new ArrayList<>();
        asignaturas = new ArrayList<>();
        profesores = new ArrayList<>();
    }

    public void agregarAlumno(Alumno a) {
        alumnos.add(a);
    }

    public void agregarAsignatura(Asignatura a) {
        asignaturas.add(a);
    }

    public void agregarProfesor(Profesor p) {
        profesores.add(p);
    }

    public void mostrarTodo() {
        System.out.println("CURSO: " + nombre);

        mostrarAlumnos();

        mostrarAsignatura();

        mostrarProfesor();
    }

    private void mostrarProfesor() {
        for (Profesor p : profesores) {
            System.out.println("Profesor: " + p.getNombre());
        }
    }

    private void mostrarAsignatura() {
        for (Asignatura as : asignaturas) {
            System.out.println("Asignatura: " + as.getNombre());
        }
    }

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
