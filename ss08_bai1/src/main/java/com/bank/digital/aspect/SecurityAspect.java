package com.bank.digital.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* com.bank.digital.service.ProductService.deleteProduct(..)) && args(id,username,role)")
    public void checkRole(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Ban khong co quyen xoa");
        }
    }
}
