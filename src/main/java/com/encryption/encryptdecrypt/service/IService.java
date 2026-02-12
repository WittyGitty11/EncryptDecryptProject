package com.encryption.encryptdecrypt.service;

import com.encryption.encryptdecrypt.model.RequestModel;
import com.encryption.encryptdecrypt.model.ResponseModel;

public interface IService {

    public ResponseModel processReq(RequestModel requestModel);
}
