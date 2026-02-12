package com.encryption.encryptdecrypt.Repository;

import com.encryption.encryptdecrypt.Entity.CryptoSubModes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModesRepo extends JpaRepository<CryptoSubModes, Integer> {

}
