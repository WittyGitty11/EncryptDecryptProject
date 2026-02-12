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
import org.springframework.stereotype.Service;

import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Service
public class DecryptService implements IService{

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

    public ResponseModel processReq(RequestModel requestModel){
        ResponseModel response = reqResFactory.createResponseModel();
        EncryptionKeys symmetricKeyObj = dbManager.getSymmetricKey(requestModel.getTransactionType(), requestModel.getEnvirornment());
        System.out.println("key "+ symmetricKeyObj.getSymmetricKey());
        String ans = decryptSignature(requestModel.getEncDecString(), symmetricKeyObj.getSymmetricKey());
        response.setSignature(ans);
        EncryptDecryptUsage usage = usageMapper.mapEncryptDecryptUsage(requestModel, response, "decrypt");
        dbManager.saveEncryptDecryptInfoToDb(usage);

        return response;
    }


    private static String decryptSignature(String encryptedSignature, String symmetricKey) {
        String ans = "";
        byte[] decodedKey = Base64.getDecoder().decode(symmetricKey);
        SecretKey originalKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, "AES");
        Cipher aesCipher;
        byte[] bytePlainText;
        try {
            aesCipher = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] iv = new byte[IV_LENGTH];
            GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(TAG_LENGTH, iv);
            aesCipher.init(Cipher.DECRYPT_MODE, originalKey, gcmParameterSpec);
            bytePlainText = aesCipher.doFinal(Base64.getDecoder().decode(encryptedSignature));
            return new String(bytePlainText);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
                 | BadPaddingException | InvalidAlgorithmParameterException e) {
            ans = "Exception";
            System.out.println("====>  MESSAGE  ==" +e.getMessage());
            System.out.println("===============================EXCEPTION CAUGHT ================================");
        } catch (Exception e) {
            ans = "Exception";
            System.out.println("====>  MESSAGE  ==" +e.getMessage());
            System.out.println("===============================EXCEPTION CAUGHT 2================================");
        }

        return ans;

    }
}
