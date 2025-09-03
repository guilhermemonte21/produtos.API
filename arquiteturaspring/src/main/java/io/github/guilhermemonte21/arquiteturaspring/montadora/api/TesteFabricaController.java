package io.github.guilhermemonte21.arquiteturaspring.montadora.api;

import io.github.guilhermemonte21.arquiteturaspring.montadora.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/carros")
public class TesteFabricaController {
    @Autowired
    @Qualifier("Eletrico")
    private Motor Motor;

    @PostMapping
    public CarroStatus LigarCarro(@RequestBody Chave chave){
        var Carro = new HondaHRV(Motor);
        return Carro.darIgnição(chave);
    }
}
