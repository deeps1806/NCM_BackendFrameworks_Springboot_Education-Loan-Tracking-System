package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@Service
public class LoanService {

    private final LoanRepo loanRepo;

    public LoanService(LoanRepo loanRepo) {
        this.loanRepo = loanRepo;
    }

    public Loan addLoan(Loan loan) {
        return loanRepo.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepo.findAll();
    }

    public Optional<Loan> getLoanById(Long id) {
        return loanRepo.findById(id);
    }

    public Loan updateLoan(Long id, Loan updatedLoan) {
        return loanRepo.findById(id).map(l -> {
            l.setLoanAmount(updatedLoan.getLoanAmount());
            l.setInterestRate(updatedLoan.getInterestRate());
            l.setTenureMonths(updatedLoan.getTenureMonths());
            l.setStatus(updatedLoan.getStatus());
            l.setCustomer(updatedLoan.getCustomer());
            l.setLoanType(updatedLoan.getLoanType());
            return loanRepo.save(l);
        }).orElse(null);
    }

    public List<Loan> getLoansByStatus(String status) {
        return loanRepo.findByStatus(status);
    }
}
