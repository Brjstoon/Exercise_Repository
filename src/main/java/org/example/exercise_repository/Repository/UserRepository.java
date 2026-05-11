package org.example.exercise_repository.Repository;

import org.example.exercise_repository.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {


    User findUserById(Integer id);

    // JPQL
    @Query("select u from User u where u.email = ?1")
    User giveMeUserByEmail(String email);

    //JPA
    User findUserByEmail(String email);

    List<User> findUserByRole(String role);

    //JPQL
    @Query("select u from User u where u.age >= ?1")
    List<User> findUsersByAgeGreaterThanEqual(Integer min);



}
