package com.sparta.spring_7_reactive.r2dbc.service;

import com.sparta.spring_7_reactive.r2dbc.model.BeerDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/*
 * Author: M
 * Date: 28-Mar-26
 * Project Name: r2dbc
 * Description: beExcellent
 */

public interface BeerService {

    Flux<BeerDTO> listBeers();

    Mono<BeerDTO> getBeerById(String beerId);

    Mono<BeerDTO> createBeer(BeerDTO beerDTO);

    Mono<BeerDTO> updateBeer(String beerId, BeerDTO beerDTO);

    Mono<BeerDTO> patchBeer(String beerId, BeerDTO beerDTO);

    Mono<BeerDTO> deleteBeer(String beerId);
}
