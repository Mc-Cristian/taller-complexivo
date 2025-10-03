package com.example.TiendaApplication.services;

import com.example.TiendaApplication.models.Role;
import com.example.TiendaApplication.models.User;
import com.example.TiendaApplication.repository.RoleRepository;
import com.example.TiendaApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    @Autowired
    UserRepository repository;

    @Autowired
    RoleRepository roleRepository;

    // Método para guardar usuario
    public User save(User user) {
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("ROLE_USER");
                    return roleRepository.save(newRole);
                });

        user.getRoles().add(userRole);
        return this.repository.save(user);
    }
}
