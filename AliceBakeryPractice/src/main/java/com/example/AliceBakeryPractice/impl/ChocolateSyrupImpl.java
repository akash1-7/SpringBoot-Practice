package com.example.AliceBakeryPractice.impl;

import com.example.AliceBakeryPractice.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "cake.syrup", havingValue = "chocolate")
public class ChocolateSyrupImpl implements Syrup {
    @Override
    public String getSyrupType() {
        return "Chocolate Syrup";
    }
}
