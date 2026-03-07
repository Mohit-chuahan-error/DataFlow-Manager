package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Ircontact;
import com.example.demo.Pojo.IrcontactRequest;
import com.example.demo.serviceimp.IrcontactService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.io.ByteArrayOutputStream;



@RestController
public class Excel {
	
	@Autowired
	IrcontactService service;
	
	 @GetMapping("/download")
	    public ResponseEntity<byte[]> downloadExcel() {
	        try (XSSFWorkbook workbook = new XSSFWorkbook()) {

	            Sheet sheet = workbook.createSheet("Sample Data");

	            // Sample data
	            String[][] data = {
	                    {"ID", "Name", "City"},
	                    {"1", "John", "New York"},
	                    {"2", "Emma", "London"},
	                    {"3", "Raj", "Mumbai"}
	            };

	            // Fill Excel sheet
	            for (int i = 0; i < data.length; i++) {
	                Row row = sheet.createRow(i);

	                for (int j = 0; j < data[i].length; j++) {
	                    Cell cell = row.createCell(j);
	                    cell.setCellValue(data[i][j]);
	                }
	            }

	            // Adjust columns
	            for (int i = 0; i < data[0].length; i++) {
	                sheet.autoSizeColumn(i);
	            }

	            // Convert workbook to byte array
	            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	            workbook.write(outputStream);

	            return ResponseEntity.ok()
	                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sample.xlsx")
	                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                    .body(outputStream.toByteArray());

	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	        }
	    }
	
	  @PostMapping("/saveEntry")
	    public Ircontact saveContact(@RequestBody IrcontactRequest ircontact) {
		  System.out.println("jhgg");
	        return service.save(ircontact);
	    }

	  
	  @GetMapping("/geneartepdf")
	  public String pdfgg() {
		  
		  return "nnuidcce";
		  
	  }
	  
	  
}
