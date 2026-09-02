package com.test.Quiz.service;

import com.test.Quiz.dao.UserRepo;
import com.test.Quiz.model.UserPrincipal;
import com.test.Quiz.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MyUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Users users = userRepo.findByUserName(username);

		log.info("username :{}", username);
		if (users == null) {
			log.info("User details not found with username:{}", username);
			throw new UsernameNotFoundException(username);
		}

		return new UserPrincipal(users);
	}

}
