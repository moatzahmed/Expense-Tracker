package com.efinance.expenseTracker.dto;

import com.efinance.expenseTracker.dto.expense.ExpenseCategory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
public class ExpenseSearchCriteria {

    private Long customerId;
    private ExpenseCategory category;
    private Double minAmount;
    private Double maxAmount;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fromDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate toDate;
}