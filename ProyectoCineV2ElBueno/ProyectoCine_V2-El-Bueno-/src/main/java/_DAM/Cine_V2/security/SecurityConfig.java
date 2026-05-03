package _DAM.Cine_V2.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // 🔥 Esto permite usar @PreAuthorize en tus controladores más tarde
@RequiredArgsConstructor
public class SecurityConfig {

    // Inyectamos el filtro que creamos en el paso anterior
    private final JwtAuthenticationFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desactivamos CSRF para APIs REST

                // 1. 🛡️ CONFIGURAMOS LA SESIÓN COMO "STATELESS"
                // No queremos que el servidor guarde sesiones, queremos que cada petición traiga su token
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        // 🔓 Rutas de autenticación abiertas para todos
                        .requestMatchers("/auth/**").permitAll()

                        // 🔒 El resto de la aplicación requiere estar logueado (tener token válido)
                        .anyRequest().authenticated()
                )

                // 2. 👮 ENCHUFAMOS NUESTRO FILTRO
                // Le decimos a Spring: "Antes de intentar hacer el login clásico, pasa por mi filtro de JWT"
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}