package com.vcrypto.service.bot.user;

import com.vcrypto.service.analyser.DataAnalyser;
import com.vcrypto.service.currency_rate.CurrencyRateRepository;
import com.vcrypto.service.util.DataConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfiguration {

    @Bean
    public UserService userService(UserRepository userRepository, DataConverter dataConverter, DataAnalyser dataAnalyser,
                                   CurrencyRateRepository currencyRateRepository) {
        return new UserService(userRepository, dataConverter, dataAnalyser, currencyRateRepository);
    }
}
