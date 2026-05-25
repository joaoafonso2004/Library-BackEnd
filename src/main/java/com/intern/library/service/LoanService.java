package com.intern.library.service;

import com.intern.library.dto.LoanRequest;
import com.intern.library.dto.LoanResponse;
import java.util.List;

public interface LoanService {
    LoanResponse createLoan(LoanRequest request);
    List<LoanResponse> getAllLoans();
}