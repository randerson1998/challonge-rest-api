package com.bbxscot.challonge_rest_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.client.*;
import org.springframework.security.oauth2.client.endpoint.OAuth2AccessTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2AuthorizationCodeGrantRequest;
import org.springframework.security.oauth2.client.endpoint.OAuth2RefreshTokenGrantRequest;
import org.springframework.security.oauth2.client.http.OAuth2ErrorResponseErrorHandler;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.client.web.AuthenticatedPrincipalOAuth2AuthorizedClientRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizedClientRepository;
import org.springframework.security.oauth2.core.endpoint.OAuth2AccessTokenResponse;
import org.springframework.security.oauth2.core.http.converter.OAuth2AccessTokenResponseHttpMessageConverter;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final MediaType VND_JSON = MediaType.valueOf("application/vnd.api+json");

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            OAuth2AuthorizedClientRepository authorizedClientRepository) throws Exception {
        return http
                // Allows / to be publicly accessible
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/").permitAll();
                    auth.anyRequest().authenticated();
                })
                .oauth2Login(oauth2 -> oauth2
                        .tokenEndpoint(token -> token
                                .accessTokenResponseClient(challongeTokenResponseClient())
                        )
                        .userInfoEndpoint(userInfo -> userInfo
                                .userService(challongeUserService())
                        )
                        .authorizedClientRepository(authorizedClientRepository)
                )
                .formLogin(withDefaults())
                .build();
    }

    @Bean
    public OAuth2AccessTokenResponseClient<OAuth2AuthorizationCodeGrantRequest> challongeTokenResponseClient() {
        var tokenConverter = new OAuth2AccessTokenResponseHttpMessageConverter();
        tokenConverter.setSupportedMediaTypes(List.of(MediaType.APPLICATION_JSON, MediaType.ALL));
        var errorHandler = new OAuth2ErrorResponseErrorHandler();

        // Setup to parse in the token
        RestClient restClient = RestClient.builder()
                .configureMessageConverters(builder -> builder.addCustomConverter(tokenConverter))
                .defaultStatusHandler(
                        org.springframework.http.HttpStatusCode::isError,
                        (req, res) -> errorHandler.handleError(req.getURI(), req.getMethod(), res)
                )
                .build();

        return grantRequest -> {
            ClientRegistration reg = grantRequest.getClientRegistration();
            var authExchange = grantRequest.getAuthorizationExchange();

            String jsonBody = """
                    {
                      "grant_type": "authorization_code",
                      "client_id": "%s",
                      "client_secret": "%s",
                      "code": "%s",
                      "redirect_uri": "%s"
                    }
                    """.formatted(
                    reg.getClientId(),
                    reg.getClientSecret(),
                    authExchange.getAuthorizationResponse().getCode(),
                    authExchange.getAuthorizationRequest().getRedirectUri()
            );

            return restClient.post()
                    .uri(reg.getProviderDetails().getTokenUri())
                    .header(HttpHeaders.USER_AGENT, "challonge-rest-api")
                    .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                    .contentType(VND_JSON)
                    .body(jsonBody)
                    .retrieve()
                    .body(OAuth2AccessTokenResponse.class);
        };
    }

    @Bean
    public OAuth2AccessTokenResponseClient<OAuth2RefreshTokenGrantRequest> challongeRefreshTokenClient() {
        var tokenConverter = new OAuth2AccessTokenResponseHttpMessageConverter();
        tokenConverter.setSupportedMediaTypes(List.of(MediaType.APPLICATION_JSON, MediaType.ALL));
        var errorHandler = new OAuth2ErrorResponseErrorHandler();

        RestClient restClient = RestClient.builder()
                .configureMessageConverters(builder -> builder.addCustomConverter(tokenConverter))
                .defaultStatusHandler(
                        org.springframework.http.HttpStatusCode::isError,
                        (req, res) -> errorHandler.handleError(req.getURI(), req.getMethod(), res)
                )
                .build();

        return refreshRequest -> {
            ClientRegistration reg = refreshRequest.getClientRegistration();

            String jsonBody = """
                {
                  "grant_type": "refresh_token",
                  "client_id": "%s",
                  "client_secret": "%s",
                  "refresh_token": "%s"
                }
                """.formatted(
                    reg.getClientId(),
                    reg.getClientSecret(),
                    refreshRequest.getRefreshToken().getTokenValue()
            );

            return restClient.post()
                    .uri(reg.getProviderDetails().getTokenUri())
                    .header(HttpHeaders.USER_AGENT, "challonge-rest-api")
                    .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                    .contentType(VND_JSON)
                    .body(jsonBody)
                    .retrieve()
                    .body(OAuth2AccessTokenResponse.class);
        };
    }

    @Bean
    public OAuth2AuthorizedClientManager authorizedClientManager(
            ClientRegistrationRepository clientRegistrationRepository,
            OAuth2AuthorizedClientRepository authorizedClientRepository,
            OAuth2AccessTokenResponseClient<OAuth2RefreshTokenGrantRequest> challongeRefreshTokenClient) {

        OAuth2AuthorizedClientProvider authorizedClientProvider =
                OAuth2AuthorizedClientProviderBuilder.builder()
                        .authorizationCode()
                        .refreshToken(configurer -> configurer
                                .accessTokenResponseClient(challongeRefreshTokenClient))
                        .build();

        DefaultOAuth2AuthorizedClientManager manager =
                new DefaultOAuth2AuthorizedClientManager(
                        clientRegistrationRepository, authorizedClientRepository);
        manager.setAuthorizedClientProvider(authorizedClientProvider);
        return manager;
    }

    @Bean
    public OAuth2AuthorizedClientService authorizedClientService(
            JdbcOperations jdbcOperations,
            ClientRegistrationRepository clientRegistrationRepository) {
        return new JdbcOAuth2AuthorizedClientService(jdbcOperations, clientRegistrationRepository);
    }

    @Bean
    public OAuth2AuthorizedClientRepository authorizedClientRepository(
            OAuth2AuthorizedClientService authorizedClientService) {
        return new AuthenticatedPrincipalOAuth2AuthorizedClientRepository(authorizedClientService);
    }

    @Bean
    public OAuth2UserService<OAuth2UserRequest, OAuth2User> challongeUserService() {
        MediaType vndApiJson = MediaType.valueOf("application/vnd.api+json");
        RestClient restClient = RestClient.create();

        return userRequest -> {
            String userInfoUri = userRequest.getClientRegistration()
                    .getProviderDetails().getUserInfoEndpoint().getUri();

            Map<String, Object> rawResponse = restClient.get()
                    .uri(userInfoUri)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + userRequest.getAccessToken().getTokenValue())
                    .header("Authorization-Type", "v2")
                    .header(HttpHeaders.USER_AGENT, "challonge-rest-api")
                    .header(HttpHeaders.CONTENT_TYPE, vndApiJson.toString())
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .body(new org.springframework.core.ParameterizedTypeReference<>() {});

            java.util.Map<String, Object> attributes = new java.util.HashMap<>(
                    rawResponse != null ? rawResponse : java.util.Map.of()
            );

            String principalName = "unknown";
            Object dataObj = attributes.get("data");
            if (dataObj instanceof Map<?, ?> dataMap && dataMap.get("id") != null) {
                principalName = String.valueOf(dataMap.get("id"));
            }

            String nameAttributeKey = "principal_name";
            attributes.put(nameAttributeKey, principalName);

            return new org.springframework.security.oauth2.core.user.DefaultOAuth2User(
                    java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_USER")),
                    attributes,
                    nameAttributeKey
            );
        };
    }

}
