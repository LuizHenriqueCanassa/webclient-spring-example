package br.com.luizcanassa.webclient.client.userapi.request;

public record CreateUserRequest(
        String username,
        String email,
        String password
) {
}
