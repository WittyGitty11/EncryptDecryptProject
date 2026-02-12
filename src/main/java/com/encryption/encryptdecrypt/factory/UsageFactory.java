package com.encryption.encryptdecrypt.factory;

import com.encryption.encryptdecrypt.Entity.EncodeDecodeUsage;
import com.encryption.encryptdecrypt.Entity.EncryptDecryptUsage;
import org.springframework.stereotype.Service;

@Service
public class UsageFactory {

    public EncodeDecodeUsage getEncodeDecodeUsage(){
        return new EncodeDecodeUsage();
    }

    public EncryptDecryptUsage getEncryptDecryptUsage(){
        return new EncryptDecryptUsage();
    }
}
