package com.example.TayJava.Controller;

import com.example.TayJava.DTO.request.SampleDTO;
import com.example.TayJava.DTO.request.UserRequestDTO;
import com.example.TayJava.DTO.response.ResponseData;
import com.example.TayJava.DTO.response.ResponseError;
import com.example.TayJava.DTO.response.ResponseSuccess;
import com.example.TayJava.LocalResolver.Translator;
import com.example.TayJava.Service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.http.parser.HttpParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@Validated
@Slf4j
public class UserController {
    @Autowired
    private UserService userService;
//    @PostMapping("")
    @PostMapping(value = "",headers = "apiKey=v1.0")
//    @ResponseStatus(HttpStatus.OK)
    public ResponseData<Integer> addUser(@Valid @RequestBody UserRequestDTO userRequestDTO)
    {
        try{
            System.out.println(userRequestDTO);
            userService.addUser(userRequestDTO);

            return new ResponseData<>(HttpStatus.CREATED.value(), Translator.toLocale("user.add.success"),1);
        }catch (Exception e)
        {
            return new ResponseError(HttpStatus.BAD_REQUEST.value(),e.getMessage());
        }

    //        return new ResponseError(HttpStatus.CREATED.value(),"cannot create user");
    }
    //* bat buoc phai truyen body
    @PutMapping("/{userId}")
//    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseData<?> updateUser( @Min (value = 10,message = "user id > 10")@PathVariable("userId") int id, @RequestBody(required = false) UserRequestDTO userRequestDTO)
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
    public ResponseData<List<UserRequestDTO>> getAllUser(@RequestParam(defaultValue = "0", required = false) int pageNo,
                                                         @Min(10) @RequestParam(defaultValue = "20", required = false) int pageSize) {
        System.out.println("Request get all of users");
        return new ResponseData<>(HttpStatus.OK.value(), "users", List.of(new UserRequestDTO("Tay", "Java", "admin@tayjava.vn", "0123456789"),
                new UserRequestDTO("Leo", "Messi", "leomessi@email.com", "0123456456")));
    }
}
