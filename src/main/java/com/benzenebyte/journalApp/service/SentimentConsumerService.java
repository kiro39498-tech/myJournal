package com.benzenebyte.journalApp.service;

import com.benzenebyte.journalApp.model.SentimentData;
import org.springframework.beans.factory.annotation.Autowired;

public class SentimentConsumerService {

    @Autowired
    private EmailService emailService;

    public void sendEmail(SentimentData sentimentData) {
        emailService.sendEmail(sentimentData.getEmail(), "Sentiment for previous week", sentimentData.getSentiment());
    }
}
