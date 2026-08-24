package com.coopbank.ereceipt.service;

import com.coopbank.ereceipt.dto.ReceiptDTO;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.ByteArrayOutputStream;

@Service
public class ReceiptService {

    @Autowired
    private TemplateEngine templateEngine;

    // Simulated CBS Lookup Method
    public ReceiptDTO fetchFtDetailsFromCBS(String ftNumber) {
        // In production, replace this with your actual SOAP client call to the CBS
        if ("FT26225HW2LQ".equals(ftNumber)) {
            ReceiptDTO dto = new ReceiptDTO();
            dto.setFtNumber("FT/26233/Z5W66");
            dto.setStatus("COMPLETED");
            dto.setProcessingDate("21 AUG 2026");
            dto.setTransactionType("Account Transfer Ebirr (ACEB)");

            dto.setPayerName("Hawi Kebede Gemeda");
            dto.setPayerAccount("10********157");
            dto.setDebitBranch("Finfine Branch (ET-001-0222)");

            dto.setReceiverName("Ephrem Daniel Asefa");
            dto.setReceiverAccount("10********078");
            dto.setCreditBranch("Fiche Branch (ET-001-0080)");

            dto.setTransferredAmount(10000.00);
            dto.setAmountInWords("Ten Thousand Birr Only");
            dto.setCommissionAmt1(2.50); // MMT Ebirr
            dto.setCommissionAmt2(0.13); // Disaster Commission
            dto.setTaxAmount(0.38);      // VAT 15%
            dto.setTotalCharges(3.01);   // Total Charges + Tax
            dto.setTotalDebited(10003.01);
            dto.setTotalCredited(10000.00);
            return  dto;
        }
        // If not found, return null to trigger the "FT Not Found" error
        return null; 
    }

//    public byte[] generateReceiptPdf(ReceiptDTO receipt) throws Exception {
//        // Context for Thymeleaf template variables
//        Context context = new Context();
//        context.setVariable("receipt", receipt);
//
//        // Process the HTML template (src/main/resources/templates/coop-receipt.html)
//        String htmlContent = templateEngine.process("coop-receipt", context);
//
//        // Convert HTML to PDF using OpenHTMLToPDF
//        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
//        PdfRendererBuilder builder = new PdfRendererBuilder();
//        builder.withHtmlContent(htmlContent, new ClassPathResource("templates/").getURL().toString());
//        builder.toStream(outputStream);
//        builder.run();
//
//        return outputStream.toByteArray();
//    }
    public String renderHtmlView(ReceiptDTO receipt, boolean isPdf) {
        Context context = new Context();
        context.setVariable("receipt", receipt);
        context.setVariable("isPdf", isPdf); // Controls whether the download button appears
        return templateEngine.process("coop-receipt", context);
    }

    public byte[] generateReceiptPdf(ReceiptDTO receipt) throws Exception {
        String htmlContent = renderHtmlView(receipt, true); // true means hide button in PDF

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfRendererBuilder builder = new PdfRendererBuilder();
        builder.withHtmlContent(htmlContent, new ClassPathResource("templates/").getURL().toString());
        builder.toStream(outputStream);
        builder.run();

        return outputStream.toByteArray();
    }
}