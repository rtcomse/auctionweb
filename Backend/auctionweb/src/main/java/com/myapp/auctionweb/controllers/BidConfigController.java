package com.myapp.auctionweb.controllers;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.auctionweb.models.BidConfig;
import com.myapp.auctionweb.services.BidConfigService;


@RestController
public class BidConfigController {
	
	@Autowired
	private BidConfigService bidConfigService ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( BidConfigController.class ) ;
	
	
	@GetMapping( "/bid_configs" )
	public List<BidConfig> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<BidConfig> retBidConfigList = new ArrayList<BidConfig>() ;
		
		
		retBidConfigList = this.bidConfigService.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retBidConfigList ;
		
	}
	
	
	@GetMapping( "/bid_configs/{bidConfigId}" )
	public List<BidConfig> findById ( @PathVariable Integer bidConfigId ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "bidConfigId: {}", bidConfigId ) ;
		
		List<BidConfig> retBidConfigList = new ArrayList<BidConfig>() ;
		
		
		retBidConfigList = this.bidConfigService.findById( bidConfigId ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retBidConfigList ;
		
	}


}
