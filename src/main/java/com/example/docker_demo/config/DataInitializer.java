package com.example.docker_demo.config;

import com.example.docker_demo.entity.User;
import com.example.docker_demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si la base de données est déjà initialisée
        if (userRepository.count() == 0) {
            // Créer 3 utilisateurs de test
            User user1 = new User("Alice Martin", "alice.martin@example.com");
            User user2 = new User("Bob Dupont", "bob.dupont@example.com");
            User user3 = new User("Claire Bernard", "claire.bernard@example.com");

            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

            System.out.println("Base de données initialisée avec 3 utilisateurs de test");
        } else {
            System.out.println("La base de données contient déjà " + userRepository.count() + " utilisateur(s)");
        }
    }
}

