package com.finance.service;

import com.finance.dto.RecordRequest;
import com.finance.dto.RecordResponse;
import com.finance.entity.FinancialRecord;
import com.finance.entity.User;
import com.finance.repository.FinancialRecordRepository;
import com.finance.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public FinancialRecordService(FinancialRecordRepository recordRepository,
                                  UserRepository userRepository) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
    }

    public RecordResponse create(RecordRequest request) {
        User currentUser = getCurrentUser();

        FinancialRecord record = new FinancialRecord();
        record.setAmount(request.getAmount());
        record.setType(request.getType().toUpperCase());
        record.setCategory(request.getCategory());
        record.setRecordDate(request.getRecordDate());
        record.setNotes(request.getNotes());
        record.setCreatedBy(currentUser);

        return toResponse(recordRepository.save(record));
    }

    public List<RecordResponse> getAll(String type, String category, LocalDate from, LocalDate to) {
        List<FinancialRecord> records;

        if (type != null && from != null && to != null) {
            records = recordRepository.findByTypeAndRecordDateBetween(type.toUpperCase(), from, to);
        } else if (type != null) {
            records = recordRepository.findByType(type.toUpperCase());
        } else if (category != null) {
            records = recordRepository.findByCategory(category);
        } else if (from != null && to != null) {
            records = recordRepository.findByRecordDateBetween(from, to);
        } else {
            records = recordRepository.findAll();
        }

        return records.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public RecordResponse getById(Long id) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));
        return toResponse(record);
    }

    public RecordResponse update(Long id, RecordRequest request) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));

        record.setAmount(request.getAmount());
        record.setType(request.getType().toUpperCase());
        record.setCategory(request.getCategory());
        record.setRecordDate(request.getRecordDate());
        record.setNotes(request.getNotes());
        record.setUpdatedAt(LocalDateTime.now());

        return toResponse(recordRepository.save(record));
    }

    public void delete(Long id) {
        if (!recordRepository.existsById(id)) {
            throw new RuntimeException("Record not found with id: " + id);
        }
        recordRepository.deleteById(id);
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));
    }

    private RecordResponse toResponse(FinancialRecord record) {
        RecordResponse response = new RecordResponse();
        response.setId(record.getId());
        response.setAmount(record.getAmount());
        response.setType(record.getType());
        response.setCategory(record.getCategory());
        response.setRecordDate(record.getRecordDate());
        response.setNotes(record.getNotes());
        if (record.getCreatedBy() != null) {
            response.setCreatedBy(record.getCreatedBy().getName());
        }
        return response;
    }
}