package com.user.SpringSecurity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.authentication.AuthenticationManager;

import com.user.SpringSecurity.Services.MyUserDetailsService;
import com.user.SpringSecurity.Utility.JWTprovider;
import com.user.SpringSecurity.modal.Demo;
import com.user.SpringSecurity.repository.DemoRepository;

@RestController
public class MyController {
	
	@Autowired
	private DemoRepository demoRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private MyUserDetailsService myUserDetailsService;
    @Autowired
    private JWTprovider jwTprovider;
	
	MyController(PasswordEncoder passwordEncoder){
		this.passwordEncoder=passwordEncoder;
	}
	
	@GetMapping("/hello")
	public String get() {
		
		
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		System.out.println("getName: "+authentication.getName());
		System.out.println("principle: "+authentication.getPrincipal());
		
		return "Hello";
	}
	
	@GetMapping("/hello1")
	public String get1() {
		
		
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		System.out.println("getName: "+authentication.getName());
		System.out.println("principle: "+authentication.getPrincipal());
		
		
		
		return "Hello1";
	}
	
	@PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Demo user) {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getName(), user.getPass()));
            UserDetails userDetails = myUserDetailsService.loadUserByUsername(user.getName());
            String jwt = jwTprovider.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        }catch (Exception e){
            System.out.println("**************************************");
            return new ResponseEntity<>("Incorrect username or password", HttpStatus.BAD_REQUEST);
        }
    }
	
	@PostMapping("/saved")
	public Demo save(@RequestBody Demo demo) {
		demo.setPass(passwordEncoder.encode(demo.getPass()));
		
		return demoRepository.save(demo);
	}
	
}
