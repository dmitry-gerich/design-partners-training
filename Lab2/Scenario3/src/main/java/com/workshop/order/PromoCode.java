package com.workshop.order;

public class PromoCode {

    private final String code;
    private final int discountPercent;
    private final boolean active;

    public PromoCode(String code, int discountPercent, boolean active) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.active = active;
    }

    public String getCode() {
        return code;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public boolean isActive() {
        return active;
    }
}
