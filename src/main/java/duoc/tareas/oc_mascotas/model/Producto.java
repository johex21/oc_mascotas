package duoc.tareas.oc_mascotas.model;

public class Producto {

    private Long id;
    private String nombre;
    private String categoria;
    private Double precio;

    //Constructor vacio obligatorio para Jackson
    public Producto(){

    }

    public Producto(Long id, String nombre, String categoria, Double precio){
        this.id=id;
        this.nombre=nombre;
        this.categoria=categoria;
        this.precio=precio;
    }

    // Getters y Setters
    public Long getId() {return id;}
    public void setId(Long id) {this.id=id;}

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre=nombre;}

    public String getCategoria() {return categoria;}
    public void setCategoria (String categoria) {this.categoria=categoria;}

    public Double getPrecio() {return precio;}
    public void setPrecio(Double precio) {this.precio=precio;}
    
}