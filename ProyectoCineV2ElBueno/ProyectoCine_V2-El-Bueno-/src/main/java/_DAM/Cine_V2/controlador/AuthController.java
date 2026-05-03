package _DAM.Cine_V2.controlador; // Ajusta el paquete si tienes otro nombre

// Ajusta estos imports si tus DTOs están en otras carpetas
import _DAM.Cine_V2.dto.LoginRequestDTO;
import _DAM.Cine_V2.dto.LoginResponseDTO;
import _DAM.Cine_V2.dto.usuario.UsuarioInputDTO;
import _DAM.Cine_V2.dto.usuario.UsuarioOutputDTO;
import _DAM.Cine_V2.servicio.UsuarioService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioService usuarioService;

    // 🔹 ENDPOINT DE REGISTRO
    // Llamamos a tu método save() y devolvemos un 201 CREATED
    @PostMapping("/register")
    public ResponseEntity<UsuarioOutputDTO> register(@RequestBody UsuarioInputDTO req) {
        UsuarioOutputDTO nuevoUsuario = usuarioService.save(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    // 🔹 ENDPOINT DE LOGIN
    // Llamamos al método login que creamos en el paso anterior y devolvemos 200 OK
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO req) {
        LoginResponseDTO respuesta = usuarioService.login(req);
        return ResponseEntity.ok(respuesta);
    }
}