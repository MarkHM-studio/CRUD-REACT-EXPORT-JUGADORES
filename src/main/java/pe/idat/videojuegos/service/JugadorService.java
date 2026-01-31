package pe.idat.videojuegos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.idat.videojuegos.dto.JugadorDTO;
import pe.idat.videojuegos.entity.Jugador;
import pe.idat.videojuegos.repository.JugadorRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    public List<JugadorDTO> obtenerTodosJugadores() {
        return jugadorRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public JugadorDTO obtenerJugadorPorId(Long id) {
        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
        return convertirADTO(jugador);
    }

    public JugadorDTO crearJugador(JugadorDTO dto) {
        if (jugadorRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        Jugador jugador = new Jugador();
        jugador.setNombre(dto.getNombre());
        jugador.setEmail(dto.getEmail());
        jugador.setFechaRegistro(LocalDateTime.now());

        return convertirADTO(jugadorRepository.save(jugador));
    }

    public JugadorDTO actualizarJugador(Long id, JugadorDTO dto) {
        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        jugador.setNombre(dto.getNombre());
        jugador.setEmail(dto.getEmail());

        return convertirADTO(jugadorRepository.save(jugador));
    }

    public void eliminarJugador(Long id) {
        if (!jugadorRepository.existsById(id)) {
            throw new RuntimeException("Jugador no encontrado");
        }
        jugadorRepository.deleteById(id);
    }

    private JugadorDTO convertirADTO(Jugador jugador) {
        JugadorDTO dto = new JugadorDTO();
        dto.setId(jugador.getId());
        dto.setNombre(jugador.getNombre());
        dto.setEmail(jugador.getEmail());
        dto.setFechaRegistro(jugador.getFechaRegistro());
        return dto;
    }
}
