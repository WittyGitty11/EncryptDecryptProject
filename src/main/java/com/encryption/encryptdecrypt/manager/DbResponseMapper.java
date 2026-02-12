package com.encryption.encryptdecrypt.manager;

import com.encryption.encryptdecrypt.Entity.EncryptionKeys;

import java.security.PublicKey;
import java.util.List;

public class DbResponseMapper {

    public static EncryptionKeys extractEncKey(List<EncryptionKeys> list, String tt, String env){
        EncryptionKeys ans = new EncryptionKeys();
        for(EncryptionKeys enc : list){
            if(enc.getTransactionType().equalsIgnoreCase(tt) && enc.getEnvironment().equalsIgnoreCase(env)){
                ans = enc;
            }
        }
        return ans;
    }
}
