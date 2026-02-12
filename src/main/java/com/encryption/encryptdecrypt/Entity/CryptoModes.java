package com.encryption.encryptdecrypt.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class CryptoModes {
    @Id
    int id;
    String Mode;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMode() {
        return Mode;
    }

    public void setMode(String mode) {
        Mode = mode;
    }

    @Override
    public String toString() {
        return "ServiceModel{" +
                "id=" + id +
                ", Mode='" + Mode + '\'' +
                '}';
    }
}
