package com.cibertec.resultados.controladores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResultadosControlador {

    @GetMapping("/saludo")
    public String enviarSaludo() {
        return "¡Hola desde el Microservicio Resultados en el puerto 9001!";
    }

    //sumar
    @GetMapping("/sumar")
    public int hacerSuma(@RequestParam("num1") int num1, @RequestParam("num2") int num2) {
        return num1 + num2;
    }
    //resta
    @GetMapping("/restar")
    public int hacerResta(@RequestParam("num1") int num1, @RequestParam("num2") int num2) {
    	return num1-num2;
    }
    //multiplicacion
    @GetMapping("/multiplicar")
    public int hacerMultiplicacion(@RequestParam("num1") int num1,@RequestParam("num2") int num2) {
    	return num1*num2;
    }
    //dividir
    @GetMapping("/dividir")
    public double hacerDivision(@RequestParam("num1")double num1,@RequestParam("num2") double num2) {
    	return num1/num2;
    }
    
}
