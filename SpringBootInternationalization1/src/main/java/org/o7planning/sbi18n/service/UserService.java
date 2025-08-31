package org.o7planning.sbi18n.service;

import org.o7planning.sbi18n.entity.Role;
import org.o7planning.sbi18n.entity.UserDto;
import org.o7planning.sbi18n.entity.UserEntity;
import org.o7planning.sbi18n.respository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerNewUser(UserDto userDto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(userDto.getUsername());
        userEntity.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userEntity.setEnabled(true);

        Role role = new Role();
        role.setRole("ROLE_USER");
        role.setUser(userEntity);

        Set<Role> roles = new HashSet<>();
        roles.add(role);
        userEntity.setRoles(roles);

        userRepository.save(userEntity);
    }
}
