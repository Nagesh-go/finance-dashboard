package com.finance.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RecordResponse {

    private Long id;
    private BigDecimal amount;
    private String type;
    private String category;
    private LocalDate recordDate;
    private String notes;
    private String createdBy;

    public Long getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public String getType() { return type; }
    public String getCategory() { return category; }
    public LocalDate getRecordDate() { return recordDate; }
    public String getNotes() { return notes; }
    public String getCreatedBy() { return createdBy; }

    public void setId(Long id) { this.id = id; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setType(String type) { this.type = type; }
    public void setCategory(String category) { this.category = category; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
}