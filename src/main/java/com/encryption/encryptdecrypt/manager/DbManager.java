package com.encryption.encryptdecrypt.manager;

import com.encryption.encryptdecrypt.Entity.CryptoSubModes;
import com.encryption.encryptdecrypt.Entity.EncodeDecodeUsage;
import com.encryption.encryptdecrypt.Entity.EncryptDecryptUsage;
import com.encryption.encryptdecrypt.Entity.EncryptionKeys;
import com.encryption.encryptdecrypt.Repository.EncodeDecodeUsageRepo;
import com.encryption.encryptdecrypt.Repository.EncryptionDecryptionUsagerepo;
import com.encryption.encryptdecrypt.Repository.ModesRepo;
import com.encryption.encryptdecrypt.Repository.ServiceRepo;
import com.encryption.encryptdecrypt.Repository.SymmetricKeyrepo;
import com.encryption.encryptdecrypt.Entity.CryptoModes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbManager {

    @Autowired
    private SymmetricKeyrepo symmetricKeyrepo;

    @Autowired
    private EncryptionDecryptionUsagerepo encryptionDecryptionUsagerepo;

    @Autowired
    private EncodeDecodeUsageRepo encodeDecodeUsageRepo;

    @Autowired
    private ServiceRepo serviceRepo;

    @Autowired
    private ModesRepo modesRepo;


    public EncryptionKeys getSymmetricKey(String transactionType, String env){
        List<EncryptionKeys> keysList = null;
        try{
           keysList =  symmetricKeyrepo.findAll();

        }catch (Exception e){
            System.out.println("Db exception " + e.getMessage());
        }
        return DbResponseMapper.extractEncKey(keysList, transactionType, env);
    }


    public void saveEncryptDecryptInfoToDb(EncryptDecryptUsage usage){
        try{
            System.out.println("saving to db for later audit");
            encryptionDecryptionUsagerepo.save(usage);
        }catch (Exception e){
            System.out.println("Db exception while saving " + e.getMessage());
        }

    }

    public void saveEncodeDecodeInfoToDb(EncodeDecodeUsage usage){
        try{
            System.out.println("saving to db for later audit");
            encodeDecodeUsageRepo.save(usage);
        }catch (Exception e){
            System.out.println("Db exception while saving " + e.getMessage());
        }

    }

    public List<CryptoModes> getAllSvc(){
        List<CryptoModes> response = null;
        try{
            System.out.println("fetching from db for");
            response  = serviceRepo.findAll();
        }catch (Exception e){
            System.out.println("Db exception while fetching " + e.getMessage());
        }
        return response;
    }


    public List<CryptoSubModes> getAllModes(String service){
        List<CryptoSubModes> response = null;
        try{
            System.out.println("fetching from db for");
            switch (service){
                case "encrypt":
                case "decrypt":
                    response = symmetricKeyrepo.getAllTTs();
                    break;
                case "encode":
                case "decode":
                    response = modesRepo.findAll();
                    break;
            }

        }catch (Exception e){
            System.out.println("Db exception while fetching modes" + e.getMessage());
        }
        return response;
    }
}
