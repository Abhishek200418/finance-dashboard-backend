package com.example.finance_dashboard_backend.Repository;

import com.example.finance_dashboard_backend.Model.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FinancialRecordRepo extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByType(String type);

}
