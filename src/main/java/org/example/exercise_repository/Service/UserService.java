package org.example.exercise_repository.Service;

import lombok.RequiredArgsConstructor;
import org.example.exercise_repository.Model.User;
import org.example.exercise_repository.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;




    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user){
        User oldUser = userRepository.findUserById(id);

        if (oldUser == null){
            throw new RuntimeException("User not found");
        }

        oldUser.setName(user.getName());
        oldUser.setUserName(user.getUserName());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());

        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id){
        User oldUser = userRepository.findUserById(id);

        if (oldUser == null){
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }



    public String checkUsernamePassword(Integer id, String username, String password){

        User user = userRepository.findUserById(id);

        if (!user.getUserName().equals(username) && user.getPassword().equals(password)){
            throw new RuntimeException("Incorrect Username or password");
        }
        return "Signed in correctly";
    }


    public User userByEmail(String email){
        User user = userRepository.findUserByEmail(email);

        if (user == null){
            throw new RuntimeException("User not found");
        }
        return user;
    }


    public List<User> usersByRole(String role){
        List<User> user = userRepository.findUserByRole(role);

        if (user.isEmpty()){
            throw new RuntimeException("User not found");
        }
        return user;
    }


    public List<User> usersByAge(Integer age) {
        List<User> user = userRepository.findUsersByAgeGreaterThanEqual(age);

        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        return user;
    }
}
