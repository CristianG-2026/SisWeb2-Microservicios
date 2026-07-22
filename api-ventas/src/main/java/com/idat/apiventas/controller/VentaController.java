package com.idat.apiventas.controller;

import com.idat.apiventas.model.dto.VentaRequest;
import com.idat.apiventas.model.dto.VentaResponse;
import com.idat.apiventas.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VentaResponse guardar(@Valid @RequestBody VentaRequest request) {
        return ventaService.guardar(request);
    }

    @GetMapping
    public List<VentaResponse> listar() {
        return ventaService.listar();
    }

    @GetMapping("/{id}")
    public VentaResponse buscarPorId(@PathVariable Long id) {
        return ventaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public VentaResponse actualizar(@PathVariable Long id,
                                    @Valid @RequestBody VentaRequest request) {
        return ventaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        ventaService.eliminar(id);
    }
}