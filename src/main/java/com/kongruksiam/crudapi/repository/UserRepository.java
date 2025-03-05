package com.kongruksiam.crudapi.repository;

import com.kongruksiam.crudapi.entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {

    @Query(value = "SELECT id, CONCAT(firstname, ' ', lastname) AS fullName FROM user", nativeQuery = true)
    List<Object[]> findAllUsersWithFullName();

}