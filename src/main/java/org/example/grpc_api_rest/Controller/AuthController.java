package org.example.grpc_api_rest.Controller;

import org.example.grpc_api_rest.dtos.UtilisateurDto;
import org.example.grpc_api_rest.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stub.AuthenticationGrpc;
import stub.User;

@RestController
@RequestMapping("/api/user")
public class AuthController {
    @Autowired
    UserService userService;
    private final AuthenticationGrpc.AuthenticationBlockingStub userServiceStub;
    @Autowired
    public AuthController(AuthenticationGrpc.AuthenticationBlockingStub userServiceStub) {
        this.userServiceStub = userServiceStub;
    }
    @PostMapping("/login")
    public String login(@RequestBody UtilisateurDto utilisateur) {

        User.Login request = User.Login.newBuilder()
                .setUsername(utilisateur.username())
                .setPassword(utilisateur.password())
                .build();
        User.Response response = userServiceStub.login(request);
        return "Message: " + response.getMsgResponse() + ", ID: " + response.getIdResponse();
    }
}
