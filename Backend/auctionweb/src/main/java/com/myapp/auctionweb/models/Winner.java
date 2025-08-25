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
@Table( name = "winner" )
public class Winner {
	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	@Column( name = "id" )
	private Integer id ;
	
	@Column( name = "username" )
	private String username ;
	
	@Column( name = "bid" )
	private Integer bid ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( Winner.class ) ;
	
	
	// Getters and Setters:

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Integer getBid() {
		return bid;
	}

	public void setBid(Integer bid) {
		this.bid = bid;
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
