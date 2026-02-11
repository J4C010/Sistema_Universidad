package co.edu.uniquindio.repositorio.model;

public class Estudiante {
    private String nombreEstudiante;
    private String apellidoEstudiante;
    private String correoEstudiante;
    private String semestre;
    private int edadEstudiante;
    private String cedula;
    private double notaUno;
    private double notaDos;
    private double notaTres;
    private double notaCuatro;
    private double notaCinco;
    private Universidad ownedByUniversidad;



    public Estudiante (){

    }

    public Estudiante(String nombreEstudiante, String apellidoEstudiante, String correoEstudiante,String semestre, int edad, String cedula, double notaUno, double notaDos, double notaTres, double notaCuatro, double notaCinco) {
        this.nombreEstudiante = nombreEstudiante;
        this.apellidoEstudiante = apellidoEstudiante;
        this.correoEstudiante = correoEstudiante;
        this.semestre = semestre;
        this.edadEstudiante = edad;
        this.cedula = cedula;
        this.notaUno = notaUno;
        this.notaDos = notaDos;
        this.notaTres = notaTres;
        this.notaCuatro = notaCuatro;
        this.notaCinco = notaCinco;
    }

    public String getNombreEstudiante() {
        return this.nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante= nombreEstudiante;
    }
    public String getApellidoEstudiante() {
        return this.apellidoEstudiante;
    }
    public void setApellidoEstudiante(String apellidoEstudiante) {
        this.apellidoEstudiante= apellidoEstudiante;
    }

    public String getCorreoEstudiante() {
        return this.correoEstudiante;
    }

    public void setCorreoEstudiante(String correoEstudiante) {
        this.correoEstudiante = correoEstudiante;
    }

    public String getSemestre() {
        return this.semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public int getEdadEstudiante() {
        return this.edadEstudiante;
    }

    public void setEdadEstudiante(int edad) {
        this.edadEstudiante = edad;
    }

    public String getCedula() {
        return this.cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public double getNotaUno() {
        return this.notaUno;
    }

    public void setNotaUno(double notaUno) {
        this.notaUno = notaUno;
    }

    public double getNotaDos() {
        return this.notaDos;
    }

    public void setNotaDos(double notaDos) {
        this.notaDos = notaDos;
    }

    public double getNotaTres() {
        return this.notaTres;
    }

    public void setNotaTres(double notaTres) {
        this.notaTres = notaTres;
    }
    public double getNotaCuatro() {
        return this.notaCuatro;
    }
    public void setNotaCuatro(double notaCuatro) {
        this.notaCuatro = notaCuatro;
    }
    public double getNotaCinco() {
        return this.notaCinco;
    }
    public void setNotaCinco(double notaCinco) {
        this.notaCinco = notaCinco;
    }


    public Universidad getOwnedByUniversidad() {
        return ownedByUniversidad;
    }

    public void setOwnedByUniversidad(Universidad ownedByUniversidad) {
        this.ownedByUniversidad = ownedByUniversidad;

    }
