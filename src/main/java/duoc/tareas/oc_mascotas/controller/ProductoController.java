package duoc.tareas.oc_mascotas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import duoc.tareas.oc_mascotas.model.Producto;
import duoc.tareas.oc_mascotas.service.OrdenSevice;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final OrdenSevice ordenSevice;

    public ProductoController(OrdenSevice ordenSevice) {
        this.ordenSevice = ordenSevice;
    }

    @GetMapping
    public List<Producto> obtenerCatalogo() {
        return ordenSevice.obtenerProductos();
    }
}