package kz.main.students_app.service;

import kz.main.students_app.model.User;
import org.springframework.stereotype.Service;


@Service
public interface UserService {

    User getUserByEmail(String email);

}
