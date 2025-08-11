package com.binance.api.client.code;


import com.binance.api.client.BinanceApiClientFactory;
import com.binance.api.client.BinanceApiRestClient;

public class BinanceExample {
    public static void main(String[] args) {
        String apiKey = "aTsWA07ITz431jHncEEPY6cDYIkhLO0CfbkxTCgMStL9CGVTTh12HGle8PcFBlTw";
        String secretKey = "q2ltRTobNwln6aDwExaPznDJ9oeASGA8A8w0yhnp7k6d6J8OgtW9sJf7JA6GSezJ";

        BinanceApiClientFactory factory = BinanceApiClientFactory.newInstance(apiKey, secretKey);
        BinanceApiRestClient client = factory.newRestClient();

        System.out.println("BTCUSDT Price: " + client.get24HrPriceStatistics("SOLUSDT"));
        System.out.println("BTCUSDT Price: " + client.get24HrPriceStatistics("BNBUSDT"));
        System.out.println("BTCUSDT Price: " + client.get24HrPriceStatistics("BTCUSDT"));
    }
}
