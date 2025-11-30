package com.efinance.expenseTracker.specification;

import com.efinance.expenseTracker.dto.ExpenseSearchCriteria;
import com.efinance.expenseTracker.model.Expense;
import org.springframework.data.jpa.domain.Specification;

public class ExpenseSpecification {

    public static Specification<Expense> withCriteria(ExpenseSearchCriteria criteria) {
        return Specification.allOf(withCustomerId(criteria.getCustomerId())
                .and(withCategory(criteria.getCategory()))
                .and(withMinAmount(criteria.getMinAmount()))
                .and(withMaxAmount(criteria.getMaxAmount()))
                .and(withFromDate(criteria.getFromDate()))
                .and(withToDate(criteria.getToDate())));
    }


    private static Specification<Expense> withCustomerId(Long customerId) {
        return (root, query, cb) -> {
            if (customerId == null) return null;
            return cb.equal(root.get("customer").get("id"), customerId);
        };
    }

    private static Specification<Expense> withCategory(com.efinance.expenseTracker.dto.expense.ExpenseCategory category) {
        return (root, query, cb) -> {
            if (category == null) return null;
            return cb.equal(root.get("expenseCategory"), category);
        };
    }

    private static Specification<Expense> withMinAmount(Double minAmount) {
        return (root, query, cb) -> {
            if (minAmount == null) return null;
            return cb.greaterThanOrEqualTo(root.get("amount"), minAmount);
        };
    }

    private static Specification<Expense> withMaxAmount(Double maxAmount) {
        return (root, query, cb) -> {
            if (maxAmount == null) return null;
            return cb.lessThanOrEqualTo(root.get("amount"), maxAmount);
        };
    }

    private static Specification<Expense> withFromDate(java.time.LocalDate fromDate) {
        return (root, query, cb) -> {
            if (fromDate == null) return null;
            return cb.greaterThanOrEqualTo(root.get("expenseDate"), fromDate);
        };
    }

    private static Specification<Expense> withToDate(java.time.LocalDate toDate) {
        return (root, query, cb) -> {
            if (toDate == null) return null;
            return null;
        };
    }

}
