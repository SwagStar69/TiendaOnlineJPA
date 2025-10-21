package com.tienda.dto;

import java.math.BigDecimal;

public record CreateProductoDto(String nombre, BigDecimal precio, Integer stock) {}
