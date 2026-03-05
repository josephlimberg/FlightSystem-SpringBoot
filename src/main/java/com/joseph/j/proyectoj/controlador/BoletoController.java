package com.joseph.j.proyectoj.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.joseph.j.proyectoj.modelo.Boleto;
import com.joseph.j.proyectoj.service.BoletoService;

@Controller
public class BoletoController {

    @Autowired
    private BoletoService service;

    // MENU PRINCIPAL
    @GetMapping("/menu")
    public String menu(){
        return "menu";
    }

    // FORMULARIO PARA REGISTRAR BOLETO
    @GetMapping("/registrar")
    public String formulario(Model model){
        model.addAttribute("boleto", new Boleto());
        return "registrar";
    }

    // GUARDAR BOLETO
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Boleto boleto, Model model){
        service.guardar(boleto);
        model.addAttribute("mensaje", "Boleto guardado correctamente");
        return "mensaje";
    }

    // FORMULARIO PARA BUSCAR
    @GetMapping("/buscar")
    public String buscarForm(){
        return "buscar";
    }

    // BUSCAR BOLETO
    @PostMapping("/buscar")
    public String buscar(@RequestParam String cod, Model model){
        Boleto b = service.buscar(cod);

        if(b != null){
            model.addAttribute("boleto", b);
            return "resultado";
        }else{
            model.addAttribute("mensaje", "Boleto no encontrado");
            return "mensaje";
        }
    }

}