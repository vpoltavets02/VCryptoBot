package com.vcrypto.service.data_saver;

import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.common.currency.CurrencyRateIdEntity;
import com.vcrypto.common.enums.Platform;
import com.vcrypto.service.aws.AWSS3Service;
import com.vcrypto.service.currency_rate.CurrencyRateRepository;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import static com.vcrypto.common.enums.Platform.*;

@RequiredArgsConstructor
public class FileDataSaver implements DataSaver {

    private final CurrencyRateRepository currencyRateRepository;
    private final AWSS3Service awss3Service;

    private static final String DIRECTORY_PATH = "./statistic";
    private static final String FILE_PATH = "/statistic/statistic-%s.xlsx";

    @Override
    public void save() {
        processOldFile();

        File currentDir = new File(".");
        String path = currentDir.getAbsolutePath();
        String fileLocation = path.substring(0, path.length() - 1) + String.format(FILE_PATH, getCurrentDate());

        Workbook workbook = new XSSFWorkbook();

        writeDataToSheet(workbook, BINANCE);
        writeDataToSheet(workbook, COINBASE);
        writeDataToSheet(workbook, KUCOIN);

        writeWorkbookToFile(fileLocation, workbook);
    }

    private String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
    }

    private Sheet getInitialisedSheet(Workbook workbook, Platform platform) {
        Sheet sheet = workbook.createSheet(platform.name());

        Row header = sheet.createRow(0);
        Cell headerCell = header.createCell(0);
        headerCell.setCellValue("Symbol");
        headerCell = header.createCell(1);
        headerCell.setCellValue("Platform");
        headerCell = header.createCell(2);
        headerCell.setCellValue("Timestamp");
        headerCell = header.createCell(3);
        headerCell.setCellValue("Price");

        return sheet;
    }

    private void writeDataToSheet(Workbook workbook, Platform platform) {
        Sheet sheet = getInitialisedSheet(workbook, platform);
        List<CurrencyRateEntity> data = currencyRateRepository.getDayInfoByPlatform(platform.name());

        Row currentRow;
        Cell currentCell;
        CurrencyRateEntity entity;
        CurrencyRateIdEntity id;

        for (int i = 0; i < data.size(); i++) {
            entity = data.get(i);
            id = entity.getId();
            currentRow = sheet.createRow(i + 1);
            currentCell = currentRow.createCell(0);
            currentCell.setCellValue(id.getSymbol());
            currentCell = currentRow.createCell(1);
            currentCell.setCellValue(id.getPlatform().name());
            currentCell = currentRow.createCell(2);
            currentCell.setCellValue(id.getTimestamp().toString());
            currentCell = currentRow.createCell(3);
            currentCell.setCellValue(entity.getPrice().doubleValue());
        }
    }

    private void writeWorkbookToFile(String fileLocation, Workbook workbook) {
        try (FileOutputStream outputStream = new FileOutputStream(fileLocation)) {
            workbook.write(outputStream);
            workbook.close();
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void processOldFile() {
        File test = new File(DIRECTORY_PATH);
        File[] listFiles = test.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                awss3Service.uploadFile(file.getName(), file);
                file.delete();
            }
        }
    }
}
