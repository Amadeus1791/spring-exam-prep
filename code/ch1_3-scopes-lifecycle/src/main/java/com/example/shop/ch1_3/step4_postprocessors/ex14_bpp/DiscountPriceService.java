package com.example.shop.ch1_3.step4_postprocessors.ex14_bpp;

// Not a component: the BeanPostProcessor creates it.
public class DiscountPriceService extends PriceService {

    @Override
    public int price() {
        return 8;
    }
}
