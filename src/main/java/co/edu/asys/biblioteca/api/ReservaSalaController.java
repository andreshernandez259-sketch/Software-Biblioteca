package co.edu.asys.biblioteca.api;

import co.edu.asys.biblioteca.persistecia.entidades.ReservaSalaEntity;
import co.edu.asys.biblioteca.services.ReservaSalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reserva-sala")
public class ReservaSalaController extends CrudController<ReservaSalaEntity> {
    @Autowired
    public ReservaSalaController(ReservaSalaService service) {
        super(service);
    }
}
