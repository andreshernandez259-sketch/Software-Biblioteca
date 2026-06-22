package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.MunicipioEntity;
import co.edu.asys.biblioteca.services.MunicipioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/municipio")
public class MunicipioController extends CrudController<MunicipioEntity> {
    @Autowired
    public MunicipioController(MunicipioService service) {
        super(service);
    }
}
