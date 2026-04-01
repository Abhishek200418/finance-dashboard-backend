package com.example.finance_dashboard_backend.Controller;

import com.example.finance_dashboard_backend.Service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService service;

    @GetMapping("/income")
    public double totalIncome(){
        return service.getTotalIncome();
    }

    @GetMapping("/expense")
    public double totalExpense(){
        return service.getTotalExpense();
    }

    @GetMapping("/balance")
    public double netBalance(){
        return service.getNetBalance();
    }

}
