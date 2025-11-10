package com.tecsup.demo;

import com.tecsup.demo.domain.entities.Usuario;
import com.tecsup.demo.domain.persistence.IUsuarioDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private IUsuarioDao usuarioDao;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Usuario salas = usuarioDao.findByUsername("salas");
        if (salas != null) {
            salas.setPassword(passwordEncoder.encode("test"));
            usuarioDao.save(salas);
        }
    }
}