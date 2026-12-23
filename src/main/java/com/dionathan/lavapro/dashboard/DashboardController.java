package com.dionathan.lavapro.dashboard;

import com.dionathan.lavapro.dashboard.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/financial")
    public ResponseEntity<FinancialDashboardDTO> getFinancial() {
        FinancialDashboardDTO financial = dashboardService.getFinancialIndicators();

        return ResponseEntity.ok(financial);
    }

    @GetMapping("/service-order")
    public ResponseEntity<ServiceOrderDashboardDTO> getServiceOrder() {
        ServiceOrderDashboardDTO serviceOrderIndicators = dashboardService.getServiceOrderIndicators();

        return ResponseEntity.ok(serviceOrderIndicators);
    }

    @GetMapping("/customers")
    public ResponseEntity<CustomerDashboardDTO> getCustomer() {
        CustomerDashboardDTO customerIndicators = dashboardService.getCustomerIndicators();

        return ResponseEntity.ok(customerIndicators);
    }

    @GetMapping("/cash-flow")
    public ResponseEntity<CashFlowDashboardDTO> getCashFlow() {
        CashFlowDashboardDTO cashFlowIndicators = dashboardService.getCashFlowIndicators();

        return ResponseEntity.ok(cashFlowIndicators);
    }

    @GetMapping("/best-selling")
    public ResponseEntity<List<BestSellingServiceDTO>> getBestSelling() {
        List<BestSellingServiceDTO> bestSelling = dashboardService.getServiceIndicators();

        return ResponseEntity.ok(bestSelling);
    }
}
