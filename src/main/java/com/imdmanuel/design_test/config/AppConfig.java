package com.imdmanuel.design_test.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.imdmanuel.design_test.payment.PaymentGateway;
import com.imdmanuel.design_test.payment.impl.FlutterwaveGateway;
import com.imdmanuel.design_test.payment.impl.PaystackGateway;

import java.util.Map;
import java.util.HashMap;

@Configuration
@EnableTransactionManagement
public class AppConfig {

    @Bean
    public Map<String, PaymentGateway> paymentGateways() {
        Map<String, PaymentGateway> gateways = new HashMap<>();
        gateways.put("FLUTTERWAVE", new FlutterwaveGateway());
        gateways.put("PAYSTACK", new PaystackGateway());
        return gateways;
    }
}
