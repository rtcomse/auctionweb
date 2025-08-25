package com.myapp.auctionweb.rabbitmq.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.myapp.auctionweb.rabbitmq.models.Bid;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.GetResponse;


@Service
public class BidQueueService {
	
	@Value( "${com.myapp.auctionweb.rabbitmq.host}" )
	private String rabbitmqHost ;
	
	@Value( "${com.myapp.auctionweb.rabbitmq.port}" )
	private String rabbitmqPort ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( BidQueueService.class ) ;
	
	
	public List<Bid> retrieveBidHistory ( String inputBidQueueName, 
			                              BidQueueSyncService inputBidQueueSyncService ) {
		
		LOGGER.debug( "ENTER: retrieveBidHistory ()" ) ;
		LOGGER.debug( "inputBidQueueName: {}", inputBidQueueName ) ;
		LOGGER.debug( "inputBidQueueSyncService: {}", inputBidQueueSyncService ) ;
		
		List<Bid> retBidList = new ArrayList<Bid>() ;
		
		
		synchronized ( inputBidQueueSyncService.getLock( inputBidQueueName ) ) {
			
			ConnectionFactory connectionFactory = new ConnectionFactory() ;
			connectionFactory.setHost( this.rabbitmqHost ) ;
			connectionFactory.setPort( Integer.valueOf( this.rabbitmqPort ).intValue() ) ;
			
			try ( Connection connection = connectionFactory.newConnection() ;
				  Channel channel = connection.createChannel() ) {
				
				int bidQueueSize = channel.queueDeclare( inputBidQueueName, false, false, false, null ).getMessageCount() ;
				
				List<byte[]> republishList = new ArrayList<byte[]>() ;
				List<Bid> retrievedBidList = new ArrayList<Bid>() ;
				
				while ( retrievedBidList.size() != bidQueueSize ) {
					
					GetResponse getResponse = channel.basicGet( inputBidQueueName, false ) ;
					
					if ( getResponse != null ) {
						
						republishList.add( getResponse.getBody() ) ;
						
						
						String stringJson = new String( getResponse.getBody(), "UTF-8" ) ;
						
						ObjectMapper objectMapper = new ObjectMapper() ;
						
						Bid retrievedBid = objectMapper.readValue( stringJson, new TypeReference<Bid>(){} ) ;
						
						retrievedBidList.add( retrievedBid ) ;
						
						
						channel.basicAck( getResponse.getEnvelope().getDeliveryTag() , false);
						
					}
					
					
					
				}
				
				
				for ( int i = 0 ; i < republishList.size() ; i++ ) {
					
					channel.basicPublish( "" , inputBidQueueName, null, republishList.get(i) ) ;
					
				}
				
				
				retBidList = retrievedBidList ;
				
				
			}
			catch ( Exception e ) {
				
				LOGGER.error( "Exception: {}", e ) ;
				
			}
			
		}
		
		
		LOGGER.debug( "EXIT: retrieveBidHistory ()" ) ;
		
		return retBidList ;
		
	}
	
	public Boolean insertBid ( String inputBidQueueName, 
			                   Bid inputBid, 
			                   BidQueueSyncService inputBidQueueSyncService ) {
		
		LOGGER.debug( "ENTER: insertBid ()" ) ;
		LOGGER.debug( "inputBidQueueName: {}", inputBidQueueName ) ;
		LOGGER.debug( "inputBid: {}", inputBid ) ;
		LOGGER.debug( "inputBidQueueSyncService: {}", inputBidQueueSyncService ) ;

		Boolean retStatus = Boolean.valueOf( false ) ;
		
		synchronized ( inputBidQueueSyncService.getLock( inputBidQueueName ) ) {
			
			
			ConnectionFactory connectionFactory = new ConnectionFactory() ;
			connectionFactory.setHost( this.rabbitmqHost ) ;
			connectionFactory.setPort( Integer.valueOf( this.rabbitmqPort ).intValue() ) ;
			
			try ( Connection connection = connectionFactory.newConnection() ;
				  Channel channel = connection.createChannel() ) {
				
				int bidQueueSize = channel.queueDeclare( inputBidQueueName, false, false, false, null ).getMessageCount() ;
				
				List<byte[]> republishList = new ArrayList<byte[]>() ;
				List<Bid> retrievedBidList = new ArrayList<Bid>() ;
				
				while ( retrievedBidList.size() != bidQueueSize ) {
					
					GetResponse getResponse = channel.basicGet( inputBidQueueName, false ) ;
					
					if ( getResponse != null ) {
						
						republishList.add( getResponse.getBody() ) ;
						
						
						String stringJson = new String( getResponse.getBody(), "UTF-8" ) ;
						
						ObjectMapper objectMapper = new ObjectMapper() ;
						
						Bid retrievedBid = objectMapper.readValue( stringJson, new TypeReference<Bid>(){} ) ;
						
						retrievedBidList.add( retrievedBid ) ;
						
						
						channel.basicAck( getResponse.getEnvelope().getDeliveryTag() , false);
						
					}
					
					
					
				}
				
				
				for ( int i = 0 ; i < republishList.size() ; i++ ) {
					
					channel.basicPublish( "" , inputBidQueueName, null, republishList.get(i) ) ;
					
				}
				
				
				boolean inputBidIsHighest = true ;
				
				for ( int i = 0 ; i < retrievedBidList.size() ; i++ ) {
					
					if ( inputBid.getBidAmount() <= retrievedBidList.get( i ).getBidAmount() ) {
						
						inputBidIsHighest = false ;
						
					}
					
				}
				
				if ( inputBidIsHighest ) {
					
					ObjectMapper objectMapper = new ObjectMapper() ;
					
					String stringJson = objectMapper.writeValueAsString( inputBid ) ;
					
					
					channel.basicPublish( "" , inputBidQueueName, null, stringJson.getBytes( "UTF-8" ) ) ;
					
					retStatus = Boolean.valueOf( true ) ;
					
				}
				
				
			}
			catch ( Exception e ) {
				
				LOGGER.error( "Exception: {}", e ) ;
				
			}
			
			
		}		
		
		
		LOGGER.debug( "EXIT: insertBid ()" ) ;
		
		return retStatus ;

	}	
	
	
	public List<Bid> retrieveWinningBid ( String inputBidQueueName,
			                              BidQueueSyncService inputBidQueueSyncService ) {

		LOGGER.debug( "ENTER: retrieveWinningBid ()" ) ;
		LOGGER.debug( "inputBidQueueName: {}", inputBidQueueName ) ;
		LOGGER.debug( "inputBidQueueSyncService: {}", inputBidQueueSyncService ) ;
		
		List<Bid> retBidList = new ArrayList<Bid>() ;

		synchronized ( inputBidQueueSyncService.getLock( inputBidQueueName ) ) {


			ConnectionFactory connectionFactory = new ConnectionFactory() ;
			connectionFactory.setHost( this.rabbitmqHost ) ;
			connectionFactory.setPort( Integer.valueOf( this.rabbitmqPort ).intValue() ) ;

			try ( Connection connection = connectionFactory.newConnection() ;
				  Channel channel = connection.createChannel() ) {
				
				int bidQueueSize = channel.queueDeclare( inputBidQueueName, false, false, false, null ).getMessageCount() ;
				
				List<byte[]> republishList = new ArrayList<byte[]>() ;
				List<Bid> retrievedBidList = new ArrayList<Bid>() ;
				
				while ( retrievedBidList.size() != bidQueueSize ) {
					
					GetResponse getResponse = channel.basicGet( inputBidQueueName, false ) ;
					
					if ( getResponse != null ) {
						
						republishList.add( getResponse.getBody() ) ;


						String stringJson = new String( getResponse.getBody(), "UTF-8" ) ;

						ObjectMapper objectMapper = new ObjectMapper() ;

						Bid retrievedBid = objectMapper.readValue( stringJson, new TypeReference<Bid>(){} ) ;

						retrievedBidList.add( retrievedBid ) ;


						channel.basicAck( getResponse.getEnvelope().getDeliveryTag() , false);

					}



				}


				for ( int i = 0 ; i < republishList.size() ; i++ ) {

					channel.basicPublish( "" , inputBidQueueName, null, republishList.get(i) ) ;

				}
				
				
				Bid highestBid = null ;
				
				if ( retrievedBidList.size() > 0 ) {
					
					highestBid = retrievedBidList.getFirst() ;
					
				}
				
				for ( int i = 0 ; i < retrievedBidList.size() ; i++ ) {
					
					if ( highestBid.getBidAmount() < retrievedBidList.get( i ).getBidAmount() ) {
						
						highestBid = retrievedBidList.get( i ) ;
						
					}
					
				}
				
				if ( highestBid != null ) {
					
					retBidList.add( highestBid ) ;
					
				}
				
				


			}
			catch ( Exception e ) {

				LOGGER.error( "Exception: {}", e ) ;

			}


		}		


		LOGGER.debug( "EXIT: retrieveWinningBid ()" ) ;

		return retBidList ;

	}	
	
	
	public Boolean deleteBidQueue ( String inputBidQueueName, 
			                        BidQueueSyncService inputBidQueueSyncService ) {

		LOGGER.debug( "ENTER: deleteBidQueue ()" ) ;
		LOGGER.debug( "inputBidQueueName: {}", inputBidQueueName ) ;
		LOGGER.debug( "inputBidQueueSyncService: {}", inputBidQueueSyncService ) ;

		Boolean retStatus = Boolean.valueOf( false ) ;


		synchronized ( inputBidQueueSyncService.getLock( inputBidQueueName ) ) {

			ConnectionFactory connectionFactory = new ConnectionFactory() ;
			connectionFactory.setHost( this.rabbitmqHost ) ;
			connectionFactory.setPort( Integer.valueOf( this.rabbitmqPort ).intValue() ) ;

			try ( Connection connection = connectionFactory.newConnection() ;
				  Channel channel = connection.createChannel() ) {
				
				channel.queueDelete( inputBidQueueName ) ;
				
				retStatus = Boolean.valueOf( true ) ;
				

			}
			catch ( Exception e ) {

				LOGGER.error( "Exception: {}", e ) ;

			}

		}


		LOGGER.debug( "EXIT: deleteBidQueue ()" ) ;

		return retStatus ;

	}	
	
	
	

}
