package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.UbicacionEntity;
import co.edu.asys.biblioteca.services.UbicacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ubicacion")
public class UbicacionController extends CrudController<UbicacionEntity> {
    @Autowired
    public UbicacionController(UbicacionService service) {
        super(service);
    }
}
