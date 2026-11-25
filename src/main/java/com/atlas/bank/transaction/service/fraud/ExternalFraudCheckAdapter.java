package com.atlas.bank.transaction.service.fraud;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ExternalFraudCheckAdapter  implements  FraudChecker{

    @Override
    public FraudCheckResult check(Long accoundId, BigDecimal amount) {

        ExternaFraudResponse response = callExternalApi(accoundId, amount);
        log.info("Respuesta del servicio de fraude - riesgo {}, score {}, recomendation {}",
             response.getRiskLevel(), response.getScore(), response.getRecomendation()
        );

        if("BLOCK".equals(response.getRecomendation())){
             return FraudCheckResult.blocked(
                "Operacion bloqueada por riesgo %s, (score: %s)"
                .formatted(response.getRiskLevel(),  response.getScore()));
        }
        return FraudCheckResult.allowed();
    }

    private ExternaFraudResponse callExternalApi(Long accoundId, BigDecimal amount) {

        if(amount.compareTo(new BigDecimal("5000"))> 0){
            return new ExternaFraudResponse("HIGH", 0.95, "BLOCK");
        }

        return new ExternaFraudResponse("LOW", 0.1, "ALLOW");

    }


}
