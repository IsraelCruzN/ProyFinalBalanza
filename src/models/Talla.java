package models;

public class Talla extends CatalogItem {
    private int presentacionId; // relación
    public Talla() {}
    public Talla(String codigo, String nombre, int presentacionId) {
        super(codigo, nombre);
        this.presentacionId = presentacionId;
    }
    public int getPresentacionId() { return presentacionId; }
    public void setPresentacionId(int presentacionId) { this.presentacionId = presentacionId; }
}
