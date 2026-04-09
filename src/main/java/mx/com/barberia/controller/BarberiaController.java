package mx.com.barberia.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/barberia")
public class BarberiaController {
    
    @GetMapping("/publico")
    public Map<String, String> publico() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Bienvenido a la Barbería - Información pública");
        response.put("horario", "Lunes a Sábado 9am - 8pm");
        return response;
    }
    
    @GetMapping("/citas")
    @PreAuthorize("hasRole('CLIENTE') or hasRole('BARBERO')")
    public Map<String, String> misCitas() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Tus citas agendadas");
        response.put("cita1", "Corte de cabello - 15/04/2025 15:00");
        response.put("cita2", "Afeitado - 20/04/2025 16:00");
        return response;
    }
    
    @PostMapping("/agendar")
    @PreAuthorize("hasRole('CLIENTE')")
    public Map<String, String> agendarCita() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Cita agendada exitosamente");
        response.put("estado", "Pendiente de confirmación");
        return response;
    }
    
    @GetMapping("/admin/reportes")
    @PreAuthorize("hasRole('BARBERO')")
    public Map<String, String> reportesAdmin() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Reportes de la barbería");
        response.put("citas_hoy", "15");
        response.put("ingresos_dia", "$350.000");
        return response;
    }
}