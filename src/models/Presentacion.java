package models;

public class Presentacion extends CatalogItem {
    private int especieId; // relación
    public Presentacion() {}
    public Presentacion(String codigo, String nombre, int especieId) {
        super(codigo, nombre);
        this.especieId = especieId;
    }
    public int getEspecieId() { return especieId; }
    public void setEspecieId(int especieId) { this.especieId = especieId; }
}
