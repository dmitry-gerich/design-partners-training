package com.workshop.order;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PromoCodeStore {

    private final List<PromoCode> promoCodes = List.of(
            new PromoCode("SAVE10", 10, true),
            new PromoCode("SAVE20", 20, true),
            new PromoCode("HALFOFF", 50, true),
            new PromoCode("EXPIRED15", 15, false),
            new PromoCode("WELCOME5", 5, true)
    );

    public Optional<PromoCode> findByCode(String code) {
        return promoCodes.stream()
                .filter(promo -> promo.getCode().equalsIgnoreCase(code))
                .findFirst();
    }
}
