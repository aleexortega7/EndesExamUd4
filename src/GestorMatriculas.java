import java.util.ArrayList;

public class GestorMatriculas extends Matricula {

    private ArrayList<Matricula> matriculas;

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

    public void crearMatricula(Alumno a, Asignatura as, Profesor p, double nota) {

        nota = getNota(nota);

        Matricula m = new Matricula(a, as, p, nota);

        matriculas.add(m);

        a.matricular(m);
    }

    private static double getNota(double nota) {
        if (nota < 0) {
            nota = 0;
        }
        return nota;
    }

    public void mostrarTodas() {
        Mostrar();
    }

    private void Mostrar() {
        for (Matricula m : matriculas) {
            System.out.println(
                m.getAlumno().getNombre() + " - " +
                m.getAsignatura().getNombre() + " - " +
                m.getProfesor().getNombre() + " - " +
                m.getNota()
            );
        }
    }

    public void mostrarAprobados() {
        for (Matricula m : matriculas) {
            if (m.getNota() >= 5) {
                System.out.println("APROBADO: " + m.getAlumno().getNombre());
            }
        }
    }

    public void subirNotaTodos(double puntos) {
        subir(puntos);
    }

    private void subir(double puntos) {
        for (Matricula m : matriculas) {
            m.setNota(m.getNota() + puntos);

            if (m.getNota() > 10) {
                m.setNota(10);
            }
        }
    }

    public double mediaGlobal() {
        double suma = 0;

        suma = SumaNotas(suma);

        if (ComprobadorTamaño()) return 0;

        return suma / matriculas.size();
    }

    private boolean ComprobadorTamaño() {
        return matriculas.size() == 0;
    }

    private double SumaNotas(double suma) {
        for (Matricula m : matriculas) {
            suma += m.getNota();
        }
        return suma;
    }
}
