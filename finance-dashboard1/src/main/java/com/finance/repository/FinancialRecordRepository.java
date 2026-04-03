package com.finance.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.finance.entity.FinancialRecord;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {
	
	// filter by income or expense
	List<FinancialRecord> findByType(String type);
	
	//filter by category
	List<FinancialRecord> findByCategory(String category);
	
	//fileter by date range
	List<FinancialRecord> findByRecordDateBetween(LocalDate start, LocalDate end);
	
	//filer by type and date range combined
	List<FinancialRecord> findByTypeAndRecordDateBetween(
			String type, LocalDate start, LocalDate end
	);
	
	//total income
	@Query("select coalesce(sum(r.amount),0) from FinancialRecord r where r.type='INCOME'")
	BigDecimal getTotalIncome();
	
	//totla expense
	@Query("select coalesce(sum(r.amount), 0) from FinancialRecord r where r.type = 'EXPENSE'")
	BigDecimal getTotalExpenses();
	
//	//cateogrywise totals
//	@Query("select coalesce(sum(r.amount), 0) from FinancialRecord r group by r.category")
//	List<Object[]> getCategoryTotals();
	
	List<FinancialRecord> findAllByOrderByCreatedAtDesc();
	
//	//monthly totals for given year
//	@Query("select month(r.recordDate), r.type, sum(r.amount)" +
//			"from FinancialRecord r " +
//			"where year(r.recordDate) = :year " +
//			"group by month(r.recordDate), r.type " +
//			"order by month(r.recordDate)")
//	List<Object[]> getMonthlyTotals(@Param("year") int year);
	
	//recent records
	List<FinancialRecord> findTop10ByOrderByCreatedAtDesc();

}
