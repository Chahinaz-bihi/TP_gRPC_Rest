package org.example.grpc_api_rest;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import stub.AuthenticationGrpc.*;

@Configuration
public class ClientConfig {
    @Bean
    public ManagedChannel grpcChannel() {
        return ManagedChannelBuilder
                .forAddress("localhost", 9091) // Adresse et port du serveur gRPC
                .usePlaintext()
                .build();

    }
    @Bean
    public stub.AuthenticationGrpc.AuthenticationBlockingStub userServiceStub(ManagedChannel channel) {
        return stub.AuthenticationGrpc.newBlockingStub(channel);
    }
}
