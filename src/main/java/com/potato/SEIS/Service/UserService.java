package com.potato.SEIS.Service;

import com.potato.SEIS.Entity.User;

public interface UserService {

    User createUser(User user);

    User getUserById(Long id);

    User getUserByEmail(String email);
}
