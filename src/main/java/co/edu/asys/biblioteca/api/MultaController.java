package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.MultaEntity;
import co.edu.asys.biblioteca.services.MultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/multa")
public class MultaController extends CrudController<MultaEntity> {
    @Autowired
    public MultaController(MultaService service) {
        super(service);
    }
}
