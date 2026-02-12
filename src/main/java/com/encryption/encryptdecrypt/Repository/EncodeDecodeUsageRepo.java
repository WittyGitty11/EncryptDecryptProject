package com.encryption.encryptdecrypt.Repository;

import com.encryption.encryptdecrypt.Entity.EncodeDecodeUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EncodeDecodeUsageRepo extends JpaRepository<EncodeDecodeUsage, Integer> {
}
