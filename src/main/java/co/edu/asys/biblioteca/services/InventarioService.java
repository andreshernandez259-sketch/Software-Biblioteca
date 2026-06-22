package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.InventarioEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventarioService extends CrudService<InventarioEntity> {
    @Autowired
    public InventarioService(InventarioRepository repository) {
        super(repository);
    }
}
