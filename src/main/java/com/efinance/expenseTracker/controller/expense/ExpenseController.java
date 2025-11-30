package com.efinance.expenseTracker.controller.expense;

import com.efinance.expenseTracker.dto.ExpenseSearchCriteria;
import com.efinance.expenseTracker.dto.expense.ExpenseRequestDto;
import com.efinance.expenseTracker.dto.expense.ExpenseCategory;
import com.efinance.expenseTracker.dto.expense.ExpenseResponseDto;
import com.efinance.expenseTracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @PostMapping()
    public ResponseEntity<?> createExpense(@RequestBody ExpenseRequestDto expenseRequestDto) {
        return ResponseEntity.ok(expenseService.createExpense(expenseRequestDto));
    }

    @DeleteMapping()
    public ResponseEntity<?> deleteExpenses(
            @RequestParam(required = false) ExpenseCategory category,
            @RequestParam(required = false) Double minAmount,
            @RequestParam(required = false) Double maxAmount,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @PageableDefault(size = 20) Pageable pageable
    ) {
        ExpenseSearchCriteria criteria = new ExpenseSearchCriteria(
                null,
                category,
                minAmount,
                maxAmount,
                fromDate,
                toDate
        );

        expenseService.deleteExpenses(criteria);
        return ResponseEntity.ok().build();
    }


    @GetMapping
    public Page<ExpenseResponseDto> getExpenses(
            @RequestParam(required = false) ExpenseCategory category,
            @RequestParam(required = false) Double minAmount,
            @RequestParam(required = false) Double maxAmount,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @PageableDefault(size = 20) Pageable pageable
    ) {
        ExpenseSearchCriteria criteria = new ExpenseSearchCriteria(
                null,
                category,
                minAmount,
                maxAmount,
                fromDate,
                toDate
        );

        return expenseService.getExpenses(criteria, pageable);
    }

    @PutMapping("/{expenseId}")
    public ResponseEntity<?> updateExpense(@PathVariable Long expenseId, @RequestBody @Valid ExpenseRequestDto expenseRequestDto) {
        return ResponseEntity.ok(expenseService.updateExpense(expenseId, expenseRequestDto));
    }
}
