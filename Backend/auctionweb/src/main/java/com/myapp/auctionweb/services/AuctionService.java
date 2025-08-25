package com.myapp.auctionweb.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myapp.auctionweb.models.Auction;
import com.myapp.auctionweb.repositories.AuctionRepository;


@Service
public class AuctionService {
	
	@Autowired
	private AuctionRepository auctionRepository ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( AuctionService.class ) ;
	
	
	public List<Auction> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		retAuctionList = this.auctionRepository.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retAuctionList ;
		
	}
	
	
	public List<Auction> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		retAuctionList = this.auctionRepository.findById( id ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retAuctionList ;
		
	}
	
	
	public List<Auction> merge ( Auction inputAuction ) {
		
		LOGGER.debug( "ENTER: merge ()" ) ;
		LOGGER.debug( "inputAuction: {}", inputAuction ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		retAuctionList = this.auctionRepository.merge( inputAuction ) ;
		
		
		LOGGER.debug( "EXIT: merge ()" ) ;
		
		return retAuctionList ;
		
	}
		
	

}
