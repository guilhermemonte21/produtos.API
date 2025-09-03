package io.github.guilhermemonte21.arquiteturaspring.montadora.configuration;


import io.github.guilhermemonte21.arquiteturaspring.montadora.Motor;
import io.github.guilhermemonte21.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MontadoraConfiguration {

    @Bean(name = "Aspirado")
    public Motor motor(){
        var Motor = new Motor();
        Motor.setCavalos(120);
        Motor.setCilindros(2);
        Motor.setLitragem(100.5);
        Motor.setModelo("XPTO-0");
        Motor.setTipo(TipoMotor.Aspirado);
        return Motor;
    }
    @Bean(name = "Eletrico")
    public Motor motorEletrico(){
        var Motor = new Motor();
        Motor.setCavalos(100);
        Motor.setCilindros(3);
        Motor.setLitragem(80.5);
        Motor.setModelo("Eletrical");
        Motor.setTipo(TipoMotor.Eletrico);
        return Motor;
    }
}
