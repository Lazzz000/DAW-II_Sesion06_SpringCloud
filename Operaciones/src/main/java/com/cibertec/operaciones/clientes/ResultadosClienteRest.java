package com.cibertec.operaciones.clientes;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "resultados")
public interface ResultadosClienteRest {

    @GetMapping("/saludo") 
    public String obtenerSaludo();
    
 // envía 'a' y 'b' al microservicio Resultados
    //sumar
    @GetMapping("/sumar")
    public int invocarSuma(@RequestParam("num1") int num1, @RequestParam("num2") int num2);
    
    //restar
    @GetMapping("/restar")
    public int invocarResta(@RequestParam("num1") int num1, @RequestParam("num2") int num2);
    
    //multiplicar
    @GetMapping("/multiplicar")
    public int invocarMultiplicacion(@RequestParam("num1") int num1, @RequestParam("num2") int num2);
    
    //dividir
    @GetMapping("/dividir")
    public double invocarDivision(@RequestParam("num1") double num1, @RequestParam("num2") double num2);
}


