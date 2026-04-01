package com.sparta.spring_7_reactive.r2dbc.controller;

import com.sparta.spring_7_reactive.r2dbc.domain.Beer;
import com.sparta.spring_7_reactive.r2dbc.model.BeerDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@SpringBootTest
@AutoConfigureWebTestClient
class BeerControllerTest {

    @Autowired
    WebTestClient webTestClient;

    @Order(98)
    @Test
    void testPostCreateBeer() {


        webTestClient.post().uri(BeerController.BEER_PATH)
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .bodyValue(createBeerDTO())
                //.body(Mono.just(beerDTO), BeerDTO.class)
                .exchange()
                .expectStatus().isCreated()
                .expectHeader().contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .expectHeader().location("/api/v2/beer/4")
                .expectBody(BeerDTO.class);

    }

    @Order(97)
    @Test
    void testPostCreateBeerBadData() {

        BeerDTO beerDTO = createBeerDTO();
        beerDTO.setBeerName("");
        webTestClient.post().uri(BeerController.BEER_PATH)
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .bodyValue(beerDTO)
                //.body(Mono.just(beerDTO), BeerDTO.class)
                .exchange()
                .expectStatus().isBadRequest()
                .expectHeader().contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .expectBody(BeerDTO.class);


    }

    @Order(1)
    @Test
    void testGetBeerById() {
        webTestClient.get().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,1)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().valueEquals("Content-Type", "application/json")
                .expectBody(BeerDTO.class);

    }

    @Order(5)
    @Test
    void testGetBeerByIdNotFound() {

        webTestClient.get().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,555)
                .exchange()
                .expectStatus().isNotFound();

    }

    @Order(2)
    @Test
    void testListBeers() {
        webTestClient.get().uri(BeerController.BEER_PATH)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().valueEquals("Content-Type", "application/json")
                .expectBody().jsonPath("$.size()").isEqualTo(3);


    }
    @Order(3)
    @Test
    void testPutUpdateBeer() {
        webTestClient.put().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,1)
                .body(Mono.just(createBeerDTO()), BeerDTO.class)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().valueEquals("Content-Type", "application/json")
                .expectHeader().location("/api/v2/beer/1")
                .expectBody(BeerDTO.class);

    }
    @Order(4)
    @Test
    void testPutUpdateBeerBadRequest() {
        BeerDTO beerDTO = createBeerDTO();
        beerDTO.setBeerName("");
        webTestClient.put().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,1)
                .body(Mono.just(beerDTO), BeerDTO.class)
                .exchange()
                .expectStatus().isBadRequest()
                .expectHeader().valueEquals("Content-Type", "application/json")
                .expectBody(BeerDTO.class);

    }
    @Order(6)
    @Test
    void testPutUpdateBeerNotFound() {
        webTestClient.put().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,666)
                .body(Mono.just(createBeerDTO()), BeerDTO.class)
                .exchange()
                .expectStatus().isNotFound();

    }

    @Order(7)
    @Test
    void testPatchUpdateBeer() {
        webTestClient.patch().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,1)
                .body(Mono.just(createBeerDTO()), BeerDTO.class)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().valueEquals("Content-Type", "application/json")
                .expectHeader().location("/api/v2/beer/1")
                .expectBody(BeerDTO.class);

    }
    @Order(8)
    @Test
    void testPatchUpdateBeerNotFound() {
        webTestClient.patch().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,666)
                .body(Mono.just(createBeerDTO()), BeerDTO.class)
                .exchange()
                .expectStatus().isNotFound();

    }

    @Order(99)
    @Test
    void testDeleteBeerById() {
        webTestClient.delete().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,4)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().valueEquals("Content-Type", "application/json")
                .expectBody(BeerDTO.class);
    }
    @Order(100)
    @Test
    void testDeleteBeerByIdNotFound() {
        webTestClient.delete().uri(BeerController.BEER_PATH + BeerController.BEER_PATH_ID,4)
                .exchange()
                .expectStatus().isNotFound();
    }

    private BeerDTO createBeerDTO() {
        BeerDTO beerDTO = BeerDTO.builder()
                .beerName("Beer")
                .beerStyle("Super Ipa").upc("123").quantityOnHand(412).price(BigDecimal.valueOf(22))
                .build();

        return beerDTO;
    };


}