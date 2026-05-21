package com.bank.digital.aspect;

import com.bank.digital.entity.InventoryLog;
import com.bank.digital.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepo;

    @AfterReturning(
            pointcut = "execution(* com.bank.digital.service.ProductService.stock*(..)) && args(sku,quantity,username,role)"
    )
    public void logActivity(
            JoinPoint joinPoint,
            String sku,
            Integer quantity,
            String username,
            String role) {

        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(joinPoint.getSignature().getName().equals("stockIn") ? "STOCK_IN" : "STOCK_OUT");
        log.setDetail("User " + username + " changed sku " + sku + " quantity " + quantity);

        logRepo.save(log);
    }
}
