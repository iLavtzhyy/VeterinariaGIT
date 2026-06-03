package com.veterinaria.sistema.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/cookies")
public class CookieController {

    // 1. CREAR O ESTABLECER UNA COOKIE (Ej: Guardar un token o ID de sesión)
    @PostMapping("/set")
    public ResponseEntity<Map<String, String>> setCookie(HttpServletResponse response,
                                                         @RequestParam String value) {
        // Creamos la cookie con el nombre "user_session" y el valor que recibamos
        Cookie cookie = new Cookie("user_session", value);

        cookie.setHttpOnly(true);      // Súper importante por seguridad (evita ataques XSS)
        cookie.setSecure(false);       // Cambiar a 'true' si usas HTTPS en producción
        cookie.setPath("/");           // Disponible para toda la aplicación
        cookie.setMaxAge(7 * 24 * 60 * 60); // Duración de la cookie: 7 días en segundos

        // Añadimos la cookie a la respuesta HTTP
        response.addCookie(cookie);

        Map<String, String> mensaje = new HashMap<>();
        mensaje.put("status", "Cookie creada con éxito");
        mensaje.put("valor", value);
        return ResponseEntity.ok(mensaje);
    }

    // 2. LEER UNA COOKIE ESPECÍFICA
    @GetMapping("/get")
    public ResponseEntity<Map<String, String>> getCookie(@CookieValue(name = "user_session", defaultValue = "No existe la cookie") String cookieValue) {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("cookie_name", "user_session");
        respuesta.put("cookie_value", cookieValue);
        return ResponseEntity.ok(respuesta);
    }

    // 3. LEER TODAS LAS COOKIES ENVIADAS POR EL NAVEGADOR
    @GetMapping("/all")
    public ResponseEntity<Map<String, String>> getAllCookies(HttpServletRequest request) {
        Map<String, String> cookieMap = new HashMap<>();
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookieMap.put(cookie.getName(), cookie.getValue());
            }
        } else {
            cookieMap.put("mensaje", "No se encontraron cookies en la petición");
        }
        return ResponseEntity.ok(cookieMap);
    }

    // 4. ELIMINAR UNA COOKIE (Cerrar sesión)
    @DeleteMapping("/delete")
    public ResponseEntity<Map<String, String>> deleteCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie("user_session", null);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(0); // Al poner el tiempo en 0, el navegador la borra de inmediato

        response.addCookie(cookie);

        Map<String, String> mensaje = new HashMap<>();
        mensaje.put("status", "Cookie eliminada correctamente");
        return ResponseEntity.ok(mensaje);
    }
}