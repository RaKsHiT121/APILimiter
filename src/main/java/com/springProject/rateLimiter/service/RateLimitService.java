package com.springProject.rateLimiter.service;


import com.springProject.rateLimiter.model.RateResponse;
import com.springProject.rateLimiter.model.RequestCounter;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Setter
@Getter
@Service
public class RateLimitService {

    private ConcurrentHashMap<String, RequestCounter> counterConcurrentHashMap=new ConcurrentHashMap<>();
    private long windowLimit=60000;
    private long thresholdRequest=5;
    public RateResponse isAllowedToAccess(String key){
        long currentTime = System.currentTimeMillis();

        RateResponse rateResponse=new RateResponse();
        RequestCounter counter=counterConcurrentHashMap.compute(key,(k,existingCounter)->{

            if(existingCounter==null){
                RequestCounter rc=new RequestCounter(currentTime);
                rc.increase();

                System.out.println("\n\n\n\n current of request "+ rc.getRequest());
                return rc;
            }

            if(currentTime-existingCounter.getWindowStartTime()>=windowLimit){
                existingCounter.resetCounter(currentTime);
                existingCounter.increase();
                System.out.println("\n\n\n\n current of request "+ existingCounter.getRequest());
                return existingCounter;
            }

            if(existingCounter.getRequest()<thresholdRequest){
                existingCounter.increase();
                System.out.println("\n\n\n\n current of request "+ existingCounter.getRequest());
                return existingCounter;
            }
            existingCounter.increase();
            return existingCounter;
        });
        System.out.println("\n\n\n\n current of request "+ counter.getRequest());
        if(counter.getRequest()<=thresholdRequest){
            rateResponse.setResult(true);
        }
        else{
            rateResponse.setResult(false);
            long retryAfterSeconds = (counter.getWindowStartTime() + windowLimit - currentTime) / 1000;

            rateResponse.setRetryTime(retryAfterSeconds);

        }
        return rateResponse;
    }
}
