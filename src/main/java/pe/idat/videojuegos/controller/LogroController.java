package pe.idat.videojuegos.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.idat.videojuegos.dto.LogroDTO;
import pe.idat.videojuegos.service.LogroService;

import java.util.List;

@ResponseBody
@RequestMapping("/api/logros")
@RequiredArgsConstructor
public class LogroController {

    private final LogroService logroService;

    @PostMapping
    public ResponseEntity<LogroDTO> crearLogro(@Valid @RequestBody LogroDTO logroDTO) {
        LogroDTO nuevoLogro = logroService.crearLogro(logroDTO);
        return new ResponseEntity<>(nuevoLogro, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LogroDTO> btenerLogroPorId(@PathVariable Long id) {
        LogroDTO logro = logroService.obtenerLogroPorId(id);
        return ResponseEntity.ok(logro);
    }

    @GetMapping()
    public ResponseEntity<List<LogroDTO>> obtenerTodosLogros() {
        List<LogroDTO> logros = logroService.obtenerTodosLogros();
        return ResponseEntity.ok(logros);
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<LogroDTO>> obtenerLogrosPorCategoria(@PathVariable String categoria) {
        List<LogroDTO> logros = logroService.obtenerLogrosPorCategoria(categoria);
        return ResponseEntity.ok(logros);
    }
}
