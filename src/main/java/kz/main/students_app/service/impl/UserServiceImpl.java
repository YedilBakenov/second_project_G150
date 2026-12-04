package kz.main.students_app.service.impl;

import kz.main.students_app.model.User;
import kz.main.students_app.repository.UserRepository;
import kz.main.students_app.service.StudentService;
import kz.main.students_app.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }
}
