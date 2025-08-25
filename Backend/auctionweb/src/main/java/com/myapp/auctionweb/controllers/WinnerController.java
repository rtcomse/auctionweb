package com.myapp.auctionweb.controllers;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.auctionweb.models.Winner;
import com.myapp.auctionweb.services.WinnerService;


@RestController
public class WinnerController {
	
	@Autowired
	private WinnerService winnerService ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( WinnerController.class ) ;
	
	
	@GetMapping( "/winners" )
	public List<Winner> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		
		
		retWinnerList = this.winnerService.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retWinnerList ;
		
	}
	
	
	@GetMapping( "/winners/{winnerId}" )
	public List<Winner> findById ( @PathVariable Integer winnerId ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "winnerId: {}", winnerId ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		
		
		retWinnerList = this.winnerService.findById( winnerId ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retWinnerList ;
		
	}


}
