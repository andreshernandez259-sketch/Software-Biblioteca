package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.SalaEntity;
import co.edu.asys.biblioteca.services.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sala")
public class SalaController extends CrudController<SalaEntity> {
    @Autowired
    public SalaController(SalaService service) {
        super(service);
    }
}
