package com.encryption.encryptdecrypt.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class EncryptionKeys {
    // key and env details
    @Id
    Integer id;
    String environment;
    String transactionType;
    String symmetricKey;

    public String getSymmetricKey() {
        return symmetricKey;
    }

    public void setSymmetricKey(String symmetricKey) {
        this.symmetricKey = symmetricKey;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    @Override
    public String toString() {
        return "EncryptionKeys{" +
                "id=" + id +
                ", environment='" + environment + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", symmetricKey='" + symmetricKey + '\'' +
                '}';
    }
}
