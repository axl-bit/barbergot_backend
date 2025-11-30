package com.example.barbershop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.barbershop.dto.servicioDto;
import com.example.barbershop.entities.servicio;
import com.example.barbershop.repository.servicioRespository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class servicioService {

    @Autowired
    private servicioRespository servicioRepository;
    
    public List<servicio> obtenerTodos() {
        return servicioRepository.findAll();
    }
    
    public Optional<servicio> obtenerPorId(Integer id) {
        return servicioRepository.findById(id);
    }
    
    public servicio guardar(servicio servicio) {
        return servicioRepository.save(servicio);
    }
    
    public void eliminar(Integer id) {
        servicioRepository.deleteById(id);
    }
    
    public List<servicio> obtenerPorCliente(Integer clienteId) {
        return servicioRepository.findByClienteId(clienteId);
    }
    
    public List<servicio> obtenerPorBarbero(Integer barberoId) {
        return servicioRepository.findByBarberoId(barberoId);
    }
    
    public List<servicio> obtenerPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return servicioRepository.findByFechaServicioBetween(inicio, fin);
    }
    
    public List<servicio> obtenerPorEstado(Integer estadoId) {
        return servicioRepository.findByEstadoServicio(estadoId);
    }
    
    public List<servicioDto> obtenerTodosDTO() {
        return servicioRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public servicio actualizarEstadoServicio(Integer servicioId, Integer nuevoEstadoId) {
        return servicioRepository.findById(servicioId)
                .map(servicio -> {
                    // Aquí se actualizaría el estado del servicio
                    // servicio.setEstadoServicio(nuevoEstado);
                    return servicioRepository.save(servicio);
                })
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con ID: " + servicioId));
    }
    
    private servicioDto convertirADTO(servicio servicio) {
        servicioDto dto = new servicioDto();
        dto.setId(servicio.getId());
        dto.setFechaServicio(servicio.getFechaServicio());
        dto.setDireccion(servicio.getDireccion());
        dto.setLobgeo(servicio.getLobgeo());
        dto.setObservaciones(servicio.getObservaciones());
        dto.setFechaAlta(servicio.getFechaAlta());
        
        if (servicio.getTipoServicio() != null) {
            dto.setTipoServicioId(servicio.getTipoServicio().getId());
            dto.setTipoServicio(servicio.getTipoServicio().getTipoServicio());
        }
        
        if (servicio.getMedioPago() != null) {
            dto.setMedioPagoId(servicio.getMedioPago().getId());
            dto.setMedioPago(servicio.getMedioPago().getMedioPago());
        }
        
        if (servicio.getEstadoServicio() != null) {
            dto.setEstadoServicioId(servicio.getEstadoServicio().getId());
            dto.setEstadoServicio(servicio.getEstadoServicio().getEstadoServicio());
        }
        
        if (servicio.getCliente() != null) {
            dto.setClienteId(servicio.getCliente().getId());
            dto.setClienteNombre(servicio.getCliente().getNombre() + " " + servicio.getCliente().getApellido());
        }
        
        if (servicio.getBarbero() != null) {
            dto.setBarberoId(servicio.getBarbero().getId());
            dto.setBarberoNombre(servicio.getBarbero().getNombre() + " " + servicio.getBarbero().getApellido());
        }
        
        if (servicio.getComentario() != null) {
            dto.setComentarioId(servicio.getComentario().getId());
        }
        
        if (servicio.getHistoricoServicio() != null) {
            dto.setHistoricoServicioId(servicio.getHistoricoServicio().getId());
        }
        
        return dto;
    }
}
