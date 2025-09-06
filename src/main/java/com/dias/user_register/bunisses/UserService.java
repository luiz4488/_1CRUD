package com.dias.user_register.bunisses;

import com.dias.user_register.infrastructure.entitys.User;
import com.dias.user_register.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService (UserRepository repository){
        this.repository = repository;
    }

    //Salva usuario
    public void saveUser(User user) {
        repository.saveAndFlush(user);
    }

    // Busca Usuario por email
    public User searchUserByEmail(String email) {

        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email not Found!")
        );
    }

    //Deleta Usuario por email
    public void deleteUserByEmail(String email) {
        repository.deleteByEmail(email);
    }

    //Atualizar usuariio por ID
    public void updateUserById(Integer id, User user) {
        User userEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("User not Found!"));
        User userUpdated = User.builder()
                .email(user.getEmail() != null ? user.getEmail() :
                        userEntity.getEmail())
                .nome(user.getNome() != null ? user.getNome() :
                        userEntity.getNome())
                .id(userEntity.getId())
                .build();

        repository.saveAndFlush(userUpdated);
    }
}
