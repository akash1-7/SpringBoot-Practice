package com.example.AliceBakeryPractice.impl;

import com.example.AliceBakeryPractice.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawberryFrosting")
public class StrawberryFrostingImpl implements Frosting {
    @Override
    public String getFrostingType() {
        return "Strawberry Frosting";
    }
}
