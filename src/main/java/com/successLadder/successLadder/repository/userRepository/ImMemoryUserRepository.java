package com.successLadder.successLadder.repository.userRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ImMemoryUserRepository implements  UserRepository {

    @Override
    public List<String> findAll() {
        return  List.of("Peter", "James", "Paul", "Stephen");
    }
}
