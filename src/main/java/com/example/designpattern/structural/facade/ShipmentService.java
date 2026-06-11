package com.example.designpattern.structural.facade;

import java.util.ArrayList;
import java.util.List;

public class ShipmentService {
    private final List<String> shipments = new ArrayList<>();

    public String createShipment(String buyer, String sku) {
        String shipmentNo = "SHIP-" + buyer + "-" + sku;
        shipments.add(shipmentNo);
        return shipmentNo;
    }

    public List<String> shipments() {
        return List.copyOf(shipments);
    }
}
