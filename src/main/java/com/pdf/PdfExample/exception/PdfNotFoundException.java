package com.pdf.PdfExample.exception;

public class PdfNotFoundException extends RuntimeException{

    public PdfNotFoundException(String message)
    {
        super(message);
    }
}
