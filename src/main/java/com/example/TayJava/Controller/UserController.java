package com.example.TayJava.Controller;

import com.example.TayJava.DTO.request.UserRequestDTO;
import com.example.TayJava.DTO.response.ResponseData;
import com.example.TayJava.DTO.response.ResponseError;
import com.example.TayJava.DTO.response.ResponseSuccess;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.apache.tomcat.util.http.parser.HttpParser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
//    @PostMapping("")
    @PostMapping(value = "",headers = "apiKey=v1.0")
//    @ResponseStatus(HttpStatus.OK)
    public ResponseData<Integer> addUser(@Valid @RequestBody UserRequestDTO userRequestDTO)
    {
        System.out.println(userRequestDTO);
//        return new ResponseData<>(HttpStatus.CREATED.value(),"User added successfully",1);
        return new ResponseError(HttpStatus.CREATED.value(),"cannot create user");
    }
    //* bat buoc phai truyen body
    @PutMapping("/{userId}")
//    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseData<?> updateUser(@Min (10)@PathVariable("userId") int id, @RequestBody(required = false) UserRequestDTO userRequestDTO)
    {
        System.out.println(id);
        System.out.println(userRequestDTO);
        return new ResponseData<>(HttpStatus.ACCEPTED.value(),"User updated successfully");
    }
    @PatchMapping("/{userId}")
    public ResponseData<?> changeStatus(@PathVariable("userId") int id, @RequestParam(required = false) boolean status)
    {
        System.out.println(id);
        System.out.println(status);
        return new ResponseData<>(HttpStatus.ACCEPTED.value(),"User updated successfully");
    }
    @DeleteMapping("/{userId}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseData<?> deleteUser(@PathVariable("userId") int id)
    {
        System.out.println(id);
        return new ResponseData<>(HttpStatus.NO_CONTENT.value(),"Delete successfully");
    }
    @GetMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseData<UserRequestDTO> getUser(@PathVariable("userId")int id)
    {
//        new UserRequestDTO("Nguyen Duc","Tuyen","0903492068","ductuyenn15@gmail.com");
        return new ResponseData<>(HttpStatus.NO_CONTENT.value(),"get user",new UserRequestDTO("Nguyen Duc","Tuyen","0903492068","ductuyenn15@gmail.com"));
    }
    @GetMapping("")
    public ResponseSuccess getAllUser(@RequestParam(defaultValue = "1",required = false) int pageNo,@RequestParam(defaultValue = "1",required = false)int pageSize)
    {
        System.out.println(pageNo);
        System.out.println(pageSize);

        return new ResponseSuccess(HttpStatus.NO_CONTENT,"User",List.of(new UserRequestDTO("Nguyen Duc","Tuyen","0903492068","ductuyenn15@gmail.com"),new UserRequestDTO("Nguyen Duc","Tuyen","0903492068","ductuyenn15@gmail.com")));
    }
}
