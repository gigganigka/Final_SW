package restApi.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import restApi.api.service.UserService;
import restApi.api.service.MyUserService;
import restApi.api.entity.UserModel;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserModelApi {
        private final MyUserService myUserService;
        private final UserService userService;

        @GetMapping
        public String get123(){
            return "test";
        }

        @PostMapping("/register")
        public void register(@RequestBody UserModel model){

            myUserService.register(model);
        }

        @GetMapping("/users")
        @PreAuthorize("hasAuthority('ROLE_USER')")
        public ResponseEntity<?> getAll(){

            return new ResponseEntity<>(userService.getAll(), HttpStatus.OK);
        }

    }

