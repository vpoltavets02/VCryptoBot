package com.vcrypto.service.bot.user;

import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.common.currency.CurrencyRateResponse;
import com.vcrypto.common.user.UserEntity;
import com.vcrypto.common.user.UserNotFoundException;
import com.vcrypto.service.analyser.DataAnalyser;
import com.vcrypto.service.currency_rate.CurrencyRateRepository;
import com.vcrypto.service.util.DataConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final DataConverter dataConverter;
    private final DataAnalyser dataAnalyser;
    private final CurrencyRateRepository currencyRateRepository;

    private static final String USER_NOT_FOUND = "User with id %d was not found!";
    private static final String EMPTY_STATISTIC_LIST = "Firstly, you need to add tokens to your list to get actual rates";
    private static final String EMPTY_ANALYTIC_LIST = "Firstly, you need to add tokens to your list to get analytic about them";

    public boolean isUserRegistered(long userId) {
        return userRepository.existsById(userId);
    }

    @Transactional
    public void saveNewUser(long userId) {
        UserEntity user = UserEntity.builder()
                .id(userId)
                .tokens(new ArrayList<>())
                .build();
        userRepository.save(user);
    }

    public UserEntity getUserById(long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(String.format(USER_NOT_FOUND, userId)));
    }

    public void updateUserTokens(long userId, List<String> updatedUserTokens) {
        UserEntity user = getUserById(userId);
        user.setTokens(updatedUserTokens);
        userRepository.save(user);
    }

    public String getUserCurrenciesRate(long userId) {
        List<String> userTokens = getUserById(userId).getTokens();
        if (userTokens.isEmpty()) {
            return EMPTY_STATISTIC_LIST;
        }
        List<CurrencyRateEntity> actualRates = currencyRateRepository.getActualRates();
        List<CurrencyRateEntity> userTokensRate = actualRates.stream()
                .filter(rate -> userTokens.contains(rate.getId().getSymbol()))
                .toList();
        Map<String, List<CurrencyRateResponse>> groupedTokens = dataConverter.groupRatesBySymbol(userTokensRate);
        return dataConverter.convertUserGroupedRatesToRatesString(groupedTokens);
    }

    public String getUserCurrenciesAnalytic(long userId) {
        List<String> userTokens = getUserById(userId).getTokens();
        if (userTokens.isEmpty()) {
            return EMPTY_ANALYTIC_LIST;
        }
        return dataAnalyser.getUserTokensAnalysisString(userTokens);
    }
}
