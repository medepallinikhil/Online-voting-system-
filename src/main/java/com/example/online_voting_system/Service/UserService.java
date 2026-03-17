package com.example.online_voting_system.Service;

import com.example.online_voting_system.DTO.ChangePasswordRequestDTO;
import com.example.online_voting_system.DTO.RegisterRequestDTO;
import com.example.online_voting_system.DTO.RegisterResponseDTO;
import com.example.online_voting_system.Entity.User;
import com.example.online_voting_system.Exception_handling.UserNotFoundException;
import com.example.online_voting_system.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String addUser(RegisterRequestDTO dto){
        User entity=new User();
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());

        String encodepassword=passwordEncoder.encode(dto.getPassword());
        entity.setPassword(encodepassword);
        entity.setRole(dto.getRole());

        userRepository.save(entity);

        return "User added successfully";

    }
    public List<RegisterResponseDTO> getAll(){
        List<User> users=userRepository.findAll();
        List<RegisterResponseDTO> doList=new ArrayList<>();
        for(User user:users){
            RegisterResponseDTO dto = new RegisterResponseDTO();
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());
            doList.add(dto);
        }
        return doList;
    }

    public RegisterResponseDTO getById(Long id){
        User user=userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Id not found to get User"+id));
        RegisterResponseDTO dto=new RegisterResponseDTO();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
        }

    public RegisterResponseDTO updateById(Long id,RegisterRequestDTO dto) {
        User user =userRepository.findById(id).orElseThrow(()-> new UserNotFoundException("User not found TO UPDATE"+id));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        User update=userRepository.save(user);
        RegisterResponseDTO response=new RegisterResponseDTO();
        response.setName(update.getName());
        response.setEmail(update.getEmail());
        response.setRole(update.getRole());
        return response;
    }

    public String deleteById(Long id) {
        userRepository.findById(id).orElseThrow(()-> new UserNotFoundException("user not found to delete"));
        userRepository.deleteById(id);
        return "User deleted successfully";
    }
    public String changePassword(Long id, ChangePasswordRequestDTO dto){
        User user=userRepository.findById(id).orElseThrow(()->new UserNotFoundException("id not found to change password"));
        if(passwordEncoder.matches(user.getPassword(),dto.getOldpassword())){
            user.setPassword(dto.getNewpassword());
            String encodepassword=passwordEncoder.encode(user.getPassword());
            user.setPassword(encodepassword);

            userRepository.save(user);
            return "password changed successfully";
        }
        else {
            throw new UserNotFoundException("Old password is wrong");
        }


    }
}



