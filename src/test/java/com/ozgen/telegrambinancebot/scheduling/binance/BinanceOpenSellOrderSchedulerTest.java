// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.ozgen.telegrambinancebot.scheduling.binance;


import com.ozgen.telegrambinancebot.manager.binance.BinanceOpenSellOrderManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.verify;

public class BinanceOpenSellOrderSchedulerTest {
    @Mock
    private BinanceOpenSellOrderManager binanceOpenSellOrderManager;

    @InjectMocks
    private BinanceOpenSellOrderScheduler binanceOpenSellOrderScheduler;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testProcessOpenSellOrders() {
        this.binanceOpenSellOrderScheduler.processOpenSellOrders();

        verify(this.binanceOpenSellOrderManager)
                .processOpenSellOrders();
    }
}
