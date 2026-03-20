public class Matricula extends Alumno {
    /**
     * Clase Matricula
     * @see Alumno
     */
    private Alumno alumno;
    private Asignatura asignatura;
    private Profesor profesor;
    private double nota;

    public Matricula(String nombre, int edad, Alumno alumno, Asignatura asignatura, Profesor profesor, double nota) {
        super(nombre, edad);
        this.alumno = alumno;
        this.asignatura = asignatura;
        this.profesor = profesor;
        this.nota = nota;
    }

    public Matricula(Alumno a, Asignatura as, Profesor p, double nota) {
        super(a.getNombre(), a.getEdad());
    }

    public Matricula() {
        super();
    }

    /**
     * muestra los alumnos matriculados
     */
    public void mostrar() {
        System.out.println(alumno.getNombre() + " - " +
                asignatura.getNombre() + " - " +
                profesor.getNombre() + " - Nota: " + nota);
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public double getNota() {
        return nota;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public void setAsignatura(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }


}
