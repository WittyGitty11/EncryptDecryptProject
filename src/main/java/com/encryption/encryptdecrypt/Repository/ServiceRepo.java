package com.encryption.encryptdecrypt.Repository;

import com.encryption.encryptdecrypt.Entity.CryptoModes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepo extends JpaRepository<CryptoModes, Integer> {
}
