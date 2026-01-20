package com.atiper.Assignment_github_repository_listing_api;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.TestPropertySource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = "github.api.base-url=http://localhost:8089")
class RepositoryControllerIntegrationTest {

    @LocalServerPort
    private int port;

    private static WireMockServer wireMockServer;
    private static final int WIREMOCK_PORT = 8089;

    @BeforeAll
    static void startWireMock() {
        wireMockServer = new WireMockServer(WIREMOCK_PORT);
        wireMockServer.start();
        configureFor("localhost", WIREMOCK_PORT);
    }

    @AfterAll
    static void stopWireMock() {
        wireMockServer.stop();
    }

    @Test
    void shouldReturn404WhenGithubUserDoesNotExist() throws Exception {

        // GIVEN: GitHub API returns 404
        stubFor(get(urlEqualTo("/users/nonexistinguser"))
                .willReturn(aResponse()
                        .withStatus(404)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                {
                                  "message": "Not Found"
                                }
                                """)));

        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setErrorHandler(new DefaultResponseErrorHandler() {
            @Override
            public boolean hasError(org.springframework.http.client.ClientHttpResponse response) {
                return false;
            }
        });

        // WHEN
        String url = "http://localhost:" + port + "/api/repositories/nonexistinguser";
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        // THEN
        assertThat(response.getStatusCode().value()).isEqualTo(404);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode body = mapper.readTree(response.getBody());

        assertThat(body.get("status").asInt()).isEqualTo(404);
        assertThat(body.get("message").asText()).isEqualTo("GitHub user not found");
    }
}
