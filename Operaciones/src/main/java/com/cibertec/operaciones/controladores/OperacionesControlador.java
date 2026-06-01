package com.cibertec.operaciones.controladores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.cibertec.operaciones.clientes.ResultadosClienteRest;

@RestController
public class OperacionesControlador {

    private final ResultadosClienteRest resultadosCliente;

    //inyectar interface
    public OperacionesControlador(ResultadosClienteRest resultadosCliente) {
        this.resultadosCliente = resultadosCliente;
    }

    @GetMapping("/probar")
    public String probarComunicacion() {
        //llama a resultados usando Feign internamente
        return "Respuesta del otro microservicio: " + resultadosCliente.obtenerSaludo();
    }
    
    //endpoints de entrada
    
 // lee los números del navegador y llama a feign
    @GetMapping("/operacion-suma")
    public String realizarSumaEnMicroservicio(@RequestParam("a") int a, @RequestParam("b") int b) {
        int resultadoFinal = resultadosCliente.invocarSuma(a, b);
        return "El microservicio Operaciones reporta que el resultado de la suma hecho por Resultados es: " + resultadoFinal;
    }
    
    @GetMapping("/operacion-resta")
    public String realizarRestaEnMicroservicio(@RequestParam("a") int a, @RequestParam("b") int b) {
        int resultadoFinal = resultadosCliente.invocarResta(a, b);
        return "Resultado de la resta hecho por Resultados es: " + resultadoFinal;
    }

    @GetMapping("/operacion-multiplicar")
    public String realizarMultiplicacionEnMicroservicio(@RequestParam("a") int a, @RequestParam("b") int b) {
        int resultadoFinal = resultadosCliente.invocarMultiplicacion(a, b);
        return "Resultado de la multiplicación hecho por Resultados es: " + resultadoFinal;
    }

    @GetMapping("/operacion-dividir")
    public String realizarDivisionEnMicroservicio(@RequestParam("a") double a, @RequestParam("b") double b) {
        if (b == 0) {
            return "Error: No se puede dividir entre cero.";
        }
        double resultadoFinal = resultadosCliente.invocarDivision(a, b);
        return "Resultado de la división hecho por Resultados es: " + resultadoFinal;
    }
}

