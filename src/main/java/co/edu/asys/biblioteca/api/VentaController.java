package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.VentaEntity;
import co.edu.asys.biblioteca.services.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/venta")
public class VentaController extends CrudController<VentaEntity> {
    @Autowired
    public VentaController(VentaService service) {
        super(service);
    }
}
