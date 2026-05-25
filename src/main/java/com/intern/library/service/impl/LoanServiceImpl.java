package com.intern.library.service.impl;

import com.intern.library.dto.LoanRequest;
import com.intern.library.dto.LoanResponse;
import com.intern.library.entity.Book;
import com.intern.library.entity.Loan;
import com.intern.library.entity.User;
import com.intern.library.mapper.LoanMapper;
import com.intern.library.repository.BookRepository;
import com.intern.library.repository.LoanRepository;
import com.intern.library.repository.UserRepository;
import com.intern.library.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final LoanMapper loanMapper;

    @Override
    @Transactional
    public LoanResponse createLoan(LoanRequest request) {
        // 1. Buscar o livro
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // 2. Verificar disponibilidade
        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available for this book");
        }

        // 3. Buscar o utilizador (usa o ID 1 por enquanto, que deve existir do seed)
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 4. Criar o empréstimo
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setUser(user);
        loan.setLoanDate(Instant.now());
        loan.setDueDate(Instant.now().plus(14, ChronoUnit.DAYS)); // 14 dias para ler
        loan.setStatus("ACTIVE");

        // 5. ATUALIZAR O STOCK DO LIVRO
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        return loanMapper.toResponse(loanRepository.save(loan));
    }

    @Override
    public List<LoanResponse> getAllLoans() {
        return loanRepository.findAll().stream().map(loan -> {
            LoanResponse resp = new LoanResponse();
            resp.setId(loan.getId());
            resp.setBookTitle(loan.getBook().getTitle());
            resp.setUserEmail(loan.getUser().getEmail());
            resp.setLoanDate(loan.getLoanDate());
            resp.setReturnDate(loan.getReturnDate());
            return resp;
        }).toList();
    }
}