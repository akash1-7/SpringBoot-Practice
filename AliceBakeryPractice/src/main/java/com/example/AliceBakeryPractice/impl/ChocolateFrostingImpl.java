package com.example.AliceBakeryPractice.impl;

import com.example.AliceBakeryPractice.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("chocolateFrosting")
public class ChocolateFrostingImpl implements Frosting {
    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";
    }
}
