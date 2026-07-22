package duoc.tareas.oc_mascotas.model;

public class ItemOrden {

    private Long productoId;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal;

    public ItemOrden(){

    }

    public ItemOrden(Long productoId, Integer cantidad, Double precioUnitario, Double subtotal){
        this.productoId=productoId;
        this.cantidad=cantidad;
        this.precioUnitario=precioUnitario;
        if (cantidad != null && precioUnitario != null) {
            this.subtotal = cantidad * precioUnitario;
        } else {
            this.subtotal = 0.0;
        }
    }

    //Getters y Setters

    public Long getProductoId () {return productoId;}
    public void setProductoId (Long productoId) {this.productoId=productoId;}

    public Integer getCantidad () {return cantidad;}
    public void setCantidad (Integer cantidad) {this.cantidad=cantidad;}

    public Double getPrecioUnitario () {return precioUnitario;}
    public void setPrecioUnitario (Double precioUnitario) {this.precioUnitario=precioUnitario;}

    public Double getSubTotal () {return subtotal;}
    public void setSubTotal (Double subtotal) {this.subtotal=subtotal;}
    
}