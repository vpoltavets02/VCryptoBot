package com.vcrypto.service.data_saver;

import com.vcrypto.service.aws.AWSS3Service;
import com.vcrypto.service.currency_rate.CurrencyRateRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSaverConfiguration {

    @Bean
    public FileDataSaver fileDataSaver(CurrencyRateRepository currencyRateRepository, AWSS3Service awss3Service) {
        return new FileDataSaver(currencyRateRepository, awss3Service);
    }

    @Bean
    public ScheduledDataSaverService scheduledDataSaverService(FileDataSaver fileDataSaver) {
        return new ScheduledDataSaverService(fileDataSaver);
    }
}
