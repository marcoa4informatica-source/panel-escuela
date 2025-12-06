package com.escuela.panel_escuela.service;

import com.escuela.panel_escuela.model.Profesor;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import org.springframework.stereotype.Service;
import com.lowagie.text.pdf.PdfWriter;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class ExportService {
    public byte[] exportProfesoresCsv(List<Profesor> datos) {
        StringBuilder sb = new StringBuilder("id;nombre;email;departamento\n");
        for (Profesor p : datos) {
            sb.append(p.getId()).append(";")
              .append(nullSafe(p.getNombre())).append(";")
              .append(nullSafe(p.getEmail())).append(";")
              .append(nullSafe(p.getDepartamento())).append("\n");
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }
    public byte[] exportProfesoresPdf(List<Profesor> datos) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            Document doc = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(doc, baos);
            doc.open();
            doc.add(new Paragraph("Listado de Profesores"));
            doc.add(new Paragraph(" "));
            PdfPTable table = new PdfPTable(4);
            table.addCell("ID");
            table.addCell("Nombre");
            table.addCell("Email");
            table.addCell("Departamento");
            for (Profesor p : datos) {
                table.addCell(String.valueOf(p.getId()));
                table.addCell(nullSafe(p.getNombre()));
                table.addCell(nullSafe(p.getEmail()));
                table.addCell(nullSafe(p.getDepartamento()));
            }
            doc.add(table);
            doc.close();
            return baos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error creando PDF", e);
        }
    }
    private String nullSafe(String s){ return s == null ? "" : s; }
}
