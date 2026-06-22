package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.ReservaSalaEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.ReservaSalasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReservaSalaService extends CrudService<ReservaSalaEntity> {
    @Autowired
    public ReservaSalaService(ReservaSalasRepository repository) {
        super(repository);
    }
}
