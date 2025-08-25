package com.myapp.auctionweb.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myapp.auctionweb.models.BidConfig;
import com.myapp.auctionweb.repositories.BidConfigRepository;


@Service
public class BidConfigService {
	
	@Autowired
	private BidConfigRepository bidConfigRepository ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( BidConfigService.class ) ;
	
	
	public List<BidConfig> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<BidConfig> retBidConfigList = new ArrayList<BidConfig>() ;
		
		
		retBidConfigList = this.bidConfigRepository.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retBidConfigList ;
		
	}
	
	
	public List<BidConfig> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<BidConfig> retBidConfigList = new ArrayList<BidConfig>() ;
		
		
		retBidConfigList = this.bidConfigRepository.findById( id ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retBidConfigList ;
		
	}
	

}
