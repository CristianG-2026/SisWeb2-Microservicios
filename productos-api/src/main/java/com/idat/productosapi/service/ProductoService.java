package com.idat.productosapi.service;

import com.idat.productosapi.model.dto.ProductoRespuestaDTO;
import com.idat.productosapi.model.entity.Producto;

import java.util.List;

public interface ProductoService {

    List<Producto> listarProductos();

    Producto guardarProducto(Producto producto);

    Producto obtenerProductoPorId(Long id);

    Producto eliminarProducto(Long id);

    Producto actualizarProducto(Long id, Producto producto);

    ProductoRespuestaDTO obtenerProductoConCategoria(Long id);
}