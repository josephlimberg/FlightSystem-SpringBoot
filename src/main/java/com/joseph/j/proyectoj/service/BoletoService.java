package com.joseph.j.proyectoj.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joseph.j.proyectoj.modelo.Boleto;
import com.joseph.j.proyectoj.repository.BoletoRepository;

@Service
public class BoletoService {

    @Autowired
    private BoletoRepository repo;

    public void guardar(Boleto b){
        repo.save(b);
    }

    public Boleto buscar(String cod){
        Optional<Boleto> b = repo.findById(cod);
        return b.orElse(null);
    }
}