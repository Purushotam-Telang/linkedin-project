package com.purushotam.LinkedInProject.userService.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class AppConfig {
    private ModelMapper modelMapper = new ModelMapper();

    @Bean
    public ModelMapper getModelMapper() {
        return modelMapper;
    }
}
