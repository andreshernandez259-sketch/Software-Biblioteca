package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.RolEntity;
import co.edu.asys.biblioteca.services.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rol")
public class RolController extends CrudController<RolEntity> {
    @Autowired
    public RolController(RolService service) {
        super(service);
    }
}
