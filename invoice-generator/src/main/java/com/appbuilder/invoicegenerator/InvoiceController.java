package com.appbuilder.invoicegenerator;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class InvoiceController {

    private final PdfService pdfService;

    public InvoiceController(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/generate-pdf")
    public ResponseEntity<byte[]> generatePdf(@RequestBody InvoiceRequest request) {
        try {
            byte[] pdfBytes = pdfService.generatePdf(request);

            String fileName = (request.getDocumentType() != null ? request.getDocumentType().toLowerCase() : "document")
                    + "-" + (request.getDocumentNumber() != null && !request.getDocumentNumber().isEmpty() ? request.getDocumentNumber() : "001")
                    + ".pdf";

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}
