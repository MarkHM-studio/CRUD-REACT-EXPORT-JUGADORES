package pe.idat.videojuegos.service;

import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.idat.videojuegos.dto.LogroDTO;
import pe.idat.videojuegos.entity.Logro;
import pe.idat.videojuegos.repository.LogroRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LogroService {

    public final LogroRepository logroRepository;

    public LogroDTO crearLogro(LogroDTO logroDTO){
        Logro logro = new Logro();
        logro.setNombre(logroDTO.getNombre());
        logro.setDescripcion(logroDTO.getDescripcion());
        logro.setCategoria(logroDTO.getCategoria());
        logro.setPuntos(logroDTO.getPuntos());

        Logro logroGuardado = logroRepository.save(logro);
        return convertirADTO(logroGuardado);
    }

    public LogroDTO obtenerLogroPorId(Long id) {
        Logro logro = logroRepository.findById(id).orElseThrow(() -> new RuntimeException("Logro no encontrado con ID" + id));
        return convertirADTO(logro);
    }

    public List<LogroDTO> obtenerTodosLogros(){
        return logroRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    public List<LogroDTO> obtenerLogrosPorCategoria(String categoria) {
        return logroRepository.findByCategoria(categoria).stream().map(this::convertirADTO).toList();
    }
    private LogroDTO convertirADTO(Logro logro) {

        LogroDTO dto = new LogroDTO();
        dto.setId(logro.getId());
        dto.setNombre(logro.getNombre());
        dto.setDescripcion(logro.getDescripcion());
        dto.setCategoria(logro.getCategoria());
        dto.setPuntos(logro.getPuntos());
        return dto;
    }

}
