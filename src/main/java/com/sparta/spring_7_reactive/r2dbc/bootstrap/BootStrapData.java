package com.sparta.spring_7_reactive.r2dbc.bootstrap;

import com.sparta.spring_7_reactive.r2dbc.domain.Beer;
import com.sparta.spring_7_reactive.r2dbc.domain.Customer;
import com.sparta.spring_7_reactive.r2dbc.repository.BeerRepository;
import com.sparta.spring_7_reactive.r2dbc.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/*
 * Author: M
 * Date: 28-Mar-26
 * Project Name: r2dbc
 * Description: beExcellent
 */
@RequiredArgsConstructor
@Component
public class BootStrapData  implements CommandLineRunner {


    private final BeerRepository beerRepository;
    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        loadBeerData();
        loadCustomerData();
        beerRepository.count().subscribe(count -> {
            System.out.println("Beer Count is: " + count);
        });
        customerRepository.count().subscribe(count -> {
            System.out.println("Customer Count is: " + count);
        });
    }

    private void loadBeerData() {
        beerRepository.count().subscribe(count -> {
            if (count == 0) {
                Beer beer1 = Beer.builder()
                        .beerName("Galaxy Cat")
                        .beerStyle("Pale Ale")
                        .upc("12356")
                        .price(new BigDecimal("12.99"))
                        .quantityOnHand(122)
                        .createdDate(LocalDateTime.now())
                        .lastModifiedDate(LocalDateTime.now())
                        .build();

                Beer beer2 = Beer.builder()
                        .beerName("Crank")
                        .beerStyle("Pale Ale")
                        .upc("12356222")
                        .price(new BigDecimal("11.99"))
                        .quantityOnHand(392)
                        .createdDate(LocalDateTime.now())
                        .lastModifiedDate(LocalDateTime.now())
                        .build();

                Beer beer3 = Beer.builder()
                        .beerName("Sunshine City")
                        .beerStyle("IPA")
                        .upc("12356")
                        .price(new BigDecimal("13.99"))
                        .quantityOnHand(144)
                        .createdDate(LocalDateTime.now())
                        .lastModifiedDate(LocalDateTime.now())
                        .build();

                // read the system time in ms
                Long startTimeBeer1 = System.nanoTime();

                beerRepository.save(beer1).subscribe(beer -> IO.println("1st beer saved total time: " + (System.nanoTime() - startTimeBeer1) / 1000000 + "ms"));
                IO.println("1 beer order to save send");
                Long startTimeBeer2 = System.nanoTime();
                beerRepository.save(beer2).subscribe(beer -> IO.println("3rd beer saved total time: " + (System.nanoTime() - startTimeBeer2) / 1000000 + "ms"));
                IO.println("2 beer order to save send");
                Long startTimeBeer3 = System.nanoTime();
                beerRepository.save(beer3).subscribe(beer -> IO.println("3rd beer saved total time: " + (System.nanoTime() - startTimeBeer3) / 1000000 + "ms"));
                IO.println("3 beer order to save send");
                IO.println("System bootstrap save proccess time: " + startTimeBeer1 / 1000000 + " ms");
                IO.println("System bootstrap save proccess time: " + startTimeBeer2 / 1000000 + " ms");
                IO.println("System bootstrap save proccess time: " + startTimeBeer3 / 1000000 + " ms");
            }
            ;
            IO.println("-----BEERS-----LOADED-------------------------------------------------------");

        });
    };
    private void loadCustomerData() {
        customerRepository.count().subscribe(count -> {
            if (count == 0) {
                Customer customer1 = Customer.builder()
                        .customerName("Martin compra TODOOOO")
                        .build();
                Customer customer2 = Customer.builder()
                        .customerName("Freya compra corazones")
                        .build();
                Customer customer3 = Customer.builder()
                        .customerName("independencia financiera compra Libertad")
                        .build();

                customerRepository.save(customer1).subscribe();
                customerRepository.save(customer2).subscribe();
                customerRepository.save(customer3).subscribe();

            };
            IO.println("customers saved ");
        });
    };
}
