package org.example.banking_core.domain.service.transaction;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.User;
import org.example.banking_core.domain.exception.InvalidUserStatusTransitionException;
import org.example.banking_core.domain.exception.UserNotFoundException;
import org.example.banking_core.domain.repository.UserRepository;
import org.example.banking_core.domain.type.UserStatus;
import org.example.banking_core.presentation.dto.UserUpdateRequestDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceTransaction {
    UserRepository repository;

    @Transactional
    public void createUser(User user) {
        repository.saveAndFlush(user);
    }

    @Transactional
    public User updateUser(UUID id, UserUpdateRequestDto dto) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(
                        "User not found: " + id
                ));

        if (dto.firstName() != null) {
            user.setFirstName(dto.firstName());
        }

        if (dto.lastName() != null) {
            user.setLastName(dto.lastName());
        }

        if (dto.email() != null) {
            user.setEmail(dto.email());
        }
        repository.saveAndFlush(user);
        /*
         * поиск объекта по id
         * проверка полей на null
         * все, что не null - сохраняется в entity
         * при сохранении Hibernate сделает update
         * при выходе из метода транзакция завершится и произойдет commit;
         * */
        return user;
    }

    @Transactional
    public void changeStatusUser(UUID id, UserStatus status) {
        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException(
                "User not found: " + id
        ));
        if(user.getUserStatus().equals(status)){
            throw new InvalidUserStatusTransitionException("new status is already in use");
        } else if (user.getUserStatus().equals(UserStatus.DISABLED)) {
            throw new InvalidUserStatusTransitionException("cannot change status because it is disabled");
        } else if (
                (user.getUserStatus().equals(UserStatus.ACTIVE) && (
                        status.equals(UserStatus.DISABLED) || status.equals(UserStatus.BLOCKED)))
                        ||
                        (user.getUserStatus().equals(UserStatus.BLOCKED) && (
                                status.equals(UserStatus.DISABLED) || status.equals(UserStatus.ACTIVE)))
        ){
            user.setUserStatus(status);
            repository.saveAndFlush(user);
        }
        else {
            throw new InvalidUserStatusTransitionException("unrecognized status");
        }
    }
}
