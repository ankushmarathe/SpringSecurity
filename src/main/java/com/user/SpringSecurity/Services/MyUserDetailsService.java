package com.user.SpringSecurity.Services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.user.SpringSecurity.modal.Demo;
import com.user.SpringSecurity.repository.DemoRepository;

@Service
public class MyUserDetailsService implements UserDetailsService{

	@Autowired
	private DemoRepository demoRepository;
//	
//	@Autowired
//	private RestTemplate restTemplate;
	
	
	
	@Override
	public UserDetails loadUserByUsername(String name) {
		
		Demo d1DB=demoRepository.findByName(name);
	
		// to get the user from our DB
		//com.wallet.api.model.User userDB=userRepository.findByUsername(username);  
		 if(d1DB==null) throw new UsernameNotFoundException("Invalid Username");
		 
				 
		 List<GrantedAuthority> list=new ArrayList<>();
		 SimpleGrantedAuthority sga=new SimpleGrantedAuthority("DemoRole");
		 list.add(sga);
		 
		 User springuser=new User(d1DB.getName(),d1DB.getPass(),list);
		return  springuser;
	}

}