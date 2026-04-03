package com.finance.service;

import com.finance.dto.DashboardSummaryResponse;
import com.finance.entity.FinancialRecord;
import com.finance.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class DashboardService {

    private final FinancialRecordRepository recordRepository;

    public DashboardService(FinancialRecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    public DashboardSummaryResponse getSummary() {

        // Fetch all records once
        List<FinancialRecord> allRecords = recordRepository.findAll();

        BigDecimal totalIncome   = BigDecimal.ZERO;
        BigDecimal totalExpenses = BigDecimal.ZERO;
        Map<String, BigDecimal> categoryTotals = new LinkedHashMap<>();
        List<String> recentActivity = new ArrayList<>();

        // Compute totals by looping — no casting issues
        for (FinancialRecord r : allRecords) {
            if ("INCOME".equals(r.getType())) {
                totalIncome = totalIncome.add(r.getAmount());
            } else if ("EXPENSE".equals(r.getType())) {
                totalExpenses = totalExpenses.add(r.getAmount());
            }

            // Category totals
            String category = r.getCategory();
            categoryTotals.put(
                category,
                categoryTotals.getOrDefault(category, BigDecimal.ZERO).add(r.getAmount())
            );
        }

        BigDecimal netBalance = totalIncome.subtract(totalExpenses);

        // Recent 10 records
        List<FinancialRecord> recent = recordRepository.findTop10ByOrderByCreatedAtDesc();
        for (FinancialRecord r : recent) {
            recentActivity.add(r.getCategory() + " (" + r.getType() + "): " + r.getAmount());
        }

        DashboardSummaryResponse summary = new DashboardSummaryResponse();
        summary.setTotalIncome(totalIncome);
        summary.setTotalExpenses(totalExpenses);
        summary.setNetBalance(netBalance);
        summary.setCategoryTotals(categoryTotals);
        summary.setRecentActivity(recentActivity);

        return summary;
    }

    public Map<String, Object> getMonthlyTrends(int year) {

        List<FinancialRecord> allRecords = recordRepository.findAll();
        Map<String, BigDecimal> result = new LinkedHashMap<>();

        for (FinancialRecord r : allRecords) {
            if (r.getRecordDate().getYear() != year) continue;

            int month   = r.getRecordDate().getMonthValue();
            String type = r.getType();
            String key  = "Month-" + month + "-" + type;

            result.put(key, result.getOrDefault(key, BigDecimal.ZERO).add(r.getAmount()));
        }

        // Sort by month number so Month-1 comes before Month-2
        Map<String, Object> sorted = new LinkedHashMap<>();
        result.entrySet().stream()
            .sorted(Comparator.comparingInt(e -> {
                String[] parts = e.getKey().split("-");
                return Integer.parseInt(parts[1]);
            }))
            .forEach(e -> sorted.put(e.getKey(), e.getValue()));

        return sorted;
    }
}