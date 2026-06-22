package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.PaisEntity;
import co.edu.asys.biblioteca.services.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pais")
public class PaisController extends CrudController<PaisEntity> {
    @Autowired
    public PaisController(PaisService service) {
        super(service);
    }
}
