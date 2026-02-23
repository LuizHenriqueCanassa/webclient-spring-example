package br.com.luizcanassa.webclient.service.impl;

import br.com.luizcanassa.webclient.client.userapi.UserApiClient;
import br.com.luizcanassa.webclient.client.userapi.request.CreateUserRequest;
import br.com.luizcanassa.webclient.client.userapi.response.UserResponse;
import br.com.luizcanassa.webclient.service.UserService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UserServiceImpl implements UserService {
    private final UserApiClient userApiClient;

    public UserServiceImpl(final UserApiClient userApiClient) {
        this.userApiClient = userApiClient;
    }

    @Override
    public Mono<UserResponse> findByEmail(final String email) {
        return userApiClient.findByEmail(email);
    }

    @Override
    public Mono<Void> createUser(final CreateUserRequest createUserRequest) {
        return userApiClient.createUser(createUserRequest);
    }
}
