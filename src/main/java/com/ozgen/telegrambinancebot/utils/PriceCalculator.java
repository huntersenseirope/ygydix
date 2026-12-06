// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.ozgen.telegrambinancebot.utils;

public class PriceCalculator {

    public static double calculateCoinPriceInc(Double buyPrice, double percentage) {
        double increase = buyPrice * (percentage / 100);
        return buyPrice + increase;
    }

    public static double calculateCoinPriceDec(Double buyPrice, double percentage) {
        double increase = buyPrice * (percentage / 100);
        return buyPrice - increase;
    }
}
