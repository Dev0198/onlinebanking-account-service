package com.virtusa.account_service.Repository;

import com.virtusa.account_service.Dto.CustomerDTO;
import com.virtusa.account_service.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {
    List<Account> findByCustomerId(Long customerId);
    Optional<Account> findByAccountId(Long accountId);
    Optional<Account> findByAccountNumber(Long accountNumber);


}
