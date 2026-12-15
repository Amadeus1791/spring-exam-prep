package com.example.shop.ch2_3.step1_switch.ex02b_handproxy;

import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

/**
 * Chapter 2.3, Step 1: Switching transactions on.
 * Slide: "The proxy, written by hand: a sketch". Roughly what Spring generates for @Transactional on buy:
 * a subclass that wraps the real bean. The real proxy is generated with CGLIB and reads the annotation.
 */
public class PurchaseServiceProxy
        extends PurchaseService {
    private final PurchaseService target;
    private final PlatformTransactionManager manager;

    public PurchaseServiceProxy(PurchaseService target, PlatformTransactionManager manager) {
        super(null); // the proxy never uses its own fields of PurchaseService, only target
        this.target = target;
        this.manager = manager;
    }

    @Override
    public void buy(int productId) {
        TransactionStatus status =    // 1
            manager.getTransaction(
                new DefaultTransactionDefinition());
        try {
            target.buy(productId);      // 2
        } catch (RuntimeException e) {
            manager.rollback(status);   // 3
            throw e;
        }
        manager.commit(status);         // 3
    }
}
