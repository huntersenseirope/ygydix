// free signals: https://194-242-56-10.sslip.io/m/gh
package com.ozgen.telegrambinancebot.adapters.repository;

import com.ozgen.telegrambinancebot.model.binance.AssetBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetBalanceRepository extends JpaRepository<AssetBalance, String> {

}
