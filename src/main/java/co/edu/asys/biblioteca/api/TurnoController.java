package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.TurnoEntity;
import co.edu.asys.biblioteca.services.TurnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/turno")
public class TurnoController extends CrudController<TurnoEntity> {
    @Autowired
    public TurnoController(TurnoService service) {
        super(service);
    }
}
