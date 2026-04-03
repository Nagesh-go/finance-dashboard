package com.finance.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class DashboardSummaryResponse {

    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal netBalance;
    private Map<String, BigDecimal> categoryTotals;
    private List<String> recentActivity;

    // Getters
    public BigDecimal getTotalIncome() { return totalIncome; }
    public BigDecimal getTotalExpenses() { return totalExpenses; }
    public BigDecimal getNetBalance() { return netBalance; }
    public Map<String, BigDecimal> getCategoryTotals() { return categoryTotals; }
    public List<String> getRecentActivity() { return recentActivity; }

    // Setters
    public void setTotalIncome(BigDecimal totalIncome) { this.totalIncome = totalIncome; }
    public void setTotalExpenses(BigDecimal totalExpenses) { this.totalExpenses = totalExpenses; }
    public void setNetBalance(BigDecimal netBalance) { this.netBalance = netBalance; }
    public void setCategoryTotals(Map<String, BigDecimal> categoryTotals) { this.categoryTotals = categoryTotals; }
    public void setRecentActivity(List<String> recentActivity) { this.recentActivity = recentActivity; }
}