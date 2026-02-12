package com.encryption.encryptdecrypt.service;

import com.encryption.encryptdecrypt.Entity.CryptoSubModes;
import com.encryption.encryptdecrypt.factory.ServiceFactory;
import com.encryption.encryptdecrypt.manager.DbManager;
import com.encryption.encryptdecrypt.model.RequestModel;
import com.encryption.encryptdecrypt.model.ResponseModel;
import com.encryption.encryptdecrypt.Entity.CryptoModes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CryptoService {


    private IService service;
    private ServiceFactory serviceFactory;
    private DbManager dbManager;

    @Autowired
    public void CryptoService(ServiceFactory serviceFactory, DbManager dbManager){
        this.serviceFactory = serviceFactory;
        this.dbManager = dbManager;
    }


    public ResponseModel performCrypto(RequestModel request){
        service = serviceFactory.getServiceByMode(request.getMode());
        ResponseModel response =  service.processReq(request);
        return response;
    }



    public List<CryptoModes> getAllServices(){
        System.out.println("in svc");
        List<CryptoModes> response = dbManager.getAllSvc();
        return response;
    }

    public List<CryptoSubModes> getAllModes(String service){
        System.out.println("in svc");
        List<CryptoSubModes> response = dbManager.getAllModes(service);
        System.out.println("list is  " + response);
        return response;
    }

}
