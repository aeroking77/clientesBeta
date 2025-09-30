package com.mx.Clientes.service;

import org.springframework.stereotype.Service;

import com.mx.Clientes.dao.ClienteDao;

@Service
public class ClienteService {
    ClienteDao dao;
    
    public ClienteService(ClienteDao clienteDao) {
        dao = clienteDao;
    }
}
