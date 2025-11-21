package com.flightapp.webflux.util;

import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class PnrGenerator {
    public String generatePnr() {
        return "PNR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
