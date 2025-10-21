package com.tienda.dto;

import java.util.List;

public record CreatePedidoDto(List<ItemDto> items) {
    public static record ItemDto(Long productoId, Integer cantidad) {}
}
