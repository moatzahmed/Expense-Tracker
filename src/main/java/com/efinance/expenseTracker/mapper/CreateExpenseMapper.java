package com.efinance.expenseTracker.mapper;

import com.efinance.expenseTracker.dto.expense.ExpenseRequestDto;
import com.efinance.expenseTracker.dto.expense.ExpenseResponseDto;
import com.efinance.expenseTracker.model.Expense;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CreateExpenseMapper {
    ExpenseResponseDto toDto(Expense expense);

    Expense toEntity(ExpenseRequestDto expenseDto);
}
