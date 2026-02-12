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
public class EncodeService implements IService {

    @Autowired
    private ReqResFactory reqResFactory;
    @Autowired
    private DbManager dbManager;
    @Autowired
    private UsageMapper usageMapper;


    public ResponseModel processReq(RequestModel requestModel) {
        String ans;

        switch (requestModel.getAlgorithm()){
            case "hex":
                ans = byteArrayToHexStr(requestModel.getEncDecString());
                break;
            case "base64":
                ans = "Incomplete";
                break;
            default:
                ans = "ERROR";
        }

        ResponseModel responseModel = reqResFactory.createResponseModel();
        responseModel.setSignature(ans);
        EncodeDecodeUsage usage = usageMapper.mapEncodeDecodeUsage(requestModel, responseModel, "encode");
        dbManager.saveEncodeDecodeInfoToDb(usage);
        return responseModel;
    }

    private String byteArrayToHexStr(String input) {
        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
        StringBuilder hex = new StringBuilder();
        for (byte b : bytes) {
            hex.append(String.format("%02X", b)); // use "%02x" for lowercase
        }
        return hex.toString();
    }
}
