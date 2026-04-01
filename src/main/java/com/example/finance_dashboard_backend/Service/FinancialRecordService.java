package com.example.finance_dashboard_backend.Service;

import com.example.finance_dashboard_backend.Model.FinancialRecord;
import com.example.finance_dashboard_backend.Repository.FinancialRecordRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialRecordService {
    @Autowired
    private FinancialRecordRepo repo;

    public FinancialRecord createFinancialrecord(FinancialRecord financialRecord){
        return  repo.save(financialRecord);
    }
    public List<FinancialRecord> GetAllFinancialrecord(){
        return repo.findAll();
    }
    public FinancialRecord updateFinancialrecord(long id,FinancialRecord updatefinacial){
        FinancialRecord financialRecord=repo.findById(id).orElse(null);
        if(financialRecord!=null){
            financialRecord.setAmount(updatefinacial.getAmount());
            financialRecord.setCategory(updatefinacial.getCategory());
            financialRecord.setType(updatefinacial.getType());
            financialRecord.setNotes(updatefinacial.getNotes());
            return repo.save(financialRecord);
        }
        return null;
    }

    public void DeleteRecord(long id){
        repo.deleteById(id);
    }
    public List<FinancialRecord> getRecordsByType(String type){
        return repo.findByType(type);
    }
}
