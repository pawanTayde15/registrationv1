package com.api.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;

@Configuration
public class ConfigClass {

    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
}
