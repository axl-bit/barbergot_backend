package com.example.barbershop.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.barbershop.entities.*;
import com.example.barbershop.repository.*;

import java.util.Optional;

@Component
public class dataInitializer implements CommandLineRunner {

    @Autowired
    private tipoUsuarioRepository tipoUsuarioRepository;
    
    @Autowired
    private usuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        if (tipoUsuarioRepository.count() == 0) {
            inicializarDatos();
        }
    }
    
    private void inicializarDatos() {
        System.out.println("Inicializando datos básicos...");
        
        // Tipos de Usuario básicos
        tipoUsuario admin = new tipoUsuario();
        admin.setTipoUsuario("ADMIN");
        admin.setActivo("S");
        tipoUsuarioRepository.save(admin);
        
        tipoUsuario barbero = new tipoUsuario();
        barbero.setTipoUsuario("BARBERO");
        barbero.setActivo("S");
        tipoUsuarioRepository.save(barbero);
        
        tipoUsuario cliente = new tipoUsuario();
        cliente.setTipoUsuario("CLIENTE");
        cliente.setActivo("S");
        tipoUsuarioRepository.save(cliente);
        
        // Usuario admin por defecto
        Optional<usuario> adminExistente = usuarioRepository.findByCorreo("admin@barbershop.com");
        if (adminExistente.isEmpty()) {
            usuario adminUser = new usuario();
            adminUser.setNombre("Admin");
            adminUser.setApellido("Sistema");
            adminUser.setCorreo("admin@barbershop.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setTipoUsuario(admin);
            adminUser.setActivo("S");
            usuarioRepository.save(adminUser);
            
            System.out.println("Usuario admin creado: admin@barbershop.com / admin123");
        }
        
        System.out.println("Aplicación lista en: http://localhost:8080/api");
    }
}
