package com.sparta.spring_7_reactive.r2dbc.service;

import com.sparta.spring_7_reactive.r2dbc.mapper.BeerMapper;
import com.sparta.spring_7_reactive.r2dbc.model.BeerDTO;
import com.sparta.spring_7_reactive.r2dbc.repository.BeerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/*
 * Author: M
 * Date: 28-Mar-26
 * Project Name: r2dbc
 * Description: beExcellent
 */
@Primary
@Service
@Slf4j
@RequiredArgsConstructor
public class BeerServiceImpl implements BeerService {


    private final BeerRepository beerRepository;

    private final BeerMapper beerMapper;



    @Override
    public Mono<BeerDTO> createBeer(BeerDTO beerDTO) {
        log.debug("BeerService:createBeer beerDTO={}", beerDTO);

        Mono<BeerDTO> beerMonoDTO = beerRepository.save(beerMapper.beerDTOToBeer(beerDTO)).map(beerMapper::beerToBeerDTO);
        return beerMonoDTO;
    }

    @Override
    public Mono<BeerDTO> getBeerById(int beerId) {
        log.debug("BeerService:getBeerById with id {}", beerId);

        return beerRepository.findById(beerId).map(beerMapper::beerToBeerDTO);

    }


    @Override
    public Flux<BeerDTO> listBeers() {
        log.debug("BeerServicel:istBeers()");

        return beerRepository.findAll().map(beerMapper::beerToBeerDTO);
    }
}
