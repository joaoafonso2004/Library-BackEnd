package com.intern.library.dto;

import lombok.Data;
import java.time.Instant;

@Data
public class LoanResponse {
    private Long id;
    private String bookTitle;
    private String userEmail;
    private Instant loanDate;
    private Instant returnDate;
}