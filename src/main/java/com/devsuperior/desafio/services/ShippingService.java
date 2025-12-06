package com.devsuperior.desafio.services;

import com.devsuperior.desafio.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public double shipment(Order order) {
        if (order.getBasic() < 100.0)
            return 20.0;
        else if (order.getBasic() < 200)
            return 12.0;
        return 0;
    }
}
