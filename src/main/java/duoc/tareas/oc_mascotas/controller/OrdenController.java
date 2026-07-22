package duoc.tareas.oc_mascotas.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import duoc.tareas.oc_mascotas.model.OrdenCompra;
import duoc.tareas.oc_mascotas.service.OrdenSevice;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    private final OrdenSevice ordenService;

    public OrdenController(OrdenSevice ordenService) {
        this.ordenService = ordenService;
    }

    
// 1. Crear una nueva orden
    @PostMapping
    public ResponseEntity<?> crearOrden(@RequestBody OrdenCompra orden) {
        try {
            OrdenCompra nuevaOrden = ordenService.crearOrden(orden);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaOrden);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // 2. Obtener todas las órdenes (con filtro opcional por estado: ?estado=PENDIENTE)
    @GetMapping
    public ResponseEntity<List<OrdenCompra>> obtenerTodas(@RequestParam(required = false) String estado) {
        return ResponseEntity.ok(ordenService.obtenerTodas(estado));
    }

    // 3. Buscar una orden por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Optional<OrdenCompra> ordenOpt = ordenService.buscarPorId(id);
        if (ordenOpt.isPresent()) {
            return ResponseEntity.ok(ordenOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "La orden con ID " + id + " no fue encontrada."));
        }
    }

    // 4. Cambiar estado de una orden (PENDIENTE, PAGADA, ENVIADA, CANCELADA)
    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> request) {
        String nuevoEstado = request.get("estado");

        if (nuevoEstado == null || nuevoEstado.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "El campo 'estado' es obligatorio en el body JSON."));
        }

        try {
            boolean actualizado = ordenService.actualizarEstado(id, nuevoEstado);
            if (actualizado) {
                return ResponseEntity.ok(Map.of(
                        "mensaje", "Estado de la orden " + id + " actualizado con éxito.",
                        "nuevoEstado", nuevoEstado.toUpperCase().trim()
                ));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "No se encontró la orden con ID " + id));
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
