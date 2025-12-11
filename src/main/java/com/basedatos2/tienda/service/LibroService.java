package com.basedatos2.tienda.service;


import com.basedatos2.tienda.dto.libro.*;
import com.basedatos2.tienda.model.libro.Autor;
import com.basedatos2.tienda.model.libro.Categoria;
import com.basedatos2.tienda.model.libro.Libro;
import com.basedatos2.tienda.repository.AutorRepository;
import com.basedatos2.tienda.repository.CategoriaRepository;
import com.basedatos2.tienda.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Value("${gutendex.base-url}")
    private String urlApi;
    @Autowired
    private LibroRepository libroRepository;
    @Autowired
    private AutorService autorService;
    @Autowired
    private CategoriaService categoriaService;
    @Autowired
    private AutorRepository autorRepository;
    @Autowired
    private CategoriaRepository categoriaRepository;

    //Traer Datos API
    public DatosApiLibro consultarLibroApiID(Long id){
        RestTemplate restTemplate = new RestTemplate();
        String url = urlApi + "/{id}";
        return restTemplate.getForObject(url, DatosApiLibro.class,id);
    }

    //Buscar Libro Por Titulo en Api. ADMIN
    public DatosRespuestaApi consultarLibroApiTitulo(String titulo){
        RestTemplate restTemplate = new RestTemplate();
        String url = urlApi + "?search=" + titulo.trim().toLowerCase();
        return restTemplate.getForObject(url, DatosRespuestaApi.class);
    }
    //Buscar Libro Por Idioma en Api. ADMIN
    public DatosRespuestaApi consultarLibroApiIdioma(String idioma){
        RestTemplate restTemplate = new RestTemplate();
        String url = urlApi + "?languages=" + idioma.toLowerCase().trim();
        return restTemplate.getForObject(url, DatosRespuestaApi.class);
    }

    //Clientes vean Libros(Base Datos)
    public DatosDetallesLibro obtenerLibroPorID(Long id){
        return libroRepository.findById(id)
                .map(DatosDetallesLibro::new)
                .orElseThrow(() -> new RuntimeException("Libro No Encontrado"));
    }

    public Boolean libroDisponible(Long id){
        Optional<Libro> libroOptional = libroRepository.findById(id);
        if (libroOptional.isEmpty()){
            throw new RuntimeException("Libro no encontrado");
        }
        return libroOptional.get().getEstado();
    }

    //Obtiene todos los libros(ADMIN)
    public Page<DatosDetallesLibro> obtenerTodosLibros(Pageable pageable){
        return libroRepository.findAll(pageable)
                .map(DatosDetallesLibro::new);
    }

    //Libros ya actualizados por el ADMIN. Ven Clientes
    public List<DatosDetallesLibro> listarLibrosDisponibles(){
        return libroRepository.findAll().stream()
                .filter(libro -> Boolean.TRUE.equals(libro.getEstado()))
                .filter(libro -> libro.getStock() != null && libro.getPrecio() != null)
                .filter(libro -> libro.getPrecio() > 0)
                .map(DatosDetallesLibro::new).toList();
    }

    //Guardar Libros Base de Datos. ADMIN
    public DatosDetallesLibro guardarActualizarLibroStock (Long id, DatosExtraLibro datos){
        DatosApiLibro apiLibro = consultarLibroApiID(id);
        if (apiLibro == null) {
            throw new RuntimeException("Libro no Encontrado");
        }
        Optional<Libro> libroOptional = libroRepository.findById(id);
        List<Autor> autores = autorService.procesarAutores(apiLibro.autores());
        List<Categoria> categorias = categoriaService.procesarCategorias(apiLibro.getCategorias());
        if (libroOptional.isPresent()){
            Libro libro = libroOptional.get();
            libro.actualizarInformacion(apiLibro, autores, categorias, datos);
            libroRepository.save(libro);
            return new DatosDetallesLibro(libro);
        }
        Libro libro = new Libro(apiLibro,autores, categorias, datos);
        libroRepository.save(libro);
        return new DatosDetallesLibro(libro);
    }

    //Reducir Stock. Al hacer una compra
    public void reducirStock(Libro libro, int cantidad){
        libro.setStock(libro.getStock()-cantidad);
        libroRepository.save(libro);
    }

    //Incrementar Stock. EMPLEADO
    public void incrementarStock(Libro libro, int cantidad){
        libro.setStock(libro.getStock()+cantidad);
        libroRepository.save(libro);
    }

    //Buscar Libros Por Autor.
    public List<DatosDetallesLibro> buscarPorAutor (String autorID){
        Optional<Autor> autorOptional = autorRepository.findById(autorID);
        if (autorOptional.isEmpty()){
            throw new RuntimeException("Este Autor no existe");
        }
        return libroRepository.findByAutoresContaining(autorOptional.get()).stream()
                .filter(libro -> Boolean.TRUE.equals(libro.getEstado()))
                .filter(libro -> libro.getPrecio() > 0)
                .map(DatosDetallesLibro::new).toList();
    }

    //Buscar Libro Por Categoria
    public List<DatosDetallesLibro> buscarPorCategoria (String categoriaID){
        Optional<Categoria> categoriaOptional = categoriaRepository.findById(categoriaID);
        if (categoriaOptional.isEmpty()){
            throw new RuntimeException("Esta Categoria no existe");
        }
        return libroRepository.findByCategoriasContaining(categoriaOptional.get()).stream()
                .filter(libro -> Boolean.TRUE.equals(libro.getEstado()))
                .filter(libro -> libro.getPrecio() > 0)
                .map(DatosDetallesLibro::new).toList();
    }

    //Buscar Libro Por Titulo
    public List<DatosDetallesLibro> buscarPorTitulo (String nombre){
        return libroRepository.findByTituloContainingIgnoreCase(nombre).stream()
                .filter(libro -> Boolean.TRUE.equals(libro.getEstado()))
                .filter(libro -> libro.getPrecio() > 0)
                .map(DatosDetallesLibro::new).toList();
    }

    //Desactivar Libro. ADMIN
    public void desactivarlibro(Long libroID){
        Optional<Libro> libroOptional  = libroRepository.findById(libroID);
        if (libroOptional.isEmpty()){
            throw new RuntimeException("Libro no encontrado");
        }else {
            Libro libro = libroOptional.get();
            libro.setEstado(false);
            libroRepository.save(libro);
        }

    }

    //Desactivar Libro. ADMIN
    public void activarlibro(Long libroID){
        Optional<Libro> libroOptional  = libroRepository.findById(libroID);
        if (libroOptional.isEmpty()){
            throw new RuntimeException("Libro no encontrado");
        }else {
            Libro libro = libroOptional.get();
            libro.setEstado(true);
            libroRepository.save(libro);
        }
    }

    //Actualizar Precio Stock. ADMIN
    public DatosDetallesLibro actualizarLibroPrecioStock (Long id, DatosExtraLibro datos){
        Optional<Libro> libroOptional = libroRepository.findById(id);
        if (libroOptional.isEmpty()){
            throw new RuntimeException("Libro no Encontrado");
        }
        Libro libro = libroOptional.get();
        if (datos.stock() != null){
            libro.setStock(datos.stock());
        }
        if (datos.precio() != null){
            libro.setPrecio(datos.precio());
        }
        libroRepository.save(libro);
        return new DatosDetallesLibro(libro);
    }

    //Libros Desactivados. ADMIN
    public Page<DatosDetallesLibro> listarLibrosDesactivados(Pageable pageable){
        return libroRepository.findByEstadoFalse(pageable)
                .map(DatosDetallesLibro::new);
    }

    //Libros Activados. ADMIN
    public Page<DatosDetallesLibro> listarLibrosActivados(Pageable pageable){
        return libroRepository.findByEstadoTrue(pageable)
                .map(DatosDetallesLibro::new);
    }
}
