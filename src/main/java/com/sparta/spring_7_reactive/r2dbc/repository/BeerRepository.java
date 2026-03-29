package com.sparta.spring_7_reactive.r2dbc.repository;

import com.sparta.spring_7_reactive.r2dbc.domain.Beer;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

/*
 * Author: M
 * Date: 28-Mar-26
 * Project Name: r2dbc
 * Description: beExcellent
 */
@Repository
public interface BeerRepository extends ReactiveCrudRepository<Beer, Integer> {


}
