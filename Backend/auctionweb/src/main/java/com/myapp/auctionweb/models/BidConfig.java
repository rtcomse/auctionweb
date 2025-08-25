package com.myapp.auctionweb.models;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table( name = "bid_config" )
public class BidConfig {
	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	@Column( name = "id" )
	private Integer id ;
	
	@Column( name = "next_bid_timeout" )
	private Integer nextBidTimeout ;
	
	@Column( name = "max_num_bids" )
	private Integer maxNumBids ;
	
	@Column( name = "starting_bid" )
	private Integer startingBid ;
	
	@Column( name = "bid_increment" )
	private Integer bidIncrement ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( BidConfig.class ) ;
	
	
	// Getters and Setters:

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getNextBidTimeout() {
		return nextBidTimeout;
	}

	public void setNextBidTimeout(Integer nextBidTimeout) {
		this.nextBidTimeout = nextBidTimeout;
	}

	public Integer getMaxNumBids() {
		return maxNumBids;
	}

	public void setMaxNumBids(Integer maxNumBids) {
		this.maxNumBids = maxNumBids;
	}
	
	public Integer getStartingBid() {
		return startingBid;
	}

	public void setStartingBid(Integer startingBid) {
		this.startingBid = startingBid;
	}

	public Integer getBidIncrement() {
		return bidIncrement;
	}

	public void setBidIncrement(Integer bidIncrement) {
		this.bidIncrement = bidIncrement;
	}
	
	
	// Method: toString():
	
	public String toString () {
		
		String retString = "" ;
		
		try {
			
			ObjectMapper objectMapper = new ObjectMapper() ;
			
			String stringJson = objectMapper.writeValueAsString( this ) ;
			
			
			retString = stringJson ;
			
		} 
		catch ( Exception e ) { 
			
			LOGGER.error( "Exception: {}", e ) ;
			
		}
		
		
		
		return retString ;
		
	}
	
	

}
