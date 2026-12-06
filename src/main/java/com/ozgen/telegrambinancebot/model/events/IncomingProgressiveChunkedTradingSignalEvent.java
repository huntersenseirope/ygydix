// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.ozgen.telegrambinancebot.model.events;

import com.ozgen.telegrambinancebot.model.telegram.TradingSignal;
import lombok.Getter;
import lombok.ToString;
import org.springframework.context.ApplicationEvent;

@Getter
@ToString
public class IncomingProgressiveChunkedTradingSignalEvent extends ApplicationEvent {

    private final TradingSignal tradingSignal;

    public IncomingProgressiveChunkedTradingSignalEvent(Object source, TradingSignal tradingSignal) {
        super(source);
        this.tradingSignal = tradingSignal;
    }

}
