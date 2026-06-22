package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.InventarioEntity;
import co.edu.asys.biblioteca.services.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventario")
public class InventarioController extends CrudController<InventarioEntity> {
    @Autowired
    public InventarioController(InventarioService service) {
        super(service);
    }
}
