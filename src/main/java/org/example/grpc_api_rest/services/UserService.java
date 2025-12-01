package org.example.grpc_api_rest.services;

import io.grpc.stub.StreamObserver;
import org.example.grpc_api_rest.entities.Utilisateur;
import org.example.grpc_api_rest.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stub.AuthenticationGrpc;
import stub.User;
import stub.User.*;

@Service
public class UserService extends AuthenticationGrpc.AuthenticationImplBase {
    UtilisateurRepository utilisateurRepository;

    @Autowired
    public UserService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public Utilisateur getUtilisateur(String login, String passe) {
        System.out.println(login + " " + passe);
        Utilisateur utilisateur;
        utilisateur = utilisateurRepository.findByUserNameAndPassWord(login, passe);
        return utilisateur;
    }


    @Override
    public void login(User.Login request, StreamObserver<Response> responseObserver) {
        String username = request.getUsername();
        String password = request.getPassword();
        Response.Builder reponse;
        if(getUtilisateur(username,password)!=null) {
            reponse = Response.newBuilder();
            reponse.setMsgResponse("success").setIdResponse(1);
        }
        else {
            reponse = Response.newBuilder().setMsgResponse("fail").setIdResponse(-1);
        }
        responseObserver.onNext(reponse.build());
        responseObserver.onCompleted();
    }

}
