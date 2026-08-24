package com.coopbank.ereceipt.dto;

public class ReceiptDTO {
    // Transaction Identifiers & Metadata
    private String ftNumber;
    private String status;
    private String processingDate;
    private String transactionType;

    // Payer / Debtor Information
    private String payerName;
    private String payerAccount;
    private String debitBranch;

    // Receiver / Beneficiary Information
    private String receiverName;
    private String receiverAccount;
    private String creditBranch;

    // Financial & Amount Breakdown
    private double transferredAmount;
    private String amountInWords;

    // Commissions & Charges (from CBS)
    private double commissionAmt1; // MMT Ebirr Commission
    private double commissionAmt2; // Disaster Commission
    private double taxAmount;      // VAT Amount
    private double totalCharges;   // Total Charge Amount
    private double totalDebited;   // Total Amount Debited from Account
    private double totalCredited;  // Total Amount Credited

    // Getters and Setters
    public String getFtNumber() { return ftNumber; }
    public void setFtNumber(String ftNumber) { this.ftNumber = ftNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getProcessingDate() { return processingDate; }
    public void setProcessingDate(String processingDate) { this.processingDate = processingDate; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }

    public String getPayerName() { return payerName; }
    public void setPayerName(String payerName) { this.payerName = payerName; }

    public String getPayerAccount() { return payerAccount; }
    public void setPayerAccount(String payerAccount) { this.payerAccount = payerAccount; }

    public String getDebitBranch() { return debitBranch; }
    public void setDebitBranch(String debitBranch) { this.debitBranch = debitBranch; }

    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }

    public String getReceiverAccount() { return receiverAccount; }
    public void setReceiverAccount(String receiverAccount) { this.receiverAccount = receiverAccount; }

    public String getCreditBranch() { return creditBranch; }
    public void setCreditBranch(String creditBranch) { this.creditBranch = creditBranch; }

    public double getTransferredAmount() { return transferredAmount; }
    public void setTransferredAmount(double transferredAmount) { this.transferredAmount = transferredAmount; }

    public String getAmountInWords() { return amountInWords; }
    public void setAmountInWords(String amountInWords) { this.amountInWords = amountInWords; }

    public double getCommissionAmt1() { return commissionAmt1; }
    public void setCommissionAmt1(double commissionAmt1) { this.commissionAmt1 = commissionAmt1; }

    public double getCommissionAmt2() { return commissionAmt2; }
    public void setCommissionAmt2(double commissionAmt2) { this.commissionAmt2 = commissionAmt2; }

    public double getTaxAmount() { return taxAmount; }
    public void setTaxAmount(double taxAmount) { this.taxAmount = taxAmount; }

    public double getTotalCharges() { return totalCharges; }
    public void setTotalCharges(double totalCharges) { this.totalCharges = totalCharges; }

    public double getTotalDebited() { return totalDebited; }
    public void setTotalDebited(double totalDebited) { this.totalDebited = totalDebited; }

    public double getTotalCredited() { return totalCredited; }
    public void setTotalCredited(double totalCredited) { this.totalCredited = totalCredited; }
}