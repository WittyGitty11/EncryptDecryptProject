package com.encryption.encryptdecrypt.Repository;

import com.encryption.encryptdecrypt.Entity.CryptoSubModes;
import com.encryption.encryptdecrypt.Entity.EncryptionKeys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SymmetricKeyrepo extends JpaRepository<EncryptionKeys, Integer> {

    // default query for getting by tt and transactiontype

//    @Query(value = "Select * from " ,nativeQuery = true)
//    public EncryptionKeys getSymmetricKey(String tt, String env);


    @Query(value = "select min(id) as id, transaction_type as sub_mode from encryption_keys group by transaction_type" ,nativeQuery = true)
   public List<CryptoSubModes> getAllTTs();

}
