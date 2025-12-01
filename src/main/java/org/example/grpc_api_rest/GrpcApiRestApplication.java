package org.example.grpc_api_rest;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.example.grpc_api_rest.entities.Utilisateur;
import org.example.grpc_api_rest.repositories.UtilisateurRepository;
import org.example.grpc_api_rest.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GrpcApiRestApplication implements CommandLineRunner {
    @Autowired
    UtilisateurRepository utilisateurRepository;
    @Autowired
    UserService userService;
    public static void main(String[] args) {
        SpringApplication.run( GrpcApiRestApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        Utilisateur util1 = Utilisateur.builder()
                .username("admin")
                .password("password")
                .build();
        utilisateurRepository.save(util1);
        Utilisateur util2 = Utilisateur.builder()
                .username("user")
                .password("1234")
                .build();
        utilisateurRepository.save(util2);

//suite de la méthode run
        Server server = ServerBuilder.forPort(9091)
                .addService(userService) // Bean injecté par Spring
                .build()
                .start();
        System.out.println("Server Started on port : " + server.getPort());
        server.awaitTermination();
    }
}
