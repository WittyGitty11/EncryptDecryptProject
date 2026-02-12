package com.encryption.encryptdecrypt.service;

import com.encryption.encryptdecrypt.Entity.EncryptDecryptUsage;
import com.encryption.encryptdecrypt.Entity.EncryptionKeys;
import com.encryption.encryptdecrypt.Mapper.UsageMapper;
import com.encryption.encryptdecrypt.factory.ReqResFactory;
import com.encryption.encryptdecrypt.factory.SignatureFactory;
import com.encryption.encryptdecrypt.manager.DbManager;
import com.encryption.encryptdecrypt.model.RequestModel;
import com.encryption.encryptdecrypt.model.ResponseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;


@Service
public class EncryptService implements IService {

    @Autowired
    private SignatureFactory signatureFactory;
    @Autowired
    private ReqResFactory reqResFactory;

    @Autowired
    private DbManager dbManager;

    @Autowired
    private UsageMapper usageMapper;

    private static final int TAG_LENGTH = 128;
    private static final int IV_LENGTH = 12;

    public ResponseModel processReq(RequestModel request){
        EncryptionKeys symmetricKeyObj = dbManager.getSymmetricKey(request.getTransactionType(), request.getEnvirornment());
        System.out.println(symmetricKeyObj);
        ResponseModel response = encryptSignature(request.getEncDecString(), symmetricKeyObj.getSymmetricKey());
        EncryptDecryptUsage usage = usageMapper.mapEncryptDecryptUsage(request, response, request.getMode()) ;
        dbManager.saveEncryptDecryptInfoToDb(usage);
        return response;
    }

    private ResponseModel encryptSignature(String signature, String symmetricKey) {
        Cipher aesCipher;
        ResponseModel response = reqResFactory.createResponseModel();
        String ans = "";
        try {
            byte[] decodedKey = Base64.getDecoder().decode(symmetricKey);
            SecretKey originalKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, "AES");
            aesCipher = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] iv = new byte[IV_LENGTH];
            //System.out.println(GCMParameterSpec.class.getClassLoader());
            GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(TAG_LENGTH, iv);
            aesCipher.init(Cipher.ENCRYPT_MODE, originalKey, gcmParameterSpec);
            byte[] byteCipherText = aesCipher.doFinal(signature.getBytes());
            ans =  Base64.getEncoder().encodeToString(byteCipherText);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
                 | BadPaddingException | InvalidAlgorithmParameterException e) {
            ans = "Exception";
            System.out.println("====>  MESSAGE  ==" +e.getMessage());
            System.out.println("===============================EXCEPTION CAUGHT 1================================");
        } catch(Exception e){
            ans = "Exception";
            System.out.println("====>  MESSAGE  ==" +e.getMessage());
            System.out.println("===============================EXCEPTION CAUGHT 2================================");
        }
        response.setSignature(ans);
        return response;
    }


}
