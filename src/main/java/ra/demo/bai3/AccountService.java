package ra.demo.bai3;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.security.auth.login.AccountNotFoundException;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {
    private final AccountRepository accountRepository;

    @Transactional
    public TransactionResult transfer(
            Long fromAccountId,
            Long toAccountId,
            double amount) {

        log.info(
                "Transfer started: from={}, to={}, amount={}",
                fromAccountId,
                toAccountId,
                amount);

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero");
        }

        Account from =
                accountRepository.findById(fromAccountId)
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Source account not found"));

        Account to =
                accountRepository.findById(toAccountId)
                        .orElseThrow(() ->
                                new AccountNotFoundException(
                                        "Destination account not found"));

        if (from.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        accountRepository.save(from);
        accountRepository.save(to);

        return TransactionResult.builder()
                .success(true)
                .message("Transfer successful")
                .fromAccountId(fromAccountId)
                .toAccountId(toAccountId)
                .amount(amount)
                .build();
    }
}