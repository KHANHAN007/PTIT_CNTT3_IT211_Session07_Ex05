package com.ex05.aspect;

import com.ex05.exception.HighRiskException;
import com.ex05.exception.InvalidAddressException;
import com.ex05.exception.InvalidAmountException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitorAspect {
    @Around("execution(* com.ex05.service.TransactionService.performTransaction(..))")
    public Object monitorTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        String toWallet = (String) args[0];
        double amount = (double) args[1];

        System.out.println("AUDIT: Bắt đầu kiểm tra giao dịch");
        System.out.println("AUDIT: Ví nhận = " + toWallet);
        System.out.println("AUDIT: Số tiền = " + amount);

        if (amount < 0) {
            throw new InvalidAmountException("Số tiền giao dịch không được âm");
        }

        if (toWallet == null || toWallet.trim().length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví nhận phải có ít nhất 5 ký tự");
        }

        if (amount > 10000) {
            throw new HighRiskException("Giao dịch trên 10,000 USD cần duyệt thủ công");
        }

        Object result = joinPoint.proceed();

        System.out.println("AUDIT: Giao dịch đã được xử lý thành công");

        return result;
    }
}