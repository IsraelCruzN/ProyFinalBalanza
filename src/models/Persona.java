package models;

public abstract class Persona extends BaseEntity {
    private String codigo; // p.ej. DNI o código interno
    private String nombres;
    private String apellidos;


    public Persona() {}
    public Persona(String codigo, String nombres, String apellidos) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }


    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }


    public String nombreCompleto() { return nombres + " " + apellidos; }
}
