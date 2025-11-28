package com.example.AliceBakeryPractice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AliceBakeryPracticeApplication implements CommandLineRunner {


    final CakeBaker cakeBaker;

    public AliceBakeryPracticeApplication(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }

	public static void main(String[] args) {
		SpringApplication.run(AliceBakeryPracticeApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }

}
