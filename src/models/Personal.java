package models;

public class Personal extends Persona {
    private String area;


    public Personal() {}
    public Personal(String codigo, String nombres, String apellidos, String area) {
        super(codigo, nombres, apellidos);
        this.area = area;
    }


    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }


    @Override
    public String toString() {
        return "["+getId()+"] "+getCodigo()+" - "+nombreCompleto()+" ("+area+")";
    }
}