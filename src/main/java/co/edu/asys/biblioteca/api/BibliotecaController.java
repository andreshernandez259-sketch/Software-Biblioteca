package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.BibliotecaEntity;
import co.edu.asys.biblioteca.services.BibliotecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/biblioteca")
public class BibliotecaController extends CrudController<BibliotecaEntity> {
    @Autowired
    public BibliotecaController(BibliotecaService service) {
        super(service);
    }
}
