package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.ReseñaEntity;
import co.edu.asys.biblioteca.services.ResenaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resena")
public class ResenaController extends CrudController<ReseñaEntity> {
    @Autowired
    public ResenaController(ResenaService service) {
        super(service);
    }
}
