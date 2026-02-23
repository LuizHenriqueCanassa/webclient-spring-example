package br.com.luizcanassa.webclient.service;


import br.com.luizcanassa.webclient.client.userapi.request.CreateUserRequest;
import br.com.luizcanassa.webclient.client.userapi.response.UserResponse;
import reactor.core.publisher.Mono;

public interface UserService {
    Mono<UserResponse> findByEmail(String email);
    Mono<Void> createUser(CreateUserRequest createUserRequest);
}
