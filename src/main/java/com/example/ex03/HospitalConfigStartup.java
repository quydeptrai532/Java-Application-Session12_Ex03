package com.example.ex03;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class HospitalConfigStartup {

    @Value("${hospital.name}")
    private String hospitalName;
    @Value("${hospital.hotline}")
    private String hotline;
    @PostConstruct
    public void displayInfoOnStartup() {
        System.out.println("=====================================");
        System.out.println("Khởi động hệ thống quản lý bệnh viện");
        System.out.println("Chào mừng đến với: " + hospitalName);
        System.out.println("Hotline hỗ trợ: " + hotline);
        System.out.println("=====================================");
    }
}