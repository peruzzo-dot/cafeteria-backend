package com.example.demo.controller;

import com.example.demo.model.Pedido;
import com.example.demo.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin(origins = "*") // Isso permite que seu HTML fale com o Java
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @GetMapping
    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    @PostMapping
    public Pedido salvarPedido(@RequestBody Pedido pedido) {
        return repository.save(pedido);
    }
}
