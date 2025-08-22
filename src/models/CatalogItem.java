package models;

public abstract class CatalogItem extends BaseEntity {
    private String codigo; // único dentro del catálogo
    private String nombre;
    private boolean activo = true;


    public CatalogItem() {}
    public CatalogItem(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }


    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }


    @Override
    public String toString() {
        return "[" + getId() + "] " + codigo + " - " + nombre + (activo?"":" (inactivo)");
    }
}
