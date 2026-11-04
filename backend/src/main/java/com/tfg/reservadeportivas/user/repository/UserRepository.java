package com.tfg.reservadeportivas.user.repository;

import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
