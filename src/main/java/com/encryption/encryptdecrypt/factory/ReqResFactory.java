package com.encryption.encryptdecrypt.factory;

import com.encryption.encryptdecrypt.model.RequestModel;
import com.encryption.encryptdecrypt.model.ResponseModel;
import org.springframework.stereotype.Service;

@Service
public class ReqResFactory {

    public RequestModel createReqModel(){
        return new RequestModel();
    }

    public ResponseModel createResponseModel(){
        return new ResponseModel();
    }

}
