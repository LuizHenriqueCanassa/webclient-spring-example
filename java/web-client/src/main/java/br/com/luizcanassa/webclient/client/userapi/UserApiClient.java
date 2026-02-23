package br.com.luizcanassa.webclient.client.userapi;

import br.com.luizcanassa.webclient.client.userapi.request.CreateUserRequest;
import br.com.luizcanassa.webclient.client.userapi.response.UserResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;
import reactor.core.publisher.Mono;

public interface UserApiClient {
    @PostExchange("/user")
    Mono<Void> createUser(@RequestBody CreateUserRequest createUserRequest);

    @GetExchange("/user")
    Mono<UserResponse> findByEmail(@RequestParam(name = "email") String email);
}
