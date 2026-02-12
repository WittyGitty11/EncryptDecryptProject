package com.encryption.encryptdecrypt.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class CryptoSubModes {
    @Id
    int id;
    String subMode;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSubMode() {
        return subMode;
    }

    public void setSubMode(String subMode) {
        this.subMode = subMode;
    }

    @Override
    public String toString() {
        return "CryptoSubModes{" +
                "id=" + id +
                ", subMode='" + subMode + '\'' +
                '}';
    }
}
