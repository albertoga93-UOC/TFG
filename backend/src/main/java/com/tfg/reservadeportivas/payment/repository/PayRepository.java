package com.tfg.reservadeportivas.payment.repository;

import com.tfg.reservadeportivas.payment.entity.Pay;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayRepository extends JpaRepository<Pay, Long> {
}
