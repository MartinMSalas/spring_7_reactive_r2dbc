package com.sparta.spring_7_reactive.r2dbc.repository;

import com.sparta.spring_7_reactive.r2dbc.config.DatabaseConfig;
import com.sparta.spring_7_reactive.r2dbc.domain.Beer;
import com.sparta.spring_7_reactive.r2dbc.mapper.BeerMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.context.annotation.Import;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataR2dbcTest
@Import(DatabaseConfig.class)
class BeerRepositoryTest {

    @Autowired
    BeerRepository beerRepository;
//    @Autowired
//    ObjectMapper objectMapper;



    @Test
    void givenValidBeer_whenSave_thenReturnsSavedBeer() {
        // given
        Beer beerToSave = getTestBeer();

        // when
        Mono<Beer> savedBeerMono = beerRepository.save(beerToSave);

        // then
        StepVerifier.create(savedBeerMono)
                .assertNext(savedBeer -> {
                    assertNotNull(savedBeer);
                    assertNotNull(savedBeer.getBeerId());
                    assertEquals(beerToSave.getBeerName(), savedBeer.getBeerName());
                    assertEquals(beerToSave.getBeerStyle(), savedBeer.getBeerStyle());
                    assertEquals(beerToSave.getUpc(), savedBeer.getUpc());
                    assertEquals(beerToSave.getQuantityOnHand(), savedBeer.getQuantityOnHand());
                    assertEquals(beerToSave.getPrice(), savedBeer.getPrice());
                })
                .verifyComplete();
    }

    Beer getTestBeer() {

        return Beer.builder()
                .beerName("Beer")
                .beerStyle("Beer")
                .price(BigDecimal.valueOf(22))
                .quantityOnHand(8)
                .upc("12345")
                .build();
    }

}