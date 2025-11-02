package com.juancuero.input.rest.controller.query;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.juancuero.TestApplication;
import com.juancuero.input.rest.controller.command.request.CompareProductsRequest;
import com.juancuero.model.ProductWithSpecifications;
import com.juancuero.query.compareProducts.CompareProductsService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@SpringBootTest(classes = TestApplication.class)
@AutoConfigureMockMvc
class CompareProductsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CompareProductsService service;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Container
    public static PostgreSQLContainer<?> postgresContainer = new PostgreSQLContainer<>("postgres:latest")
            .withDatabaseName("testdb")
            .withUsername("postgres")
            .withPassword("postgres");

    @DynamicPropertySource
    static void registerPgProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgresContainer::getJdbcUrl);
        registry.add("spring.datasource.username", postgresContainer::getUsername);
        registry.add("spring.datasource.password", postgresContainer::getPassword);
    }

    @Test
    void shouldCompareProductsSuccessfully() throws Exception {
        UUID uuid1 = UUID.randomUUID();
        UUID uuid2 = UUID.randomUUID();

        CompareProductsRequest request = new CompareProductsRequest(List.of(uuid1, uuid2));

        List<ProductWithSpecifications> response = List.of(
                new ProductWithSpecifications(
                        uuid1,
                        "Laptop HP",
                        "Intel i7 16GB RAM",
                        4500.0,
                        List.of(new ProductWithSpecifications.Specification("RAM", "16GB")),
                        4.5
                ),
                new ProductWithSpecifications(
                        uuid2,
                        "Smart TV Samsung",
                        "55'' 4K UHD",
                        3200.0,
                        List.of(new ProductWithSpecifications.Specification("Pantalla", "55 pulgadas")),
                        4.7
                )
        );

        Mockito.when(service.execute(List.of(uuid1, uuid2))).thenReturn(response);

        mockMvc.perform(post("/products/compare")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].uuid", is(uuid1.toString())))
                .andExpect(jsonPath("$[0].name", is("Laptop HP")))
                .andExpect(jsonPath("$[0].rating", is(4.5)))
                .andExpect(jsonPath("$[1].name", is("Smart TV Samsung")))
                .andExpect(jsonPath("$[1].specifications[0].name", is("Pantalla")))
                .andExpect(jsonPath("$[1].rating", is(4.7)));

        Mockito.verify(service).execute(List.of(uuid1, uuid2));
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsFound() throws Exception {
        CompareProductsRequest request = new CompareProductsRequest(List.of());

        Mockito.when(service.execute(List.of())).thenReturn(List.of());

        mockMvc.perform(post("/products/compare")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));

        Mockito.verify(service).execute(List.of());
    }
}
