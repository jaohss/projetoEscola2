package com.example.projetoescola.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.projetoescola.models.Informacao;

@Configuration
public class ConfiguracaoApp {
    @Bean
    public Informacao informacao(){
        return new Informacao("Sistema de Gerenciamento Escolar", 1, "Rafael Moreno");
    }

    @Bean
    public float valorBonus(){
        return 200F;
    }

    @Bean
    public float valorDesconto(){
        return 50F;
    }



}
