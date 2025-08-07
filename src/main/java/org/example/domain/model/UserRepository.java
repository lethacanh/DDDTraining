package org.example.domain.model;

public interface UserRepository {
    User save(User u);

    Result getById(String id);
}
