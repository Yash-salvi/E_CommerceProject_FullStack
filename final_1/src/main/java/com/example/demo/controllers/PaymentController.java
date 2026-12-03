
package com.example.demo.controllers;

import java.util.Map;


import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Orders;
import com.example.demo.models.User;
import com.example.demo.services.OrderService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;
//@CrossOrigin(origins = {"http://localhost:3000"})
@RestController
public class PaymentController {

	@Value("${rzp.key_id}")
    private String keyId;

    @Value("${rzp.key_secret}")
    private String keySecret;
    
    @Autowired
    private OrderService orderService;
	
	@PostMapping("/create-order")
	public ResponseEntity<?> createRazorpayOrder(@RequestBody Map<String, Object> data) {
        try {
            Object rawAmount = data.get("amount");
            if (!(rawAmount instanceof Number)) {
                return new ResponseEntity<>(Map.of("error", "Invalid amount"), HttpStatus.BAD_REQUEST);
            }
            int amount = ((Number) rawAmount).intValue();
            if (amount <= 0) {
                return new ResponseEntity<>(Map.of("error", "Amount must be greater than zero"), HttpStatus.BAD_REQUEST);
            }

            RazorpayClient client = new RazorpayClient(keyId, keySecret);

            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", amount * 100);  // amount in paise(subunits)
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "txn_12345");

            Order order = client.orders.create(orderRequest);
//            System.out.println("create order...."+order);
            return new ResponseEntity<>(Map.of("orderId", order.get("id"), "amount", order.get("amount"), "key", keyId), HttpStatus.OK);

        } catch (Exception e) {
        	return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
	
	 // Payment Signature Verification
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(
    		@AuthenticationPrincipal User user,
    		@RequestBody Map<String, String> data) {
        try {
            if (user == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Authentication required"));
            }
//        	System.out.println("PRINCIPAL USER"+user);
            String orderId = data.get("razorpay_order_id");
            String paymentId = data.get("razorpay_payment_id");
            String signature = data.get("razorpay_signature");
            System.out.println("Verify payment:::: "+orderId+" "+paymentId);
            String generatedSignature = Utils.getHash(orderId + "|" + paymentId, keySecret);

            if (generatedSignature.equals(signature)) {
            	Orders o = new Orders();
            	o.setOrderId(orderId);
            	o.setPaymentId(paymentId);
            	o.setUser(user);
            	orderService.placeOrder(o);
                return ResponseEntity.ok(Map.of("message", "Payment Verified"));
            } 
            else {
                return ResponseEntity.status(400).body(Map.of("error", "Invalid Signature"));
            }
        } 
        catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
	
}
