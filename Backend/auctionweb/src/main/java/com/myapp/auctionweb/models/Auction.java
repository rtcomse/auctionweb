package com.myapp.auctionweb.models;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table( name = "auction" )
public class Auction {
	
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	@Column( name = "id" )
	private Integer id ;
	
	@Column( name = "status" )
	private String status ;
	
	@Column( name = "closed_reason" )
	private String closedReason ;
	
	@JoinColumn( name = "product_id",
            	 referencedColumnName = "id")
	@OneToOne( fetch = FetchType.EAGER )
	private Product product ;
	
	@JoinColumn( name = "bid_config_id",
            	 referencedColumnName = "id")
	@OneToOne( fetch = FetchType.EAGER )
	private BidConfig bidConfig ;
	
	@JoinColumn( name = "winner_id",
            	 referencedColumnName = "id")
	@OneToOne( fetch = FetchType.EAGER )
	private Winner winner ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( Auction.class ) ;
	
	
	// Getters and Setters:

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public BidConfig getBidConfig() {
		return bidConfig;
	}

	public void setBidConfig(BidConfig bidConfig) {
		this.bidConfig = bidConfig;
	}

	public Winner getWinner() {
		return winner;
	}

	public void setWinner(Winner winner) {
		this.winner = winner;
	}
	
	public String getClosedReason() {
		return closedReason;
	}

	public void setClosedReason(String closedReason) {
		this.closedReason = closedReason;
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
