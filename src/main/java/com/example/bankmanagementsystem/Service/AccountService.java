package com.example.bankmanagementsystem.Service;

import com.example.bankmanagementsystem.API.ApiException;
import com.example.bankmanagementsystem.DTO.AccountDTO;
import com.example.bankmanagementsystem.Model.Account;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.AccountRepository;
import com.example.bankmanagementsystem.Repository.CustomerRepository;
import com.example.bankmanagementsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;


    public void createForCustomer(Integer userId, AccountDTO dto) {
        User user = userRepository.findUserById(userId);
        if (user == null)
            throw new ApiException("User Id not found ");
        if (!"CUSTOMER".equals(user.getRole()))
            throw new ApiException("Not authorized");


        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null)
            throw new ApiException("Customer profile not found");


        if (accountRepository.findAccountByAccountNumber(dto.getAccountNumber()) != null)
            throw new ApiException("account number already exists");


        Account account = new Account();
        account.setAccountNumber(dto.getAccountNumber());
        account.setBalance(dto.getBalance() == null ? 0.0 : dto.getBalance());
        account.setIsActive(false);
        account.setCustomer(customer);
        accountRepository.save(account);
    }

    public List<Account> findAllByUserId(Integer userId) {
        User user = userRepository.findUserById(userId);
        if (user == null)
            throw new ApiException("User Id not found ");

        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null)
            throw new ApiException("Customer profile not found");

        return accountRepository.findAllByCustomer(customer);
    }


    public Account findReadable(Integer userId, Integer accountId) {
        User user = userRepository.findUserById(userId);
        if (user == null)
            throw new ApiException("User Id not found ");

        Account account = accountRepository.findAccountById(accountId);
        if (account == null)
            throw new ApiException("Account Id not found ");


        if ("CUSTOMER".equals(user.getRole())) {
            if (!account.getCustomer().getUser().getId().equals(user.getId()))
                throw new ApiException("Not authorized");
        }

        return account;
    }

    public void setActive(Integer accountId , boolean active) {
        Account account = accountRepository.findAccountById(accountId);
        if (account == null)
            throw new ApiException("Account Id not found ");

        account.setIsActive(active);
        accountRepository.save(account);
    }

    public void deposit(User user, Integer accountId, Double amount) {
        if (amount == null || amount <= 0)
            throw new ApiException("amount must be > 0");

        Account account = accountRepository.findAccountById(accountId);

        if (account == null)
            throw new ApiException("Account Id not found ");

        if (!Boolean.TRUE.equals(account.getIsActive()))
            throw new ApiException("Account is not active");

        if ("CUSTOMER".equals(user.getRole())) {
            if (!account.getCustomer().getUser().getId().equals(user.getId()))
                throw new ApiException("Not authorized");
        }
        account.setBalance(account.getBalance() + amount);

        accountRepository.save(account);
    }


    public void withdraw(User user, Integer accountId, Double amount) {

        if (amount == null || amount <= 0)
            throw new ApiException("amount must be > 0");

        Account account = accountRepository.findAccountById(accountId);
        if (account == null)
            throw new ApiException("Account Id not found ");

        if (!Boolean.TRUE.equals(account.getIsActive()))
            throw new ApiException("Account is not active");

        if ("CUSTOMER".equals(user.getRole())) {
            if (!account.getCustomer().getUser().getId().equals(user.getId()))
                throw new ApiException("Not authorized");
        }

            if (account.getBalance() < amount)
                throw new ApiException("insufficient balance");

            account.setBalance(account.getBalance() - amount);
            accountRepository.save(account);
        }


    public void transfer(User user, Integer fromId, Integer toId, Double amount){
        if (fromId.equals(toId))
            throw new ApiException("cannot transfer to same account");
        if (amount == null || amount <= 0)
            throw new ApiException("amount must be > 0");


        Account from = accountRepository.findAccountById(fromId);
        Account to = accountRepository.findAccountById(toId);
        if (from == null || to == null)
            throw new ApiException("Account Id not found ");


        if (!Boolean.TRUE.equals(from.getIsActive()))
            throw new ApiException("Account is not active");

        if (!Boolean.TRUE.equals(to.getIsActive()))
            throw new ApiException("Account is not active");

        if ("CUSTOMER".equals(user.getRole())) {
            if (!from.getCustomer().getUser().getId().equals(user.getId()))
                throw new ApiException("Not authorized");
        }


        if (from.getBalance() < amount)
            throw new ApiException("insufficient balance");



        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);


        to.setBalance(to.getBalance() + amount);
        accountRepository.save(to);
    }




}
