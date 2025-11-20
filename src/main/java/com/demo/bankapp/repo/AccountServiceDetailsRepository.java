package com.demo.bankapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.bankapp.bankapp.entity.AccountServiceDetails;

public interface AccountServiceDetailsRepository extends JpaRepository<AccountServiceDetails, Long> {
}
