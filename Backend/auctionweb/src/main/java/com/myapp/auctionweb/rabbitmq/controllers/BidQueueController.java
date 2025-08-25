package com.myapp.auctionweb.rabbitmq.controllers;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.auctionweb.rabbitmq.models.Bid;
import com.myapp.auctionweb.rabbitmq.services.BidQueueService;
import com.myapp.auctionweb.rabbitmq.services.BidQueueSyncService;


@RestController
public class BidQueueController {
	
	@Autowired
	private BidQueueService bidQueueService ;
	@Autowired
	private BidQueueSyncService bidQueueSyncService ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( BidQueueController.class ) ;
	
	
	@GetMapping( "/bid_queue/{queueName}/history" )
	public List<Bid> retrieveBidHistory ( @PathVariable String queueName ) {
		
		LOGGER.debug( "ENTER: retrieveBidHistory ()" ) ;
		LOGGER.debug( "queueName: {}", queueName ) ;
		
		List<Bid> retBidList = new ArrayList<Bid>() ;
		
		retBidList = this.bidQueueService.retrieveBidHistory( queueName, this.bidQueueSyncService ) ;
		
		
		LOGGER.debug( "EXIT: retrieveBidHistory ()" ) ;
		
		return retBidList ;
		
	}
	
	@PostMapping( "/bid_queue/{queueName}/insert" )
	public Boolean insertBid ( @PathVariable String queueName, 
			                   @RequestBody Bid inputBid ) {
		
		LOGGER.debug( "ENTER: insertBid ()" ) ;
		LOGGER.debug( "queueName: {}", queueName ) ;
		LOGGER.debug( "inputBid: {}", inputBid ) ;
		
		Boolean retStatus = Boolean.valueOf( false ) ;
		
		retStatus = this.bidQueueService.insertBid( queueName, inputBid, this.bidQueueSyncService ) ;
		
		
		LOGGER.debug( "EXIT: insertBid ()" ) ;
		
		return retStatus ;
		
	}	
	
	

}
