package com.example.orderingservice.controller;

import com.example.orderingservice.model.OrderCreateRequest;
import com.example.orderingservice.model.OrderCreateResponse;
import com.example.orderingservice.payment.PaymentRequest;
import com.example.orderingservice.payment.PaymentResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final RestClient http;
    private final AtomicInteger seq = new AtomicInteger(100);
    private final Map<String, OrderCreateResponse> idempotencyCache = new ConcurrentHashMap<>();

    public OrderController(RestClient http) {
        this.http = http;
    }

    @Value("${payment.base-url:http://localhost:8083}")
    private String paymentBaseUrl;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderCreateResponse> create(@Valid @RequestBody OrderCreateRequest req,
                                                      @RequestHeader(value = "Idempotency-Key", required = false) String idemKey) {
        if (idemKey != null && idempotencyCache.containsKey(idemKey)) {
            return ResponseEntity.ok(idempotencyCache.get(idemKey));
        }

        int newOrderId = seq.incrementAndGet();

        PaymentRequest paymentReq = new PaymentRequest();
        paymentReq.setOrderId(newOrderId);
        paymentReq.setAmount(req.getAmount());
        paymentReq.setMethod("CARD");

        PaymentResponse paymentResp = http.post()
                .uri(paymentBaseUrl + "/payments")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Idempotency-Key", idemKey == null ? ("order-" + newOrderId) : idemKey)
                .body(paymentReq)
                .retrieve()
                .body(PaymentResponse.class);

        String status = ("SUCCESS".equalsIgnoreCase(paymentResp.getStatus())) ? "PAID" : "PAYMENT_FAILED";
        OrderCreateResponse resp = new OrderCreateResponse(newOrderId, status);

        if (idemKey != null) {
            idempotencyCache.put(idemKey, resp);
        }
        return ResponseEntity.ok(resp);
    }
}
