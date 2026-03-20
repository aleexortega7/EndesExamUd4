import java.util.ArrayList;

/**
 * Clase GestorMatriculas
 * @see Matricula
 */
public class GestorMatriculas extends Matricula {

    private ArrayList<Matricula> matriculas;

    /**
     *
     * @param nombre Nombre del alumno
     * @param edad Edad del alumno
     * @param alumno Alumno
     * @param asignatura Asignatura
     * @param profesor Profesor
     * @param nota Nota del alumno
     * @param matriculas Matriculas del alumno
     */
    public GestorMatriculas(String nombre, int edad, Alumno alumno, Asignatura asignatura, Profesor profesor, double nota, ArrayList<Matricula> matriculas) {
        super(nombre, edad, alumno, asignatura, profesor, nota);
        this.matriculas = matriculas;
    }

    public GestorMatriculas(Alumno a, Asignatura as, Profesor p, double nota, ArrayList<Matricula> matriculas) {
        super(a, as, p, nota);
        this.matriculas = matriculas;
    }

    public GestorMatriculas() {
        super();
    }

    /**
     *
     * @param alumno Alumno para crear la matricula
     * @param asignatura Asignatura en la que matricularse
     * @param profesor profesor que dara esa asignatura
     * @param nota nota del alumno
     */
    public void crearMatricula(Alumno alumno, Asignatura asignatura, Profesor profesor, double nota) {

        nota = getNota(nota);

        Matricula m = new Matricula(alumno, asignatura, profesor, nota);

        matriculas.add(m);

        alumno.matricular(m);
    }


    private static double getNota(double nota) {
        if (nota < 0) {
            nota = 0;
        }
        return nota;
    }

    /**
     * Muestra alumno, asignatura, profesor y notas
     */

    public void mostrarTodas() {
        Mostrar();
    }

    private void Mostrar() {
        for (Matricula matricula : matriculas) {
            System.out.println(
                matricula.getAlumno().getNombre() + " - " +
                matricula.getAsignatura().getNombre() + " - " +
                matricula.getProfesor().getNombre() + " - " +
                matricula.getNota()
            );
        }
    }

    /**
     * Muestra los aprobados
     */
    public void mostrarAprobados() {
        for (Matricula m : matriculas) {
            if (m.getNota() >= 5) {
                System.out.println("APROBADO: " + m.getAlumno().getNombre());
            }
        }
    }

    /**
     * Sube la nota a los alumnos
     * @param puntos cantidad de nota que se sube
     */
    public void subirNotaTodos(double puntos) {
        subir(puntos);
    }

    /**
     * Sube las notas
     * @param puntos cantidad de subida
     */
    private void subir(double puntos) {
        for (Matricula m : matriculas) {
            m.setNota(m.getNota() + puntos);

            MaximaNota(m);
        }
    }

    /**
     * Maxima nota que puedes sacar es 10, si es superior se queda aen 10
     * @param matricula
     */
    private static void MaximaNota(Matricula matricula) {
        if (matricula.getNota() > 10) {
            matricula.setNota(10);
        }
    }

    /**
     * calcula la media de todos los alumnos
     * @return devuelve la media
     */
    public double mediaGlobal() {
        double suma = 0;

        suma = SumaNotas(suma);

        if (ComprobadorTamaño()) return 0;

        return suma / matriculas.size();
    }

    /**
     * Comprueba cuantos estudiantes hay matriculados
     * @return devuelves el numero de estudiantes matriculados
     */

    private boolean ComprobadorTamaño() {
        return matriculas.size() == 0;
    }

    /**
     * Suma el total de la notas de todos los estudiantes
     * @param suma suma de todos las notas
     * @return devuelve la suma
     */
    private double SumaNotas(double suma) {
        for (Matricula m : matriculas) {
            suma += m.getNota();
        }
        return suma;
    }
}
