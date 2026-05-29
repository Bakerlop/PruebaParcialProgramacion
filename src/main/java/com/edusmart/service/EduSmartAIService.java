package com.edusmart.service;

import org.springframework.stereotype.Service;

@Service
public class EduSmartAIService {

    public String generarPublicidad(String tema, String audiencia) {
        return "Impulsa tu futuro con un curso de " + tema + " diseñado para " + audiencia + ".";
    }
}