package com.idat.productosapi.service.impl;

import com.idat.productosapi.model.dto.CategoriaDTO;
import com.idat.productosapi.model.dto.ProductoRespuestaDTO;
import com.idat.productosapi.model.entity.Producto;
import com.idat.productosapi.repository.ProductoRepository;
import com.idat.productosapi.service.ProductoService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final RestTemplate restTemplate;

    @Value("${categoria.api.url}")
    private String categoriaApiUrl;

    public ProductoServiceImpl(ProductoRepository productoRepository,
                               RestTemplate restTemplate) {
        this.productoRepository = productoRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    @Override
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto obtenerProductoPorId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    @Override
    public Producto eliminarProducto(Long id) {

        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto != null) {
            productoRepository.deleteById(id);
        }

        return producto;
    }

    @Override
    public Producto actualizarProducto(Long id, Producto producto) {

        Producto productoExistente = productoRepository.findById(id).orElse(null);

        if (productoExistente != null) {

            productoExistente.setNombre(producto.getNombre());
            productoExistente.setPrecio(producto.getPrecio());
            productoExistente.setStock(producto.getStock());
            productoExistente.setCategoriaId(producto.getCategoriaId());

            return productoRepository.save(productoExistente);
        }

        return null;
    }

    @Override
    public ProductoRespuestaDTO obtenerProductoConCategoria(Long id) {

        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto == null) {
            return null;
        }

        CategoriaDTO categoria = restTemplate.getForObject(
                categoriaApiUrl + "/categorias/" + producto.getCategoriaId(),
                CategoriaDTO.class
        );

        ProductoRespuestaDTO respuesta = new ProductoRespuestaDTO();

        respuesta.setId(producto.getId());
        respuesta.setNombre(producto.getNombre());
        respuesta.setPrecio(producto.getPrecio());
        respuesta.setStock(producto.getStock());
        respuesta.setCategoria(categoria);

        return respuesta;
    }
}