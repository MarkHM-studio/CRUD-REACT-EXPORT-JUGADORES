package pe.idat.videojuegos.service;

import pe.idat.videojuegos.entity.Jugador;
import pe.idat.videojuegos.repository.JugadorRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class JugadorExcelService {

    private final JugadorRepository jugadorRepository;

    public JugadorExcelService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    public ByteArrayInputStream exportarExcel() throws Exception {
        List<Jugador> jugadores = jugadorRepository.findAll();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Jugadores");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Nombre");
        header.createCell(2).setCellValue("Email");

        int rowIdx = 1;
        for (Jugador j : jugadores) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(j.getId());
            row.createCell(1).setCellValue(j.getNombre());
            row.createCell(2).setCellValue(j.getEmail());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());
    }
}