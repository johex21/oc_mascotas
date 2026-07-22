package duoc.tareas.oc_mascotas.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import duoc.tareas.oc_mascotas.model.ItemOrden;
import duoc.tareas.oc_mascotas.model.OrdenCompra;
import duoc.tareas.oc_mascotas.model.Producto;

@Service
public class OrdenSevice {

    private final List<Producto> catalogoProductos = new ArrayList<>();
    private final List<OrdenCompra> listaOrdenes = new ArrayList<>();
    private final AtomicLong contadorIdOrden = new AtomicLong(1);

    public OrdenSevice() {
        // Inicializar el catálogo de productos con algunos productos de ejemplo
        catalogoProductos.add(new Producto(1L, "Alimento Perro Adulto 15Kg","Alimentos",45990.0));
        catalogoProductos.add(new Producto(2L, "Alimento Gato Adulto 10Kg","Alimentos",39990.0));
        catalogoProductos.add(new Producto(3L, "Juguete Pelota para Perro","Juguetes",7990.0));
        catalogoProductos.add(new Producto(4L, "Cama para Gato","Accesorios",29990.0));
        catalogoProductos.add(new Producto(5L, "Correa para Perro","Accesorios",15990.0));
        catalogoProductos.add(new Producto(6L, "Rascador para Gato","Accesorios",24990.0));
        catalogoProductos.add(new Producto(7L, "Alimento Perro Cachorro 5Kg","Alimentos",25990.0));
        catalogoProductos.add(new Producto(8L, "Alimento Gato Cachorro 5Kg","Alimentos",22990.0));
    
    }

  // 1. Obtener el catálogo completo de productos
    public List<Producto> obtenerProductos() {
        return catalogoProductos;
    }

    // 2. Buscar producto por ID para obtener su precio real
    public Optional<Producto> buscarProductoPorId(Long id) {
        return catalogoProductos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // 3. Crear y validar una nueva orden de compra
    public synchronized OrdenCompra crearOrden(OrdenCompra nuevaOrden) {
        // Validaciones básicas de la orden
        if (nuevaOrden.getClienteRut() == null || nuevaOrden.getClienteRut().trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del cliente es obligatorio.");
        }

        if (nuevaOrden.getItems() == null || nuevaOrden.getItems().isEmpty()) {
            throw new IllegalArgumentException("La orden debe contener al menos un producto.");
        }

        double totalCalculado = 0.0;

        // Validar y calcular cada ítem de la orden
        for (ItemOrden item : nuevaOrden.getItems()) {
            if (item.getCantidad() == null || item.getCantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad de cada producto debe ser mayor a cero.");
            }

            // Verificar si el producto existe en el catálogo
            Optional<Producto> prodOpt = buscarProductoPorId(item.getProductoId());
            if (prodOpt.isEmpty()) {
                throw new IllegalArgumentException("El producto con ID " + item.getProductoId() + " no existe en el catálogo.");
            }

            Producto productoReal = prodOpt.get();

            // Seteamos el precio unitario oficial del sistema y calculamos el subtotal
            item.setPrecioUnitario(productoReal.getPrecio());
            double subtotal = productoReal.getPrecio() * item.getCantidad();
            item.setSubTotal(subtotal);

            totalCalculado += subtotal;
        }

        // Asignamos metadatos a la orden en el servidor

        nuevaOrden.setId(contadorIdOrden.getAndIncrement());
        nuevaOrden.setFechaCreacion(LocalDateTime.now());
        nuevaOrden.setEstado("PENDIENTE");
        nuevaOrden.setTotal(totalCalculado);

        listaOrdenes.add(nuevaOrden);
        return nuevaOrden;
    }

    // 4. Buscar una orden por su ID
    public Optional<OrdenCompra> buscarPorId(Long id) {
        return listaOrdenes.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst();
    }

    // 5. Listar todas las órdenes de compra (opcionalmente se puede filtrar por estado)
    public List<OrdenCompra> obtenerTodas(String estado) {
        if (estado != null && !estado.trim().isEmpty()) {
            List<OrdenCompra> filtradas = new ArrayList<>();
            for (OrdenCompra o : listaOrdenes) {
                if (estado.equalsIgnoreCase(o.getEstado())) {
                    filtradas.add(o);
                }
            }
            return filtradas;
        }
        return listaOrdenes;
    }

    // 6. Cambiar el estado de una orden (PENDIENTE, PAGADA, ENVIADA, CANCELADA)
    public synchronized boolean actualizarEstado(Long id, String nuevoEstado) {
        Optional<OrdenCompra> ordenOpt = buscarPorId(id);

        if (ordenOpt.isPresent()) {
            OrdenCompra orden = ordenOpt.get();
            String estadoFormateado = nuevoEstado.toUpperCase().trim();

            // Validar que sea un estado permitido en nuestro ciclo de vida
            if (estadoFormateado.equals("PENDIENTE") || 
                estadoFormateado.equals("PAGADA") || 
                estadoFormateado.equals("ENVIADA") || 
                estadoFormateado.equals("CANCELADA")) {
                
                orden.setEstado(estadoFormateado);
                return true;
            } else {
                throw new IllegalArgumentException("El estado '" + nuevoEstado + "' no es válido. Los estados permitidos son: PENDIENTE, PAGADA, ENVIADA, CANCELADA.");
            }
        }

        return false; // La orden no fue encontrada
    }


    }