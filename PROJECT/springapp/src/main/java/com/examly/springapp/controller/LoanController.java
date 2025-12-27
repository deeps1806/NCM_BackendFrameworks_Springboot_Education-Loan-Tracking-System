package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Loan;
import com.examly.springapp.service.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {
        return new ResponseEntity<>(service.addLoan(loan), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans() {
        return ResponseEntity.ok(service.getAllLoans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {
        return service.getLoanById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(@PathVariable Long id, @RequestBody Loan loan) {
        Loan result = service.updateLoan(id, loan);
        if (result == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<String> getLoansByStatus(@PathVariable String status) {
        List<Loan> loans = service.getLoansByStatus(status);
        if (loans.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No loans found with status: " + status);
        }
        return ResponseEntity.ok(toJsonArray(loans));
    }

    private String toJsonArray(List<Loan> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(",");
            Loan l = list.get(i);
            sb.append(String.format(
                "{\"loanId\":%d,\"loanAmount\":%.1f,\"interestRate\":%.1f,\"tenureMonths\":%d,\"status\":\"%s\",\"customer\":{\"customerId\":%d},\"loanType\":{\"loanTypeId\":%d}}",
                l.getLoanId(), l.getLoanAmount(), l.getInterestRate(), l.getTenureMonths(), l.getStatus(),
                l.getCustomer().getCustomerId(), l.getLoanType().getLoanTypeId()));
        }
        sb.append("]");
        return sb.toString();
    }
}
