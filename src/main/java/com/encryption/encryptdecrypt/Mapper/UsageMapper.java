package com.encryption.encryptdecrypt.Mapper;

import com.encryption.encryptdecrypt.Entity.EncodeDecodeUsage;
import com.encryption.encryptdecrypt.Entity.EncryptDecryptUsage;
import com.encryption.encryptdecrypt.factory.UsageFactory;
import com.encryption.encryptdecrypt.model.RequestModel;
import com.encryption.encryptdecrypt.model.ResponseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsageMapper {

    @Autowired
    private UsageFactory usageFactory;

    public EncodeDecodeUsage mapEncodeDecodeUsage(RequestModel request, ResponseModel response, String type){
        EncodeDecodeUsage encodeDecodeUsage = usageFactory.getEncodeDecodeUsage();
        encodeDecodeUsage.setTypeOfOperation(type);
        encodeDecodeUsage.setAlgorithm(request.getAlgorithm());
        encodeDecodeUsage.setInput(request.getEncDecString());
        encodeDecodeUsage.setOutput(response.getSignature());
        return encodeDecodeUsage;
    }



    public EncryptDecryptUsage mapEncryptDecryptUsage(RequestModel request, ResponseModel response, String type){
        EncryptDecryptUsage encryptDecryptUsage = usageFactory.getEncryptDecryptUsage();
        encryptDecryptUsage.setTypeOfOperation(type);
        encryptDecryptUsage.setInput(request.getEncDecString());
        encryptDecryptUsage.setOutput(response.getSignature());
        encryptDecryptUsage.setEnvironment(request.getEnvirornment());
        encryptDecryptUsage.setTransactionType(request.getTransactionType());
        return encryptDecryptUsage;
    }
}
