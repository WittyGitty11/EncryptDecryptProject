package com.encryption.encryptdecrypt.factory;

import com.encryption.encryptdecrypt.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceFactory {

    private EncryptService encryptionService;
    private DecryptService decryptService;
    private DecodeService decodeService;
    private EncodeService encodeService;

    @Autowired
    public void ServiceFactory(EncryptService encryptionService,
                              DecryptService decryptService,
                              DecodeService decodeService,
                              EncodeService encodeService){
        this.encryptionService = encryptionService;
        this.decryptService = decryptService;
        this.decodeService = decodeService;
        this.encodeService = encodeService;
    }


    public IService getServiceByMode(String mode){
        IService service = null;
        switch (mode){
            case "encrypt":
                service = encryptionService;
                break;
            case "decrypt":
                service = decryptService;
                break;
            case "encode":
                service = encodeService;
                break;
            case "decode":
                service = decodeService;
                break;
            default:
                System.out.println("INVALID MODE RECEIVED");
        }
        return service;
    }
}
