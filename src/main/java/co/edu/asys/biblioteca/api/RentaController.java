package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.RentaEntity;
import co.edu.asys.biblioteca.services.RentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/renta")
public class RentaController extends CrudController<RentaEntity> {
    @Autowired
    public RentaController(RentaService service) {
        super(service);
    }
}
