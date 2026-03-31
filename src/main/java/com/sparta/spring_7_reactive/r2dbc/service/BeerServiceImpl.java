package com.sparta.spring_7_reactive.r2dbc.service;

import com.sparta.spring_7_reactive.r2dbc.domain.Beer;
import com.sparta.spring_7_reactive.r2dbc.mapper.BeerMapper;
import com.sparta.spring_7_reactive.r2dbc.model.BeerDTO;
import com.sparta.spring_7_reactive.r2dbc.repository.BeerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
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
    public Mono<BeerDTO> createBeer(BeerDTO beerDto) {
        log.debug("BeerService:createBeer beerDto={}", beerDto);

        return beerRepository.save(beerMapper.beerDtoToBeer(beerDto)).map(beerMapper::beerToBeerDto);
    }


    @Override
    public Mono<BeerDTO> getBeerById(int beerId) {
        log.debug("BeerService:getBeerById with id {}", beerId);

        return beerRepository.findById(beerId)
                .switchIfEmpty(beerNotFound(beerId))
                .map(beerMapper::beerToBeerDto);

    }

    @Override
    public Flux<BeerDTO> listBeers() {
        log.debug("BeerService:listBeers()");

        return beerRepository.findAll().map(beerMapper::beerToBeerDto);
    }

    @Override
    public Mono<BeerDTO> updateBeer(int beerId, BeerDTO beerDto) {
        log.debug("BeerService:updateBeer beerId={}, beerDto={}", beerId, beerDto);

        return beerRepository.findById(beerId)
                .switchIfEmpty(beerNotFound(beerId))
                .flatMap(existingBeer -> {
                    applyFullUpdate(existingBeer, beerDto);
                    return beerRepository.save(existingBeer);
                })
                .map(beerMapper::beerToBeerDto);
    }

    @Override
    public Mono<BeerDTO> patchBeer(int beerId, BeerDTO beerDto) {
        log.debug("BeerService:patchBeer beerId={}, beerDto={}", beerId, beerDto);

        return beerRepository.findById(beerId)
                .switchIfEmpty(beerNotFound(beerId))
                .flatMap(existingBeer -> {
                    applyPatch(existingBeer, beerDto);
                    return beerRepository.save(existingBeer);
                })
                .map(beerMapper::beerToBeerDto);
    }

    @Override
    public Mono<BeerDTO> deleteBeer(int beerId) {
        return beerRepository.findById(beerId)
                .switchIfEmpty(beerNotFound(beerId))
                .flatMap(existingBeer -> {
                    BeerDTO deletedBeerDTO = beerMapper.beerToBeerDto(existingBeer);
                    return beerRepository.delete(existingBeer)
                            .thenReturn(deletedBeerDTO);
                });

    }

    private Mono<Beer> beerNotFound(int beerId) {
        return Mono.error(
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Beer not found with id: " + beerId
                )
        );
    }

    private void applyFullUpdate(Beer existingBeer, BeerDTO beerDto) {
        existingBeer.setBeerName(beerDto.getBeerName());
        existingBeer.setBeerStyle(beerDto.getBeerStyle());
        existingBeer.setUpc(beerDto.getUpc());
        existingBeer.setQuantityOnHand(beerDto.getQuantityOnHand());
        existingBeer.setPrice(beerDto.getPrice());
    }

    private void applyPatch(Beer existingBeer, BeerDTO beerDto) {
        if (beerDto.getBeerName() != null) {
            existingBeer.setBeerName(beerDto.getBeerName());
        }
        if (beerDto.getBeerStyle() != null) {
            existingBeer.setBeerStyle(beerDto.getBeerStyle());
        }
        if (beerDto.getUpc() != null) {
            existingBeer.setUpc(beerDto.getUpc());
        }
        if (beerDto.getQuantityOnHand() != null) {
            existingBeer.setQuantityOnHand(beerDto.getQuantityOnHand());
        }
        if (beerDto.getPrice() != null) {
            existingBeer.setPrice(beerDto.getPrice());
        }
    }

}
