package com.vcrypto.service.data_saver;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;

@RequiredArgsConstructor
public class ScheduledDataSaverService {

    private final FileDataSaver fileDataSaver;

    @Scheduled(cron = "${scheduler.cron.process-data-save}")
    public void processDataSave() {
        fileDataSaver.save();
    }
}
