package _DAM.Cine_V2.controlador;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pruebas")
public class PruebaController {
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String holaJefe() { return "¡Hola Jefe!"; }
}