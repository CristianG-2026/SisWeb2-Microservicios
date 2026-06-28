package com.idat.productosapi.controller;

import com.idat.productosapi.model.dto.ProductoDTO;
import com.idat.productosapi.model.dto.ProductoRespuestaDTO;
import com.idat.productosapi.model.entity.Producto;
import com.idat.productosapi.model.mapper.ProductoMapper;
import com.idat.productosapi.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductoController {

    private final ProductoService productoService;
    private final ProductoMapper productoMapper;

    public ProductoController(
            ProductoService productoService,
            ProductoMapper productoMapper) {

        this.productoService = productoService;
        this.productoMapper = productoMapper;
    }

    @GetMapping("/productos")
    public List<Producto> listarProductos() {
        return productoService.listarProductos();
    }

    @PostMapping("/productos")
    public ProductoDTO guardarProducto(@RequestBody ProductoDTO productoDTO) {

        Producto producto = productoMapper.toEntity(productoDTO);

        Producto guardado = productoService.guardarProducto(producto);

        return productoMapper.toDTO(guardado);
    }

    @GetMapping("/productos/{id}")
    public Producto obtenerProductoPorId(@PathVariable Long id) {
        return productoService.obtenerProductoPorId(id);
    }

    @GetMapping("/productos/{id}/categoria")
    public ProductoRespuestaDTO obtenerProductoConCategoria(@PathVariable Long id) {
        return productoService.obtenerProductoConCategoria(id);
    }

    @DeleteMapping("/productos/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
    }

    @PutMapping("/productos/{id}")
    public Producto actualizarProducto(
            @PathVariable Long id,
            @RequestBody Producto producto) {

        return productoService.actualizarProducto(id, producto);
    }
}