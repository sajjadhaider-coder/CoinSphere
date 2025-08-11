package com.binance.api.client.controller;

import com.binance.api.client.BinanceApiClientFactory;
import com.binance.api.client.BinanceApiRestClient;
import com.binance.api.client.domain.market.TickerStatistics;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/hello")
    public TickerStatistics hello() {

        BinanceApiClientFactory factory = BinanceApiClientFactory.newInstance("aTsWA07ITz431jHncEEPY6cDYIkhLO0CfbkxTCgMStL9CGVTTh12HGle8PcFBlTw", "q2ltRTobNwln6aDwExaPznDJ9oeASGA8A8w0yhnp7k6d6J8OgtW9sJf7JA6GSezJ");
        BinanceApiRestClient client = factory.newRestClient();
        return client.get24HrPriceStatistics("BTCUSDT");
    }

}
