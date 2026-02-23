package br.com.luizcanassa.webclient.config;

import br.com.luizcanassa.webclient.client.productapi.ProductApiClient;
import br.com.luizcanassa.webclient.exception.WebClientException;
import br.com.luizcanassa.webclient.client.userapi.UserApiClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import reactor.core.publisher.Mono;

@Configuration
class WebClientConfiguration {

    @Bean
    public UserApiClient userApiClient() {
        WebClient webClient = WebClient.builder().baseUrl("http://localhost:8181")
                .defaultStatusHandler(HttpStatusCode::is4xxClientError, clientResponse -> {
                    return Mono.error(new WebClientException("Erro ao chamar a api", clientResponse.statusCode()));
                })
                .defaultStatusHandler(HttpStatusCode::is5xxServerError, response -> {
                    return Mono.error(new WebClientException("Erro ao chamar a api", response.statusCode()));
                })
                .build();

        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(WebClientAdapter.create(webClient)).build();

        return factory.createClient(UserApiClient.class);
    }

    @Bean
    public ProductApiClient productApiClient() {
        WebClient webClient = WebClient.builder().baseUrl("http://localhost:8182")
                .defaultStatusHandler(HttpStatusCode::is4xxClientError, clientResponse -> {
                    return Mono.error(new WebClientException("Erro ao chamar a api", clientResponse.statusCode()));
                })
                .defaultStatusHandler(HttpStatusCode::is5xxServerError, response -> {
                    return Mono.error(new WebClientException("Erro ao chamar a api", response.statusCode()));
                })
                .build();

        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(WebClientAdapter.create(webClient)).build();

        return factory.createClient(ProductApiClient.class);
    }
}
