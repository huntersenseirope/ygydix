// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.ozgen.telegrambinancebot;

import com.ozgen.telegrambinancebot.adapters.events.InfoEventEventListener;
import com.ozgen.telegrambinancebot.configuration.BinanceTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@ActiveProfiles("test")
@Import(BinanceTestConfig.class)
class TelegramBinanceBotApplicationTests {

    @MockitoBean
    private InfoEventEventListener infoEventEventListener;

    @Test
    void contextLoads() {
    }

}
