package com.basedatos2.tienda.service;

import com.basedatos2.tienda.model.*;
import com.basedatos2.tienda.model.libro.Libro;
import com.basedatos2.tienda.model.usuario.DatosRegistroDireccion;
import com.basedatos2.tienda.model.usuario.Usuario;
import com.basedatos2.tienda.repository.CarritoRepository;
import com.basedatos2.tienda.repository.LibroRepository;
import com.basedatos2.tienda.repository.OrdenRepository;
import com.basedatos2.tienda.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class OrdenService {
    private final UsuarioRepository usuarioRepository;
    private final CarritoRepository carritoRepository;
    private final LibroRepository libroRepository;
    private final OrdenRepository ordenRepository;
    private final CarritoService carritoService;
    private final LibroService libroService;

    public Orden crearOrdenDesdeCarrito(String usuarioID, DatosRegistroDireccion datos) {
        Usuario usuario = usuarioRepository.findById(usuarioID)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Carrito carrito = carritoRepository.findByUsuarioID(usuarioID)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado"));
        if (carrito.getItems().isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }
        for (ItemCarrito item : carrito.getItems()) {
            Libro libro = libroRepository.findById(item.getLibroID())
                    .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

            if (!libro.getEstado()) {
                throw new RuntimeException("Libro no disponible: " + libro.getTitulo());
            }

            if (libro.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente de: " + libro.getTitulo());
            }
        }
        for (ItemCarrito item : carrito.getItems()) {
            Libro libro = libroRepository.findById(item.getLibroID()).get();
            libro.setStock(libro.getStock() - item.getCantidad());
            libroRepository.save(libro);
        }
        List<ItemOrden> itemOrdenes = carrito.getItems().stream()
                .map(ItemOrden::new).toList();
        Orden orden = new Orden(usuarioID, itemOrdenes, carrito.getTotal(), EstadoOrden.PENDIENTE, LocalDateTime.now(), datos);
        ordenRepository.save(orden);
        carrito = carritoService.limpiarCarrito(carrito.getUsuarioID());
        carritoRepository.save(carrito);
        return orden;
    }

    public Orden confirmarPago(String ordenID, String usuarioID) {
        Orden orden = ordenRepository.findById(ordenID)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        if (!orden.getUsuarioID().equals(usuarioID)) {
            throw new RuntimeException("No tienes permiso para modificar esta orden");
        }
        orden.setEstado(EstadoOrden.PAGADO);
        return ordenRepository.save(orden);
    }

    public Orden cancelarOrden(String ordenID, String usuarioID) {
        Orden orden = ordenRepository.findById(ordenID)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        if (!orden.getUsuarioID().equals(usuarioID)) {
            throw new RuntimeException("No tienes permiso para modificar esta orden");
        }
        if (!orden.getEstado().equals(EstadoOrden.PENDIENTE)) {
            throw new RuntimeException("Solo se pueden cancelar órdenes pendientes");
        }
        for (ItemOrden item : orden.getItems()) {
            Libro libro = libroRepository.findById(item.getLibroID())
                    .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

            libro.setStock(libro.getStock() + item.getCantidad());
            if (!libro.getEstado() && libro.getStock() > 0) {
                libroService.activarlibro(libro.getId());
            }
            libroRepository.save(libro);
        }
        orden.setEstado(EstadoOrden.CANCELADO);
        return ordenRepository.save(orden);
    }

    public List<Orden> obtenerOrdenesDeUsuario(String usuarioID) {
        return ordenRepository.findByUsuarioID(usuarioID);
    }
}
