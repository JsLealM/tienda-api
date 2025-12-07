package com.basedatos2.tienda.service;

import com.basedatos2.tienda.dto.carrito.DatosItemCarrito;
import com.basedatos2.tienda.model.Carrito;
import com.basedatos2.tienda.model.ItemCarrito;
import com.basedatos2.tienda.model.libro.Libro;
import com.basedatos2.tienda.model.usuario.Usuario;
import com.basedatos2.tienda.repository.CarritoRepository;
import com.basedatos2.tienda.repository.LibroRepository;
import com.basedatos2.tienda.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarritoService {
    private final CarritoRepository carritoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LibroRepository libroRepository;


    public Carrito crearCarrito (String usuarioID){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(usuarioID);
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        Carrito carrito = new Carrito(usuarioID);
        carritoRepository.save(carrito);
        return carrito;
    }

    public Carrito obtenerCarritoPorUsuarioID(String usuarioID){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(usuarioID);
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        Optional<Carrito> carritoOptional = carritoRepository.findByUsuarioID(usuarioOptional.get().getId());
        if (carritoOptional.isEmpty()){
            throw new RuntimeException("Carrito no encontrado");
        }
        return carritoOptional.get();
    }

    public Carrito agregarItemCarrito(DatosItemCarrito datosItemCarrito){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(datosItemCarrito.usuarioID());
        Optional<Libro> libroOptional = libroRepository.findById(datosItemCarrito.libroID());
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Este usuario no existe");
        }
        if (libroOptional.isEmpty() || !libroOptional.get().getEstado()){
            throw new RuntimeException("Este libro no existe");
        }
        Usuario usuario = usuarioOptional.get();
        Libro libro = libroOptional.get();
        if (!libro.getEstado()){
            throw new RuntimeException("Este libro no esta disponible");
        }
        Optional<Carrito> carritoOptional = carritoRepository.findByUsuarioID(usuario.getId());
        if (carritoOptional.isEmpty()) {
            Carrito carrito = crearCarrito(usuario.getId());
            if (libro.getStock() < datosItemCarrito.cantidad()){
                throw new RuntimeException("Stock insuficiente");
            }
            ItemCarrito itemCarrito = new ItemCarrito(libro.getId(), datosItemCarrito.cantidad(), libro.getPrecio());
            carrito.getItems().add(itemCarrito);
            carrito.setTotal(itemCarrito.getCantidad() * itemCarrito.getPrecioUnitario());
            carritoRepository.save(carrito);
            return carrito;
        }
        Carrito carrito = carritoOptional.get();
        Optional<ItemCarrito> itemCarritoOptional = carrito.getItems()
                .stream().filter(itemCarrito -> itemCarrito.getLibroID().equals(libro.getId()))
                .findFirst();
        if (itemCarritoOptional.isEmpty()){
            if (libro.getStock() < datosItemCarrito.cantidad()){
                throw new RuntimeException("Stock insuficiente");
            }
            ItemCarrito itemCarrito = new ItemCarrito(libro.getId(), datosItemCarrito.cantidad(), libro.getPrecio());
            carrito.getItems().add(itemCarrito);
            carrito.setTotal(carrito.getTotal() + (datosItemCarrito.cantidad() * libro.getPrecio()));
            carritoRepository.save(carrito);
            return carrito;
        }
        ItemCarrito itemCarrito = itemCarritoOptional.get();
        if (libro.getStock() < (itemCarrito.getCantidad() + datosItemCarrito.cantidad())){
            throw new RuntimeException("Stock Insuficiente");
        }
        itemCarrito.setCantidad(itemCarrito.getCantidad() + datosItemCarrito.cantidad());
        carrito.setTotal(calcularTotalCarrito(carrito));
        carritoRepository.save(carrito);
        return carrito;
    }

    public Carrito actualizarCantidadItemCarrito (DatosItemCarrito datosItemCarrito){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(datosItemCarrito.usuarioID());
        Optional<Libro> libroOptional = libroRepository.findById(datosItemCarrito.libroID());
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        if (libroOptional.isEmpty()){
            throw new RuntimeException("Libro no encontrado");
        }
        Optional<Carrito> carritoOptional = carritoRepository.findByUsuarioID(usuarioOptional.get().getId());
        if (carritoOptional.isEmpty()){
            throw new RuntimeException("Carrito no encontrado.");
        }
        Carrito carrito = carritoOptional.get();
        Optional<ItemCarrito> itemCarritoOptional = carrito.getItems()
                .stream().filter(itemCarrito -> itemCarrito.getLibroID().equals(libroOptional.get().getId()))
                .findFirst();
        if (itemCarritoOptional.isEmpty()){
            throw new RuntimeException("Libro no encontrado en carrito");
        }
        if (libroOptional.get().getStock() < datosItemCarrito.cantidad()){
            throw new RuntimeException("Stock Insuficiente");
        }
        ItemCarrito itemCarrito = itemCarritoOptional.get();
        itemCarrito.setCantidad(datosItemCarrito.cantidad());
        carrito.setTotal(calcularTotalCarrito(carrito));
        carritoRepository.save(carrito);
        return carrito;
    }

    private Double calcularTotalCarrito (Carrito carrito){
        return carrito.getItems().stream().mapToDouble(item -> item.getCantidad() * item.getPrecioUnitario())
                .sum();
    }

    public void eliminarCarrito(String usuarioID){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(usuarioID);
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        Optional<Carrito> carritoOptional = carritoRepository.findByUsuarioID(usuarioOptional.get().getId());
        carritoOptional.ifPresent(carritoRepository::delete);
    }

    public Carrito eliminarItemCarrito(DatosItemCarrito itemCarrito){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(itemCarrito.usuarioID());
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        Optional<Carrito> carritoOptional = carritoRepository.findByUsuarioID(usuarioOptional.get().getId());
        if (carritoOptional.isEmpty()){
            throw new RuntimeException("Carrito no encontrado");
        }
        Carrito carrito = carritoOptional.get();
        Optional<ItemCarrito> itemCarritoOptional = carrito.getItems()
                .stream().filter(itemCarrito1 -> itemCarrito1.getLibroID().equals(itemCarrito.libroID()))
                .findFirst();
        if (itemCarritoOptional.isEmpty()){
            throw new RuntimeException("Libro no encontrado en carrito");
        }
        carrito.getItems().remove(itemCarritoOptional.get());
        carrito.setTotal(calcularTotalCarrito(carrito));
        carritoRepository.save(carrito);
        return carrito;
    }

    public Carrito limpiarCarrito(String usuarioID){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(usuarioID);
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }else {
            Optional<Carrito> carritoOptional = carritoRepository.findByUsuarioID(usuarioOptional.get().getId());
            if (carritoOptional.isEmpty()){
                throw new RuntimeException("Carrito no encontrado");
            }else {
                Carrito carrito = carritoOptional.get();
                carrito.getItems().clear();
                carrito.setTotal(0.0);
                carritoRepository.save(carrito);
                return carrito;
            }
        }
    }
}
