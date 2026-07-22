package duoc.tareas.oc_mascotas.model;

import java.time.LocalDateTime;
import java.util.List;

public class OrdenCompra {

    private Long id;
    private String clienteRut;
    private String clienteNombre;
    private LocalDateTime fechaCreacion;
    private String estado;
    private Double total;
    private List<ItemOrden> items;

    public OrdenCompra(){

    }

    public OrdenCompra(Long id, String clienteRut, String clienteNombre, LocalDateTime fechaCreacion, String estado, Double total, List<ItemOrden>items){
        this.id=id;
        this.clienteRut=clienteRut;
        this.clienteNombre=clienteNombre;
        this.fechaCreacion=fechaCreacion;
        this.estado=estado;
        this.total=total;
        this.items=items;
    }

    //Getters y Setters

    public Long getId () {return id;}
    public void setId (Long id) {this.id=id;}

    public String getClienteRut (){return clienteRut;}
    public void setClienteRut (String clienteRut) {this.clienteRut=clienteRut;}

    public String getClienteNombre () {return clienteNombre=clienteNombre;}
    public void setClienetNombre (String clienteNombre) {this.clienteNombre=clienteNombre;}

    public LocalDateTime getFechaCreacion () {return fechaCreacion;}
    public void setFechaCreacion (LocalDateTime fechaCreacion) {this.fechaCreacion=fechaCreacion;}

    public String getEstado () {return estado;}
    public void setEstado (String estado) {this.estado=estado;}

    public Double getTotal () {return total;}
    public void setTotal (Double total) {this.total=total;}

    public List<ItemOrden> getItems () {return items;}
    public void setItems (List<ItemOrden> items) {this.items=items;}
    
}