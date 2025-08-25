package com.myapp.auctionweb.repositories;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.myapp.auctionweb.models.Auction;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class AuctionRepository {
	
	@PersistenceContext
	private EntityManager entityManager ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( AuctionRepository.class ) ;
	
	
	public List<Auction> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Auction> resultAuctionList = session.createQuery( "select auction" + 
			                                                       " from Auction as auction" +
			                                                       " order by auction.id asc" , 
			                                                       Auction.class )
					                                 .getResultList() ;
			
			
			transaction.commit() ;
			
			retAuctionList = resultAuctionList ;
			
		}
		catch ( Exception e ) {
			
			LOGGER.error( "Exception: {}", e ) ;
			
			if ( transaction != null ) {
				
				transaction.rollback() ;
				
			}
			
			throw e ;
			
		}
		finally {
			
			session.close() ;
			
		}
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retAuctionList ;
		
	}
	
	
	public List<Auction> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Auction> resultAuctionList = session.createQuery( "select auction" + 
			                                                       " from Auction as auction" + 
					                                               " where auction.id = :id" , 
					                                               Auction.class )
					                                 .setParameter( "id" , id )
					                                 .getResultList() ;
			
			
			transaction.commit() ;
			
			retAuctionList = resultAuctionList ;
			
		}
		catch ( Exception e ) {
			
			LOGGER.error( "Exception: {}", e ) ;
			
			if ( transaction != null ) {
				
				transaction.rollback() ;
				
			}
			
			throw e ;
			
		}
		finally {
			
			session.close() ;
			
		}
		
		
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retAuctionList ;
		
	}
	
	
	public List<Auction> merge ( Auction inputAuction ) {
		
		LOGGER.debug( "ENTER: merge ()" ) ;
		LOGGER.debug( "inputAuction: {}", inputAuction ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Auction> resultAuctionList = new ArrayList<Auction>() ;
			
			
			Auction resultAuction = session.merge( inputAuction ) ;
			
			
			resultAuctionList.add( resultAuction ) ;
			
			
			transaction.commit() ;
			
			retAuctionList = resultAuctionList ;
			
		}
		catch ( Exception e ) {
			
			LOGGER.error( "Exception: {}", e ) ;
			
			if ( transaction != null ) {
				
				transaction.rollback() ;
				
			}
			
			throw e ;
			
		}
		finally {
			
			session.close() ;
			
		}
		
		
		
		
		LOGGER.debug( "EXIT: merge ()" ) ;
		
		return retAuctionList ;
		
	}	
	


}
