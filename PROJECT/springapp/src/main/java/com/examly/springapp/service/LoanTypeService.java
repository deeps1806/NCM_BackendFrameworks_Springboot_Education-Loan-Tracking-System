package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@Service
public class LoanTypeService {

    private final LoanTypeRepo loanTypeRepo;

    public LoanTypeService(LoanTypeRepo loanTypeRepo) {
        this.loanTypeRepo = loanTypeRepo;
    }

    public LoanType addLoanType(LoanType loanType) {
        return loanTypeRepo.save(loanType);
    }

    public List<LoanType> getAllLoanTypes() {
        return loanTypeRepo.findAll();
    }

    public Optional<LoanType> getLoanTypeById(Long id) {
        return loanTypeRepo.findById(id);
    }

    public LoanType updateLoanType(Long id, LoanType updatedLoanType) {
        return loanTypeRepo.findById(id).map(l -> {
            l.setTypeName(updatedLoanType.getTypeName());
            l.setDescription(updatedLoanType.getDescription());
            l.setInterestRate(updatedLoanType.getInterestRate());
            return loanTypeRepo.save(l);
        }).orElse(null);
    }
}
