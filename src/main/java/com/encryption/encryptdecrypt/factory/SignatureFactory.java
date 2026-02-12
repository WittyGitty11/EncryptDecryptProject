package com.encryption.encryptdecrypt.factory;

import org.springframework.stereotype.Service;

@Service
public class SignatureFactory {

    public String getSignatureBasedOnTT(String transactionType){

        String symmetricKey = null;
        switch (transactionType){
            case "ONDCENS":
                symmetricKey = "8E7D9BA44317F2C09EC432AD99BDBF60";
                break;
            case "PREPAID_CYN":
                symmetricKey = "CDD0FD9F1AF0592AFC095BF258995806";
                break;
            case "UTILITY_PAYMENTS":
                symmetricKey = "SE1LLVNSRUQtRU5DLURFQw==";
                break;
            case "ESIM":
                symmetricKey = "LTA3ZThYNzQ2QjAzRDY3Qg";
                break;
            case "RECHARGE_ADDON":
            case "FULFILLMENT_RECHARGE":
                symmetricKey = "CF766B67623CDF651FC2042C2F75D114";
                break;
            case "IR_PACK_ACTIVATION":
            case "CALLER_TUNE":
                symmetricKey = "B7X2M9T6R4Q8L1Z5P3N0DW";
                break;
            default:
                System.out.println("INVALID TT received");
        }

        return symmetricKey;
    }

}
