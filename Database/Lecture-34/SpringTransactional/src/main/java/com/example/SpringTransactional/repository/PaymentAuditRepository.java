package com.example.SpringTransactional.repository;

import com.example.SpringTransactional.entity.PaymentAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentAuditRepository  extends JpaRepository<PaymentAudit, Long> {
}
