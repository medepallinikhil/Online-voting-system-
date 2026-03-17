package com.example.online_voting_system.AuthController;

import com.example.online_voting_system.DTO.ChangePasswordRequestDTO;
import com.example.online_voting_system.DTO.RegisterRequestDTO;
import com.example.online_voting_system.DTO.RegisterResponseDTO;

import com.example.online_voting_system.Service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/register")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/add")
    public String addUser(@RequestBody RegisterRequestDTO dto){

        return userService.addUser(dto);

    }
    @GetMapping("/all")
    public List<RegisterResponseDTO> getAll(){

        return userService.getAll();
    }
    @GetMapping("/{id}")
    public RegisterResponseDTO getById(@PathVariable Long id){
        return userService.getById(id);
    }
    @PutMapping("/update/{id}")
    public RegisterResponseDTO updateById(@PathVariable Long id,@RequestBody RegisterRequestDTO dto){

        return userService.updateById(id,dto);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id){
        return userService.deleteById(id);
    }
    @PutMapping("/changepass/{id}")
    public String ChangePassword(@PathVariable Long id,@RequestBody ChangePasswordRequestDTO dto){
        return userService.changePassword(id,dto);
    }

}
