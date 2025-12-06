package com.devsuperior.desafio;

import com.devsuperior.desafio.entities.Order;
import com.devsuperior.desafio.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {
    @Autowired
    private OrderService orderService;

    @Override
    public void run(String... args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();
        double basic = sc.nextDouble();
        double discount = sc.nextDouble();

        System.out.println("Pedido código " + code);
        System.out.println("Valor total: R$ " + String.format("%.2f", orderService.total(new Order(code, basic, discount))));

        sc.close();
    }

    public static void main(String[] args) {
        SpringApplication.run(DesafioApplication.class, args);
    }
}
