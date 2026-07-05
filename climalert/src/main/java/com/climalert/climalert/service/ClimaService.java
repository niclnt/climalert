package com.climalert.climalert.service;

import com.climalert.climalert.model.Clima;
import com.climalert.climalert.storage.ClimaStorage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;

import java.time.LocalDateTime;

@Service
public class ClimaService {

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.location}")
    private String ubicacion;

    private final ClimaStorage climaStorage;
    private final RestTemplate restTemplate;

    public ClimaService(ClimaStorage climaStorage) {
        this.climaStorage = climaStorage;
        this.restTemplate = new RestTemplate();
    }

    public void obtenerYGuardarClima(){
        //armo url completa
        String url = this.apiUrl+"$?key="+apiKey+"&q="+ubicacion;

        try{
            //hago get a la API
            JsonNode response = this.restTemplate.getForObject(url, JsonNode.class);

            if(response != null && response.has("current")){
                //saco solo lo que me interesa
                double temperatura = response.get("current").get("temp_c").asDouble();
                int humedad = response.get("current").get("humidity").asInt();

                //creo objeto Clima con datos limpios
                Clima nuevoClima = new Clima(temperatura, humedad, LocalDateTime.now());

                climaStorage.guardarClima(nuevoClima);

                System.out.println("Clima obtenido y guardado exitosamente"+ nuevoClima);
            }

        }catch(Exception excepcion){
                System.err.println("error al consultar la API WEATHER"+ excepcion.getMessage());
        }
    }










}
