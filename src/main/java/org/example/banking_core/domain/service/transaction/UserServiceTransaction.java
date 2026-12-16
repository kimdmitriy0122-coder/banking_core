package org.example.banking_core.domain.service.transaction;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.User;
import org.example.banking_core.domain.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceTransaction {
    UserRepository repository;

    @Transactional
    public void createUser(User user) {
        repository.saveAndFlush(user);
    }
}
