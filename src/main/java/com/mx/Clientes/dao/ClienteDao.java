package com.mx.Clientes.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Clientes.entidad.Cliente;
import java.util.List;


public interface ClienteDao extends JpaRepository<Cliente, String>{
    List<Cliente> findByIdBanco(int idBanco);
}
