package br.com.luizcanassa.webclient.controller;

import br.com.luizcanassa.webclient.client.userapi.request.CreateUserRequest;
import br.com.luizcanassa.webclient.client.userapi.response.UserResponse;
import br.com.luizcanassa.webclient.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(final UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public Mono<ResponseEntity<UserResponse>> findByEmail(@RequestParam final String email) {
        return userService.findByEmail(email)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mono<ResponseEntity<Void>> createUser(@RequestBody final CreateUserRequest createUserRequest) {
        Mono<Void> operationCreateUser = userService.createUser(createUserRequest);

        return operationCreateUser.then(
                Mono.defer(() -> Mono.just(ResponseEntity.status(HttpStatus.CREATED).build()))
        );
    }
}
