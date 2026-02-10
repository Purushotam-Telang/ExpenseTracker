package com.purushotam.ExpenseTracker.Repository;

import com.purushotam.ExpenseTracker.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
