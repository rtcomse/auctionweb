package com.myapp.auctionweb.security.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myapp.auctionweb.security.models.Role;
import com.myapp.auctionweb.security.repositories.RoleRepository;


@Service
public class RoleService {
	
	@Autowired
	private RoleRepository roleRepository ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( RoleService.class ) ;
	
	
	public List<Role> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Role> retRoleList = new ArrayList<Role>() ;
		
		
		retRoleList = this.roleRepository.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retRoleList ;
		
	}
	
	
	public List<Role> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Role> retRoleList = new ArrayList<Role>() ;
		
		
		retRoleList = this.roleRepository.findById( id ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retRoleList ;
		
	}
	

}
