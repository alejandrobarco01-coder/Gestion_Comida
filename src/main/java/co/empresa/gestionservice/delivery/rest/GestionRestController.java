package co.empresa.gestionservice.delivery.rest;

import jakarta.validation.Valid;
import co.empresa.gestionservice.domain.model.Gestion;
import co.empresa.gestionservice.domain.service.IGestionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/gestion-service")
public class GestionRestController {

    private IGestionService iGestionService;

    private static final String MENSAJE = "mensaje";
    private static final String COMIDA = "comida";
    private  static final String COMIDAS = "comidas";


    public GestionRestController(IGestionService iGestionService) {
        this.iGestionService = iGestionService;
    }

    @GetMapping("/comida")
    public ResponseEntity<Map<String, Object>> getcomida() {
        Map<String, Object> response = new HashMap<>();
        List<Gestion> gestions = iGestionService.findAll();
        response.put("comidas", gestions);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/comida")
    public ResponseEntity<Map<String, Object>> save(@Valid @RequestBody Gestion gestion, BindingResult result) {

        Map<String, Object> response = new HashMap<>();

        if  (result.hasErrors()) {
            response.put("error", "Error de validacion");
            response.put("errores", result.getFieldErrors());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Gestion nuevaGestion = iGestionService.save(gestion);
        response.put("mensaje", "La orden fue creada con exito");
        response.put("gestion", nuevaGestion);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/comida/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        Gestion gestion = iGestionService.findById(id);
        if (gestion != null) {
            iGestionService.delete(gestion);
            response.put("mensaje", "Comida eliminada con éxito");
            return ResponseEntity.ok(response);
        }
        response.put("error", "Comida no encontrada");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @PutMapping("/comida")
    public ResponseEntity<Map<String, Object>> update(@Valid @RequestBody Gestion gestion, BindingResult result) {
        Map<String, Object> response = new HashMap<>();

        if (result.hasErrors()) {
            response.put("error", "Error de validación");
            response.put("errores", result.getFieldErrors());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Gestion gestionActualizada = iGestionService.update(gestion);
        response.put("mensaje", "La comida fue actualizada con éxito");
        response.put(COMIDA, gestionActualizada);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/comida/page/{page}")
    public ResponseEntity<Object> index(@PathVariable Integer page) {
        Pageable pageable = PageRequest.of(page, 4);
        Page<Gestion> pageGestion = iGestionService.findAll(pageable);
        return ResponseEntity.ok(pageGestion);
    }

    @GetMapping("/comida/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        Gestion gestion = iGestionService.findById(id);

        if (gestion != null) {
            response.put("comida", gestion);
            return ResponseEntity.ok(response);
        }

        response.put("error", "Comida no encontrada");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}


