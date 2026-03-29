package com.sparta.spring_7_reactive.r2dbc.repository;

import com.sparta.spring_7_reactive.r2dbc.config.DatabaseConfig;
import com.sparta.spring_7_reactive.r2dbc.domain.Beer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataR2dbcTest
@Import(DatabaseConfig.class)
class BeerRepositoryTest {

    @Autowired
    BeerRepository beerRepository;

    @Test
    void saveNewBeer() {
        Beer beer = getTestBeer();
        beerRepository.save(beer)
                .subscribe(IO::println);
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