package com.example.paymentservice.controller;

import com.example.paymentservice.model.PaymentRequest;
import com.example.paymentservice.model.PaymentResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final AtomicInteger seq = new AtomicInteger(5000);
    private final Map<String, PaymentResponse> idempotencyCache = new ConcurrentHashMap<>();

    @PostMapping
    public ResponseEntity<PaymentResponse> pay(@Valid @RequestBody PaymentRequest req,
                                               @RequestHeader(value = "Idempotency-Key", required = false) String idemKey) {
        if (idemKey != null && idempotencyCache.containsKey(idemKey)) {
            return ResponseEntity.ok(idempotencyCache.get(idemKey));
        }
        boolean approved = req.getAmount() <= 1000.0;
        PaymentResponse resp = new PaymentResponse(seq.incrementAndGet(), approved ? "SUCCESS" : "DECLINED");
        if (idemKey != null) {
            idempotencyCache.put(idemKey, resp);
        }
        return ResponseEntity.ok(resp);
    }
}
