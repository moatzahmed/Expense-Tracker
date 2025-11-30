package com.efinance.expenseTracker.dto.expense;

import java.time.LocalDate;

public record ExpenseResponseDto(Long id, String description, Double amount, ExpenseCategory expenseCategory, LocalDate expenseDate) {
}
