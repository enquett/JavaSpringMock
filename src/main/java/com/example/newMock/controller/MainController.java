package com.example.newMock.controller;

import com.example.newMock.model.RequestDTO;
import com.example.newMock.model.ResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import java.math.*;
import java.math.BigDecimal.*;

@RestController

public class MainController {

//    функция, которая возвращает рандомный баланс
    public static BigDecimal getRandomBalance(int limit)
    {
        BigDecimal randomBalance = new BigDecimal(Math.random() * limit);
        return randomBalance.setScale(2, RoundingMode.HALF_UP);
    }

    private Logger log = LoggerFactory.getLogger(MainController.class);

    ObjectMapper mapper = new ObjectMapper();

    @PostMapping(
         value = "/info/postBalances",
         produces = MediaType.APPLICATION_JSON_VALUE,
         consumes = MediaType.APPLICATION_JSON_VALUE
    )

    public Object postBalances(@RequestBody RequestDTO requestDTO) {
        try {
            String clientId = requestDTO.getClientId();
            String rqUID = requestDTO.getRqUID();
            String currency;
            BigDecimal balance;
            char firstDigit = clientId.charAt(0);
            BigDecimal maxLimit;
            if (firstDigit == '8') {
                maxLimit = new BigDecimal(2000.00);
                currency = new String("US");
                balance = getRandomBalance(maxLimit.intValue());
            } else if (firstDigit == '9') {
                maxLimit = new BigDecimal(1000.00);
                currency = new String("EU");
                balance = getRandomBalance(maxLimit.intValue());
            } else {
                maxLimit = new BigDecimal(10000.00);
                currency = new String("RUB");
                balance = getRandomBalance(maxLimit.intValue());
            }
            ResponseDTO responseDTO = new ResponseDTO();
            responseDTO.setRqUID(rqUID);
            responseDTO.setClientId(clientId);
            responseDTO.setAccount(requestDTO.getAccount());
            responseDTO.setCurrency(currency);
            responseDTO.setBalance(balance);
            responseDTO.setMaxLimit(maxLimit);

            log.error("********** RequestDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
            log.error("********** ResponseDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));

            return responseDTO;

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

}
