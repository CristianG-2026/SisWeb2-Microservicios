package com.idat.apiventas.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class VentaRequest {

    @NotBlank(message = "El cliente es obligatorio")
    private String cliente;

    @NotNull(message = "El total es obligatorio")
    @Positive(message = "El total debe ser mayor que cero")
    private Double total;

    public VentaRequest() {
    }

    public VentaRequest(String cliente, Double total) {
        this.cliente = cliente;
        this.total = total;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
}