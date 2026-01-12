package com.example.TayJava.Controller;

import com.example.TayJava.DTO.request.UserRequestDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
//    @PostMapping("")
    @PostMapping(value = "",headers = "apiKey=v1.0")
    public String addUser(@Valid @RequestBody UserRequestDTO userRequestDTO)
    {
        System.out.println(userRequestDTO);
        return "addUser";
    }
    //* bat buoc phai truyen body
    @PutMapping("/{userId}")
    public String updateUser(@Min (10)@PathVariable("userId") int id, @RequestBody(required = false) UserRequestDTO userRequestDTO)
    {
        System.out.println(id);
        System.out.println(userRequestDTO);
        return "updateUser";
    }
    @PatchMapping("/{userId}")
    public String changeStatus(@PathVariable("userId") int id, @RequestParam(required = false) boolean status)
    {
        System.out.println(id);
        System.out.println(status);
        return "changeStatus";
    }
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable("userId") int id)
    {
        System.out.println(id);
        return "deleteUser";
    }
    @GetMapping("/{userId}")
    public UserRequestDTO getUser(@PathVariable("userId")int id)
    {
        return new UserRequestDTO("Nguyen Duc","Tuyen","0903492068","ductuyenn15@gmail.com");
    }
    @GetMapping("")
    public List<UserRequestDTO> getAllUser(@RequestParam(defaultValue = "1",required = false) int pageNo,@RequestParam(defaultValue = "1",required = false)int pageSize)
    {
        System.out.println(pageNo);
        System.out.println(pageSize);
        return List.of(new UserRequestDTO("Nguyen Duc","Tuyen","0903492068","ductuyenn15@gmail.com"),new UserRequestDTO("Nguyen Duc","Tuyen","0903492068","ductuyenn15@gmail.com"));
    }
}
