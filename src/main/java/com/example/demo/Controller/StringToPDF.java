package com.example.demo.Controller;

import java.io.ByteArrayOutputStream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

@RestController
public class StringToPDF {

    @GetMapping("/generate-pdf")
    public byte[] generatePdf() {

        try {

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            Document document = new Document();
            PdfWriter.getInstance(document, out);

            document.open();
            StringBuilder data=new StringBuilder();
            data.append("String need to added");
            document.add(new Paragraph(data.toString()));
            document.close();

            return out.toByteArray();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}