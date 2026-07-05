package com.climalert.climalert.scheduler;

import com.climalert.climalert.model.Clima;
import com.climalert.climalert.service.ClimaService;
import com.climalert.climalert.service.EmailService;
import com.climalert.climalert.storage.ClimaStorage;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaScheduler {

    private final ClimaService climaService;
    private final ClimaStorage climaStorage;
    private final EmailService emailService;

    // limites que pide la consigna
    private static final double UMBRAL_TEMP = 35.0;
    private static final int UMBRAL_HUMEDAD = 60;

    public ClimaScheduler(ClimaService climaService, ClimaStorage climaStorage, EmailService emailService) {
        this.climaService = climaService;
        this.climaStorage = climaStorage;
        this.emailService = emailService;
    }

    //5 minutos
    @Scheduled(fixedRate = 300000)
    //@Scheduled(fixedRate = 20000)
    public void tareaActualizarClima() {
        System.out.println(" [SCHEDULER 5min] Ejecutando consulta a WeatherAPI...");
        climaService.obtenerYGuardarClima();
    }
    // 1 minuto
    @Scheduled(fixedRate = 60000)
    //@Scheduled(fixedRate = 10000)
    public void tareaAnalizarAlertas() {
        System.out.println(" [SCHEDULER 1min] Analizando última información del clima...");

        Clima ultimoClima = climaStorage.obtenerUltimoClima();

        if (ultimoClima != null) {

            boolean calorExtremo = ultimoClima.getTemperatura() > UMBRAL_TEMP;
            boolean muchaHumedad = ultimoClima.getHumedad() > UMBRAL_HUMEDAD;

            if (calorExtremo && muchaHumedad) {
                System.out.println("ALERTA: Condiciones críticas detectadas (Temp > 35 y Humedad > 60%).");

                emailService.enviarAlertaClimatica(ultimoClima);
            } else {
                System.out.println(" El clima se encuentra dentro de los parametros normales.");
            }
        } else {
            System.out.println(" Todavia no hay datos climaticos registrados para analizar.");
        }
    }
}