package com.encryption.encryptdecrypt.service;

import com.encryption.encryptdecrypt.Entity.EncodeDecodeUsage;
import com.encryption.encryptdecrypt.Mapper.UsageMapper;
import com.encryption.encryptdecrypt.factory.ReqResFactory;
import com.encryption.encryptdecrypt.manager.DbManager;
import com.encryption.encryptdecrypt.model.RequestModel;
import com.encryption.encryptdecrypt.model.ResponseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class DecodeService implements IService{
    @Autowired
    private ReqResFactory reqResFactory;
    @Autowired
    private DbManager dbManager;
    @Autowired
    private UsageMapper usageMapper;

    public ResponseModel processReq(RequestModel requestModel){
        String ans;

        switch (requestModel.getAlgorithm()){
            case "hex":
                ans = hexDecodeAlgorithm(requestModel.getEncDecString());
                break;
            case "base64":
                ans = "Incomplete";
                break;
            default:
                ans = "ERROR";
        }
        ResponseModel responseModel = reqResFactory.createResponseModel();
        responseModel.setSignature(ans);

        EncodeDecodeUsage usage = usageMapper.mapEncodeDecodeUsage(requestModel, responseModel, "decode");
        dbManager.saveEncodeDecodeInfoToDb(usage);

        return  responseModel;
    }



    private String hexDecodeAlgorithm(String hexEncodedString){
        int len = hexEncodedString.length();
        byte[] decodedBytes = new byte[len / 2];
        try{
            for (int i = 0; i < len; i += 2) {
                decodedBytes[i / 2] =
                        (byte) ((Character.digit(hexEncodedString.charAt(i), 16) << 4)
                                + Character.digit(hexEncodedString.charAt(i + 1), 16));
            }
        }catch (Exception e){
            System.out.println("Error while decoding");
            System.out.println("====>  MESSAGE  ==" +e.getMessage());
            return("ERROR");
        }
        return new String(decodedBytes, StandardCharsets.UTF_8);
    }
}
