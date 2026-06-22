package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.MembresiaEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.MembresiasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MembresiaService extends CrudService<MembresiaEntity> {
    @Autowired
    public MembresiaService(MembresiasRepository repository) {
        super(repository);
    }
}
