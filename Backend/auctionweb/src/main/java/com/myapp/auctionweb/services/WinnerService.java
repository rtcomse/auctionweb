package com.myapp.auctionweb.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myapp.auctionweb.models.Winner;
import com.myapp.auctionweb.repositories.WinnerRepository;


@Service
public class WinnerService {
	
	@Autowired
	private WinnerRepository winnerRepository ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( WinnerService.class ) ;
	
	
	public List<Winner> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		
		
		retWinnerList = this.winnerRepository.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retWinnerList ;
		
	}
	
	
	public List<Winner> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		
		
		retWinnerList = this.winnerRepository.findById( id ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retWinnerList ;
		
	}
	
	
	public void persist ( Winner inputWinner ) {
		
		LOGGER.debug( "ENTER: persist ()" ) ;
		LOGGER.debug( "inputWinner: {}", inputWinner ) ;
		
		
		this.winnerRepository.persist( inputWinner ) ;
		
		
		LOGGER.debug( "EXIT: persist ()" ) ;
		
		return ;
		
	}
	
	
	public List<Winner> merge ( Winner inputWinner ) {
		
		LOGGER.debug( "ENTER: merge ()" ) ;
		LOGGER.debug( "inputWinner: {}", inputWinner ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		
		
		retWinnerList = this.winnerRepository.merge( inputWinner ) ;
		
		
		LOGGER.debug( "EXIT: merge ()" ) ;
		
		return retWinnerList ;
		
	}
	
	
	public void remove ( Winner inputWinner ) {
		
		LOGGER.debug( "ENTER: remove ()" ) ;
		LOGGER.debug( "inputWinner: {}", inputWinner ) ;
		
		
		this.winnerRepository.remove( inputWinner ) ;
		
		
		LOGGER.debug( "EXIT: remove ()" ) ;
		
		return ;
		
	}	
	
	

}
