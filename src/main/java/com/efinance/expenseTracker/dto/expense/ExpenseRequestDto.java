package com.efinance.expenseTracker.dto.expense;

import java.time.LocalDate;

public record ExpenseRequestDto(String description , Double amount , ExpenseCategory expenseCategory, LocalDate expenseDate){
}
