package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.MembresiaEntity;
import co.edu.asys.biblioteca.services.MembresiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/membresia")
public class MembresiaController extends CrudController<MembresiaEntity> {
    @Autowired
    public MembresiaController(MembresiaService service) {
        super(service);
    }
}
