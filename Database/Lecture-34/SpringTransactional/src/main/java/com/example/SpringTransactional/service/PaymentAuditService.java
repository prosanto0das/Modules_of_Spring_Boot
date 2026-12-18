package com.example.SpringTransactional.service;

import com.example.SpringTransactional.entity.Order;
import com.example.SpringTransactional.entity.PaymentAudit;
import com.example.SpringTransactional.repository.PaymentAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentAuditService {

    private PaymentAuditRepository paymentAuditRepository;

    public PaymentAuditService(PaymentAuditRepository paymentAuditRepository) {
        this.paymentAuditRepository = paymentAuditRepository;

    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void audit(Order order){
        PaymentAudit paymentAudit = new PaymentAudit(true, order.getId(), order.getAmount());

        paymentAuditRepository.save(paymentAudit);




    }


}
