package com.myapp.auctionweb.rabbitmq.services;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


@Service
public class BidQueueSyncService {
	
	private Map<String, String> lockMap = new HashMap<String, String>() ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( BidQueueSyncService.class ) ;
	
	
	public synchronized String getLock ( String inputBidQueueName ) {
		
		LOGGER.debug( "ENTER: getLock ()" ) ;
		LOGGER.debug( "inputBidQueueName: {}", inputBidQueueName ) ;
		
		String retLock = null ;
		
		
		String retrievedLock = this.lockMap.get( inputBidQueueName ) ;
		
		if ( retrievedLock == null ) {
			
			String createdLock = new String( inputBidQueueName ) ;
			
			this.lockMap.put( createdLock, createdLock ) ;
			
			
			retLock = createdLock ;
			
		}
		else {
			
			retLock = retrievedLock ;
			
		}
		
		
		LOGGER.debug( "EXIT: getLock ()" ) ;
		
		return retLock ;
		
	}
	

}
