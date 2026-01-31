package pe.idat.videojuegos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.idat.videojuegos.dto.JugadorDTO;
import pe.idat.videojuegos.service.JugadorExcelService;
import pe.idat.videojuegos.service.JugadorService;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
@RequiredArgsConstructor
public class JugadorController {

    private final JugadorService jugadorService;

    @GetMapping
    public ResponseEntity<List<JugadorDTO>> obtenerTodos() {
        return ResponseEntity.ok(jugadorService.obtenerTodosJugadores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JugadorDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(jugadorService.obtenerJugadorPorId(id));
    }

    @PostMapping
    public ResponseEntity<JugadorDTO> crear(@RequestBody JugadorDTO dto) {
        return ResponseEntity.ok(jugadorService.crearJugador(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JugadorDTO> actualizar(
            @PathVariable Long id,
            @RequestBody JugadorDTO dto
    ) {
        return ResponseEntity.ok(jugadorService.actualizarJugador(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        jugadorService.eliminarJugador(id);
        return ResponseEntity.noContent().build();
    }

    private final JugadorExcelService jugadorExcelService;

    @GetMapping("/export/excel")
    public ResponseEntity<InputStreamResource> exportarExcel() throws Exception {

        ByteArrayInputStream stream = jugadorExcelService.exportarExcel();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=jugadores.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(stream));
    }

}
