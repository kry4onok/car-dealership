package org.example;

import org.example.application.dto.request.CreateUserCommand;
import org.example.application.dto.response.UserResponse;
import org.example.domain.entities.Car;
import org.example.domain.entities.User;
import org.example.domain.enums.BodyType;
import org.example.domain.enums.CarStatus;
import org.example.domain.enums.Color;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.GearBoxType;
import org.example.domain.enums.Role;
import org.example.domain.repository.CarRepository;
import org.example.domain.repository.UserRepository;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Login;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.PasswordHash;
import org.example.domain.valueobjects.UserId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApplicationIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test")
            .withInitScript("init-postgres.sql");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.liquibase.enabled", () -> true);
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "none");
    }

    @Autowired JdbcTemplate jdbcTemplate;
    @Autowired UserRepository userRepository;
    @Autowired CarRepository carRepository;
    @Autowired TestRestTemplate restTemplate;

    @Test
    void liquibaseApplied() {
        Integer tables = jdbcTemplate.queryForObject(
                "select count(*) from information_schema.tables where table_name = 'customOrderSelectedOptions'",
                Integer.class
        );
        assertThat(tables).isNotNull();
        assertThat(tables).isEqualTo(1);
    }

    @Test
    void userRepositoryWorksAndSeedPresent() {
        assertThat(userRepository.findByLogin(new Login("admin"))).isPresent();

        UserId id = UserId.generateId();
        User user = new User(id, new Login("u" + id.value().toString().substring(0, 6)), Set.of(Role.USER), new PasswordHash("hash2"));
        userRepository.save(user);

        assertThat(userRepository.findById(id)).isPresent();
    }

    @Test
    void carRepositoryWorks() {
        UUID seedModelId = UUID.fromString("10000000-0000-0000-0000-000000000001");
        Car car = new Car(
                CarId.generateId(),
                new CarModelId(seedModelId),
                BodyType.SEDAN,
                FuelType.PETROL,
                DriveType.FWD,
                GearBoxType.AUTOMATIC,
                Color.BLACK,
                150,
                2.0,
                new Money(new BigDecimal("12345.00")),
                CarStatus.AVAILABLE,
                true
        );
        carRepository.save(car);

        assertThat(carRepository.findById(car.getId())).isPresent();
        assertThat(carRepository.findByStatus(CarStatus.AVAILABLE)).isNotEmpty();
    }

    @Test
    void restCreateUserWorks() {
        CreateUserCommand cmd = new CreateUserCommand("restuser", "pass1234", Set.of(Role.USER));
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth("integration-test-token");

        ResponseEntity<UserResponse> response = restTemplate.exchange(
                "/api/users",
                HttpMethod.POST,
                new HttpEntity<>(cmd, headers),
                UserResponse.class
        );

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        UserResponse body = response.getBody();
        assertThat(body).isNotNull();
        assertThat(body.login()).isEqualTo("restuser");
    }

    @Test
    void openApiDocsEndpointWorks() {
        var response = restTemplate.getForEntity("/v3/api-docs", String.class);
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).contains("\"openapi\"");
    }

    @TestConfiguration
    static class JwtTestConfig {

        @Bean
        @Primary
        JwtDecoder jwtDecoder() {
            return token -> Jwt.withTokenValue(token)
                    .header("alg", "none")
                    .claim("sub", "integration-test")
                    .claim("realm_access", Map.of("roles", List.of("ADMIN", "MANAGER", "WAREHOUSE_ADMIN", "USER")))
                    .issuedAt(Instant.now())
                    .expiresAt(Instant.now().plusSeconds(3600))
                    .build();
        }
    }
}
