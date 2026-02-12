package com.encryption.encryptdecrypt.Repository;

import com.encryption.encryptdecrypt.Entity.EncryptDecryptUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EncryptionDecryptionUsagerepo extends JpaRepository<EncryptDecryptUsage, Integer> {
}
