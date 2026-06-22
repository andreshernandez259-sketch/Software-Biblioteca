package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.UbicacionEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.UbicacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UbicacionService extends CrudService<UbicacionEntity> {
    @Autowired
    public UbicacionService(UbicacionRepository repository) {
        super(repository);
    }
}
