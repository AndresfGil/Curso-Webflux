package com.thymeleaf.reactivo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.thymeleaf.spring6.context.webflux.IReactiveDataDriverContextVariable;
import org.thymeleaf.spring6.context.webflux.ReactiveDataDriverContextVariable;

@Controller
public class ControladorReactivo {

    @Autowired
    private ProductoRepository productoRepository;

    @RequestMapping("/lista")
    public String listarProductos(Model model){
        IReactiveDataDriverContextVariable listaReactiva = new ReactiveDataDriverContextVariable(productoRepository.buscarTodos(), 1);
        model.addAttribute("listaProductos", listaReactiva);
        return "lista";
    };
}
