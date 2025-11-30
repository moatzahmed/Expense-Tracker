package com.efinance.expenseTracker.service;

import com.efinance.expenseTracker.dto.ExpenseSearchCriteria;
import com.efinance.expenseTracker.dto.expense.ExpenseRequestDto;
import com.efinance.expenseTracker.dto.expense.ExpenseResponseDto;
import com.efinance.expenseTracker.exceptions.NotAuthorizedException;
import com.efinance.expenseTracker.exceptions.EntityNotFoundException;
import com.efinance.expenseTracker.mapper.CreateExpenseMapper;
import com.efinance.expenseTracker.mapper.ExpenseMapper;
import com.efinance.expenseTracker.model.Customer;
import com.efinance.expenseTracker.model.Expense;
import com.efinance.expenseTracker.repository.CustomerRepository;
import com.efinance.expenseTracker.repository.ExpenseRepository;
import com.efinance.expenseTracker.security.CustomUserDetails;
import com.efinance.expenseTracker.security.util.SecurityUtils;
import com.efinance.expenseTracker.specification.ExpenseSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final CustomerRepository customerRepository;
    private final CreateExpenseMapper createExpenseMapper;
    private final ExpenseMapper expenseMapper;


    public ExpenseResponseDto createExpense(ExpenseRequestDto expenseDto) {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityUtils.getCurrentUser();
        Customer customer = customerRepository.findById(userDetails.getCustomerId())
                .orElseThrow(() -> new EntityNotFoundException("The User With Id :" + userDetails.getCustomerId() + " isn't exist", "404", HttpStatus.NOT_FOUND));

        System.out.println(expenseDto.expenseDate());
        Expense expense = createExpenseMapper.toEntity(expenseDto);
        expense.setCustomer(customer);
        expenseRepository.save(expense);
        System.out.println(expense.getExpenseDate());
        return createExpenseMapper.toDto(expense);
    }

    public Page<ExpenseResponseDto> getExpenses(ExpenseSearchCriteria criteria, Pageable pageable) {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityUtils.getCurrentUser();
        if (criteria.getCustomerId() != null && !criteria.getCustomerId().equals(userDetails.getCustomerId())) {
            throw new NotAuthorizedException("You are not authorized to access this resource", "403", HttpStatus.FORBIDDEN);
        }
        criteria.setCustomerId(userDetails.getCustomerId());
        Page<Expense> expenses = expenseRepository.findAll(
                ExpenseSpecification.withCriteria(criteria),
                pageable
        );

        Page<ExpenseResponseDto> expenseDtos = expenses.map(expenseMapper::toDto);
        return expenseDtos;
    }

    public void deleteExpenses(ExpenseSearchCriteria criteria) {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityUtils.getCurrentUser();
        if (criteria.getCustomerId() != null && !criteria.getCustomerId().equals(userDetails.getCustomerId())) {
            throw new NotAuthorizedException("You are not authorized to access this resource", "403", HttpStatus.FORBIDDEN);
        }
        criteria.setCustomerId(userDetails.getCustomerId());
        List<Expense> expenses = expenseRepository.findAll(
                ExpenseSpecification.withCriteria(criteria)
        );
        expenseRepository.deleteAll(expenses);
    }

    public ExpenseResponseDto updateExpense(Long expenseId, ExpenseRequestDto expenseDto) {
        Expense expense = expenseRepository.findById(expenseId).orElseThrow(() -> new EntityNotFoundException("The Expense With Id :" + expenseId + " isn't exist", "404", HttpStatus.NOT_FOUND));
        CustomUserDetails userDetails = (CustomUserDetails) SecurityUtils.getCurrentUser();
        if (!expense.getCustomer().getId().equals(userDetails.getCustomerId())) {
            throw new NotAuthorizedException("You are not authorized to access this resource", "403", HttpStatus.FORBIDDEN);
        }
        if (expenseDto.expenseDate() != null) {
            expense.setExpenseDate(expenseDto.expenseDate());
        }
        if (expenseDto.expenseCategory() != null) {
            expense.setExpenseCategory(expenseDto.expenseCategory());
        }
        if (expense.getAmount() != null) {
            expense.setAmount(expenseDto.amount());
        }
        if (expenseDto.description() != null) {
            expense.setDescription(expenseDto.description());
        }
        expenseRepository.save(expense);
        return expenseMapper.toDto(expense);
    }

}
