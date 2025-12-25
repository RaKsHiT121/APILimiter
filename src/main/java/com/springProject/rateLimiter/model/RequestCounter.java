package com.springProject.rateLimiter.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@RequiredArgsConstructor
@Setter
@Getter
public class RequestCounter {

    private int request;
    private long windowStartTime;

    public RequestCounter(long windowStartTime){
        this.windowStartTime=windowStartTime;
        request=0;
    }

    public void resetCounter(long time){
        request=0;
        windowStartTime=time;

    }
    public void increase(){
        request++;
    }
}
