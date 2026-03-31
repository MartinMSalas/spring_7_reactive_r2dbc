package com.sparta.spring_7_reactive.r2dbc.controller;

import com.sparta.spring_7_reactive.r2dbc.model.BeerDTO;
import com.sparta.spring_7_reactive.r2dbc.service.BeerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.net.URI;

/*
 * Author: M
 * Date: 28-Mar-26
 * Project Name: r2dbc
 * Description: beExcellent
 */
@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v2/beer")
public class BeerController {

    public static final String BEER_PATH = "/api/v2/beer";
    public static final String BEER_PATH_ID = "/{beerId}";

    private final BeerService beerService;

    @PostMapping
    public Mono<ResponseEntity<BeerDTO>> createBeer(@Validated @RequestBody BeerDTO beerDTO,
                                                    UriComponentsBuilder uriBuilder) {
        log.info("createBeer beerDTO={}", beerDTO);

        return beerService.createBeer(beerDTO)
                .map(savedBeer -> {
                    URI resourceUri = uriBuilder
                            .path(BEER_PATH + BEER_PATH_ID)
                            .buildAndExpand(savedBeer.getBeerId())
                            .toUri();

                    return ResponseEntity
                            .created(resourceUri)
                            .body(savedBeer);
                });

    }

    @GetMapping(BEER_PATH_ID)
    public Mono<ResponseEntity<BeerDTO>> getBeerById(@PathVariable Integer beerId) {
        log.info("getBeerById beerId={}", beerId);

        return beerService.getBeerById(beerId)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    public Flux<BeerDTO> listBeers(){
        log.info("BeerController:listBeers()");
        return beerService.listBeers();
    }

    @PutMapping(BEER_PATH_ID)
    public Mono<ResponseEntity<BeerDTO>> updateBeer(@PathVariable Integer beerId,
                                                    @Validated @RequestBody BeerDTO beerDTO,
                                                    UriComponentsBuilder uriBuilder) {
        log.info("updateBeer beerId={} beerDTO={}",beerId, beerDTO);
        return beerService.updateBeer(beerId, beerDTO)
                .map(updatedBeer -> {
                    URI resourceUri = uriBuilder
                            .path(BEER_PATH + BEER_PATH_ID)
                            .buildAndExpand(updatedBeer.getBeerId())
                            .toUri();

                    return ResponseEntity.ok()
                            .header(HttpHeaders.LOCATION, resourceUri.toString())
                            .header(HttpHeaders.CONTENT_LOCATION, resourceUri.toString())
                            .body(updatedBeer);
                });

    }

    @PatchMapping(BEER_PATH_ID)
    public Mono<ResponseEntity<BeerDTO>>  patchBeer(@PathVariable Integer beerId,
                                                    @RequestBody BeerDTO beerDTO,
                                                    UriComponentsBuilder uriBuilder) {
        log.info("Controller:patchBeer beerId={} beerDTO={}", beerId, beerDTO);

        return beerService.patchBeer(beerId, beerDTO)
                .map(patchedBeer -> {
                    URI resourceUri = uriBuilder
                            .path(BEER_PATH + BEER_PATH_ID)
                            .buildAndExpand(patchedBeer.getBeerId())
                            .toUri();

                    return ResponseEntity.ok()
                            .header(HttpHeaders.LOCATION, resourceUri.toString())
                            .header(HttpHeaders.CONTENT_LOCATION, resourceUri.toString())
                            .body(patchedBeer);
                });

    }


    @DeleteMapping(BEER_PATH_ID)
    public Mono<ResponseEntity<BeerDTO>> deleteBeer(@PathVariable Integer beerId) {
        log.info("deleteBeer beerId={}", beerId);

        return beerService.deleteBeer(beerId)
                .map(ResponseEntity::ok);

    }

}
