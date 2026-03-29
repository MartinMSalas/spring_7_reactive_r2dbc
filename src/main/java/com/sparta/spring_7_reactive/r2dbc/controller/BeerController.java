package com.sparta.spring_7_reactive.r2dbc.controller;

import com.sparta.spring_7_reactive.r2dbc.model.BeerDTO;
import com.sparta.spring_7_reactive.r2dbc.service.BeerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

/*
 * Author: M
 * Date: 28-Mar-26
 * Project Name: r2dbc
 * Description: beExcellent
 */
@RestController
@Slf4j
@AllArgsConstructor
public class BeerController {

    public static final String BEER_PATH ="api/v2/beer";
    public static final String BEERS_PATH_ID ="api/v2/beer/{beerId}";

    private final BeerService beerService;

    @PostMapping(BEER_PATH)
    public Mono<BeerDTO> createBeer(@RequestBody BeerDTO beerDTO) {
        log.info("BeerController:createBeer beerDTO={}", beerDTO);
        Mono<BeerDTO> beerDTOMono = beerService.createBeer(beerDTO);
        log.info("BeerController:createBeer beerDTOMono={}", beerDTOMono);
        return beerDTOMono;
    }

    @GetMapping(BEERS_PATH_ID)
    public Mono<BeerDTO> getBeerById(@PathVariable int beerId) {
        log.info("getBeerById");
        Mono<BeerDTO> beerDTOMono = beerService.getBeerById(beerId);
        return beerDTOMono;
    }

    @GetMapping(BEER_PATH)
    Flux<BeerDTO> listBeers(){
        log.info("listBeers()");
        Flux<BeerDTO> beerFlux = beerService.listBeers();
        log.debug("listBeers()");
        return(beerFlux);
    }


}
