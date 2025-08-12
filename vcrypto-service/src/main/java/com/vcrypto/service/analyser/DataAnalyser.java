package com.vcrypto.service.analyser;

import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.service.currency_rate.CurrencyRateRepository;
import com.vcrypto.common.currency.CurrencyRateResponse;
import com.vcrypto.service.util.DataConverter;
import lombok.RequiredArgsConstructor;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class DataAnalyser {

    private final DataConverter dataConverter;
    private final CurrencyRateRepository currencyRateRepository;

    private static final NumberFormat FORMATTER = new DecimalFormat("#0.00000");
    private static final Comparator<CurrencyRateResponse> DOUBLE_COMPARATOR = (o1, o2) -> {
        double firstPrice = o1.getPrice().doubleValue();
        double secondPrice = o2.getPrice().doubleValue();
        if (firstPrice < secondPrice) return 1;
        else if (firstPrice > secondPrice) return -1;
        return 0;
    };

    private static final String ANALYTIC_STRING = """
             better to:\s
            •buy on <b>%s (%s)</b>
            •sell on <b>%s (%s)</b>
            """;

    public String getUserTokensAnalysisString(List<String> userTokens) {
        List<CurrencyRateEntity> response = currencyRateRepository.getActualRates()
                .stream()
                .filter(rate -> userTokens.contains(rate.getId().getSymbol()))
                .toList();
        Map<String, List<CurrencyRateResponse>> groupedRates = dataConverter.groupRatesBySymbol(response);
        return convertRatesMapToAnalyseString(groupedRates);
    }

    private String getMinMaxString(List<CurrencyRateResponse> rates) {
        rates.sort(DOUBLE_COMPARATOR);
        CurrencyRateResponse max = rates.get(0);
        CurrencyRateResponse min = rates.get(rates.size() - 1);
        return String.format(ANALYTIC_STRING, min.getPlatform(), FORMATTER.format(min.getPrice()),
                max.getPlatform(), FORMATTER.format(max.getPrice()));
    }

    private String convertRatesMapToAnalyseString(Map<String, List<CurrencyRateResponse>> groupedRates) {
        StringBuilder builder = new StringBuilder();
        groupedRates.forEach((key, value) -> builder.append("<b>")
                .append(key)
                .append("</b>")
                .append(getMinMaxString(value))
                .append("\n"));
        return builder.toString();
    }
}
