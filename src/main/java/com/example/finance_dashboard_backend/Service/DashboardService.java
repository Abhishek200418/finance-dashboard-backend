package com.example.finance_dashboard_backend.Service;

import com.example.finance_dashboard_backend.Model.FinancialRecord;
import com.example.finance_dashboard_backend.Repository.FinancialRecordRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private FinancialRecordRepo repo;

    public double getTotalIncome(){

        return repo.findAll()
                .stream()
                .filter(record -> record.getType().equalsIgnoreCase("income"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public double getTotalExpense(){

        return repo.findAll()
                .stream()
                .filter(record -> record.getType().equalsIgnoreCase("expense"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public double getNetBalance(){

        double income = getTotalIncome();
        double expense = getTotalExpense();

        return income - expense;
    }

}
