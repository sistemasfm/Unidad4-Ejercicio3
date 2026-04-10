package com.practico3.productos.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Service;

import com.practico3.productos.dto.ProductoRequestDTO;
import com.practico3.productos.dto.ProductoResponseDTO;
import com.practico3.productos.model.Producto;

@Service
public class ProductoService {

    private long idCounter = 0;
    private final List<Producto> productos = new CopyOnWriteArrayList<>();

    public ProductoResponseDTO crearProducto(ProductoRequestDTO requestDTO) {
        Producto producto = mapearAProducto(requestDTO);
        synchronized (this) {
            producto.setId(++idCounter);
        }
        producto.setFechaRegistro(LocalDateTime.now());
        productos.add(producto);
        return mapearAResponse(producto);
    }

    private Producto mapearAProducto(ProductoRequestDTO requestDTO) {
        Producto producto = new Producto();
        producto.setNombre(requestDTO.getNombre());
        producto.setDescripcion(requestDTO.getDescripcion());
        producto.setPrecio(requestDTO.getPrecio());
        producto.setStock(requestDTO.getStock());
        producto.setEmailProveedor(requestDTO.getEmailProveedor());
        producto.setFechaVencimiento(requestDTO.getFechaVencimiento());
        producto.setCodigoSKU(requestDTO.getCodigoSKU());
        return producto;
    }

    private ProductoResponseDTO mapearAResponse(Producto producto) {
        ProductoResponseDTO responseDTO = new ProductoResponseDTO();
        responseDTO.setId(producto.getId());
        responseDTO.setNombre(producto.getNombre());
        responseDTO.setPrecio(producto.getPrecio());
        responseDTO.setStock(producto.getStock());
        responseDTO.setCodigoSKU(producto.getCodigoSKU());
        responseDTO.setFechaRegistro(producto.getFechaRegistro());
        responseDTO.setEstadoStock(calcularEstadoStock(producto.getStock()));
        return responseDTO;
    }

    private String calcularEstadoStock(Integer stock) {
        if (stock == 0) {
            return "SIN STOCK";
        }
        if (stock < 10) {
            return "STOCK BAJO";
        }
        return "DISPONIBLE";
    }
}
