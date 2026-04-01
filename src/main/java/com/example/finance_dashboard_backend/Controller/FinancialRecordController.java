package com.example.finance_dashboard_backend.Controller;

import com.example.finance_dashboard_backend.Model.FinancialRecord;
import com.example.finance_dashboard_backend.Service.FinancialRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService service;

    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord record){
        return service.createFinancialrecord(record);
    }

    @GetMapping
    public List<FinancialRecord> getAll(){
        return service.GetAllFinancialrecord();
    }

    @PutMapping("/{id}")
    public FinancialRecord update(@PathVariable long id,
                                  @RequestBody FinancialRecord record){
        return service.updateFinancialrecord(id,record);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id){
        service.DeleteRecord(id);
    }
    @GetMapping("/type/{type}")
    public List<FinancialRecord> getByType(@PathVariable String type){
        return service.getRecordsByType(type);
    }

}
