package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.CiudadEntity;
import co.edu.asys.biblioteca.services.CiudadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ciudad")
public class CiudadController extends CrudController<CiudadEntity> {
    @Autowired
    public CiudadController(CiudadService service) {
        super(service);
    }
}
