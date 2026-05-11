package org.example.exercise_repository.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exercise_repository.Api.ApiResponse;
import org.example.exercise_repository.Model.User;
import org.example.exercise_repository.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            String m = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(m);
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            String m = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(m);
        }
        userService.updateUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));

    }



    @GetMapping("/check_username_passwrd/{id}/{username}/{password}")
    public ResponseEntity<?> checkUsernamePassword(@PathVariable Integer id, @PathVariable String username, @PathVariable String password){
        return ResponseEntity.status(200).body(userService.checkUsernamePassword(id, username, password));
    }

    @GetMapping("/get-by-email/{email}")
    public ResponseEntity<?> userByEmail(@PathVariable String email){
        return ResponseEntity.status(200).body(userService.userByEmail(email));
    }

    @GetMapping("/get-by-role/{role}")
    public ResponseEntity<?> usersByRole(@PathVariable String role){
        return ResponseEntity.status(200).body(userService.usersByRole(role));

    }

    @GetMapping("/get-by-age/{age}")
    public ResponseEntity<?> usersByAge(@PathVariable Integer age){
        return ResponseEntity.status(200).body(userService.usersByAge(age));
    }


}
