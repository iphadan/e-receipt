package com.coopbank.ereceipt.controller;

import com.coopbank.ereceipt.dto.ReceiptDTO;
import com.coopbank.ereceipt.service.ReceiptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // <-- Make sure this import is present!
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/api/receipts")
public class ReceiptController {

    @Autowired
    private ReceiptService receiptService;

    // 1. Inquiry Endpoint: Renders the HTML view with transaction details
    @GetMapping("/inquiry")
    public String inquireFt(@RequestParam String ftNumber, Model model) {
        ReceiptDTO receipt = receiptService.fetchFtDetailsFromCBS(ftNumber);

        if (receipt == null) {
            return "error-not-found";
        }

        model.addAttribute("receipt", receipt);
        model.addAttribute("isPdf", false); // Show the download button on the web page
        return "coop-receipt"; // Uses the exact same template!
    }

    // 2. Download Endpoint: Streams the PDF file when clicked
    @GetMapping("/download")
    public ResponseEntity<?> downloadReceiptPdf(@RequestParam String ftNumber) {
        try {
            ReceiptDTO receipt = receiptService.fetchFtDetailsFromCBS(ftNumber);
            if (receipt == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: FT Not Found.");
            }

            byte[] pdfBytes = receiptService.generateReceiptPdf(receipt);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "Coopbank-Receipt-" + ftNumber + ".pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
}