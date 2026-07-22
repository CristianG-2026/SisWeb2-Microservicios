package com.idat.apiventas.service.impl;

import com.idat.apiventas.model.dto.VentaRequest;
import com.idat.apiventas.model.dto.VentaResponse;
import com.idat.apiventas.model.entity.Venta;
import com.idat.apiventas.model.mapper.VentaMapper;
import com.idat.apiventas.repository.VentaRepository;
import com.idat.apiventas.service.VentaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;

    public VentaServiceImpl(VentaRepository ventaRepository, VentaMapper ventaMapper) {
        this.ventaRepository = ventaRepository;
        this.ventaMapper = ventaMapper;
    }

    @Override
    public VentaResponse guardar(VentaRequest request) {
        Venta venta = ventaMapper.toEntity(request);
        Venta ventaGuardada = ventaRepository.save(venta);
        return ventaMapper.toResponse(ventaGuardada);
    }

    @Override
    public List<VentaResponse> listar() {
        return ventaRepository.findAll()
                .stream()
                .map(ventaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VentaResponse buscarPorId(Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        return ventaMapper.toResponse(venta);
    }

    @Override
    public VentaResponse actualizar(Long id, VentaRequest request) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        venta.setCliente(request.getCliente());
        venta.setTotal(request.getTotal());

        Venta ventaActualizada = ventaRepository.save(venta);

        return ventaMapper.toResponse(ventaActualizada);
    }

    @Override
    public void eliminar(Long id) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        ventaRepository.delete(venta);
    }
}