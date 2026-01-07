package org.guneev.blogplatform.services;

import org.guneev.blogplatform.domain.entities.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
