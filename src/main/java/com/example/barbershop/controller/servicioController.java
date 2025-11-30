package com.example.barbershop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.barbershop.entities.servicio;
import com.example.barbershop.service.servicioService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/servicios")
@CrossOrigin(origins = "*")
public class servicioController {

     @Autowired
    private servicioService servicioService;
    
    @GetMapping
    public List<servicio> obtenerTodos() {
        return servicioService.obtenerTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<servicio> obtenerPorId(@PathVariable Integer id) {
        Optional<servicio> servicio = servicioService.obtenerPorId(id);
        return servicio.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public servicio crearServicio(@RequestBody servicio servicio) {
        return servicioService.guardar(servicio);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<servicio> actualizarServicio(@PathVariable Integer id, @RequestBody servicio servicio) {
        if (!servicioService.obtenerPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        servicio.setId(id);
        return ResponseEntity.ok(servicioService.guardar(servicio));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarServicio(@PathVariable Integer id) {
        servicioService.eliminar(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/cliente/{clienteId}")
    public List<servicio> obtenerPorCliente(@PathVariable Integer clienteId) {
        return servicioService.obtenerPorCliente(clienteId);
    }
    
    @GetMapping("/barbero/{barberoId}")
    public List<servicio> obtenerPorBarbero(@PathVariable Integer barberoId) {
        return servicioService.obtenerPorBarbero(barberoId);
    }
}
