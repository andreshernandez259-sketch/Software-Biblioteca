package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.ExtraviadoEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.ExtraviadosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExtraviadoService extends CrudService<ExtraviadoEntity> {
    @Autowired
    public ExtraviadoService(ExtraviadosRepository repository) {
        super(repository);
    }
}
