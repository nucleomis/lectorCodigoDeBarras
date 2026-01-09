package com.nucleo.lectorcodigodebarras.DTO;

public record ParsedPaymentData(
        String provider,
        String barcodeType,
        String barcodeRaw,
        String reference,
        java.time.LocalDate dueDate,
        java.math.BigDecimal amount,
        String currency
) {}
