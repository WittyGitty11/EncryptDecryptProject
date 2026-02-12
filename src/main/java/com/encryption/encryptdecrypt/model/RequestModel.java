package com.encryption.encryptdecrypt.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;


public class RequestModel {

    @JsonProperty("transactionType")
    private String transactionType;

    @JsonProperty("input")
    private String encDecString;

    @JsonProperty("env")
    private String envirornment;

    @JsonProperty("algo")
    private String algorithm;

    @JsonProperty("mode")
    private String mode;

    @JsonProperty("amount")
    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getEnvirornment() {
        return envirornment;
    }

    public void setEnvirornment(String envirornment) {
        this.envirornment = envirornment;
    }



    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getEncDecString() {
        return encDecString;
    }

    public void setEncDecString(String encDecString) {
        this.encDecString = encDecString;
    }

    @Override
    public String toString() {
        return "RequestModel{" +
                "transactionType='" + transactionType + '\'' +
                ", encDecString='" + encDecString + '\'' +
                ", envirornment='" + envirornment + '\'' +
                ", algorithm='" + algorithm + '\'' +
                ", mode='" + mode + '\'' +
                ", amount=" + amount +
                '}';
    }
}
