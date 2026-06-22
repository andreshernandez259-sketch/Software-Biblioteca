package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.ExtraviadoEntity;
import co.edu.asys.biblioteca.services.ExtraviadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/extraviado")
public class ExtraviadoController extends CrudController<ExtraviadoEntity> {
    @Autowired
    public ExtraviadoController(ExtraviadoService service) {
        super(service);
    }
}
