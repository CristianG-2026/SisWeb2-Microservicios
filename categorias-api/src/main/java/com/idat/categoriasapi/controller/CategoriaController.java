package com.idat.categoriasapi.controller;

import com.idat.categoriasapi.model.dto.CategoriaDTO;
import com.idat.categoriasapi.model.entity.Categoria;
import com.idat.categoriasapi.model.mapper.CategoriaMapper;
import com.idat.categoriasapi.service.CategoriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final CategoriaMapper categoriaMapper;

    public CategoriaController(CategoriaService categoriaService,
                               CategoriaMapper categoriaMapper) {
        this.categoriaService = categoriaService;
        this.categoriaMapper = categoriaMapper;
    }

    @GetMapping
    public List<CategoriaDTO> listar() {

        return categoriaService.listar()
                .stream()
                .map(categoriaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public CategoriaDTO guardar(@RequestBody CategoriaDTO categoriaDTO) {

        Categoria categoria = categoriaMapper.toEntity(categoriaDTO);

        Categoria guardada = categoriaService.guardar(categoria);

        return categoriaMapper.toDTO(guardada);
    }

    @GetMapping("/{id}")
    public CategoriaDTO buscarPorId(@PathVariable Long id) {

        Categoria categoria = categoriaService.buscarPorId(id);

        return categoriaMapper.toDTO(categoria);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
    }

    @PutMapping("/{id}")
    public CategoriaDTO actualizar(@PathVariable Long id,
                                   @RequestBody CategoriaDTO categoriaDTO) {

        Categoria categoria = categoriaMapper.toEntity(categoriaDTO);

        categoria.setId(id);

        Categoria actualizada = categoriaService.guardar(categoria);

        return categoriaMapper.toDTO(actualizada);
    }
}