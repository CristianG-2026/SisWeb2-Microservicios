package com.idat.productosapi.repository;

import com.idat.productosapi.model.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository  extends JpaRepository <Producto, Long> {

}
