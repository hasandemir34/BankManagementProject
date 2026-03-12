package com.example.bankmanagementdb.repository;

import com.example.bankmanagementdb.model.entity.Depositor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DepositorRepository extends JpaRepository<Depositor, Integer> {
    // Belirli bir müşteriye ait kayıtları bulmak için
    List<Depositor> findByCustomerId(int customerid);
    // Belirli bir hesaba ait kayıtları bulmak için
    List<Depositor> findByAccountId(int accountid);
}
