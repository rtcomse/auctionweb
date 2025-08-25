package com.myapp.auctionweb.repositories;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.myapp.auctionweb.models.BidConfig;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class BidConfigRepository {
	
	@PersistenceContext
	private EntityManager entityManager ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( BidConfigRepository.class ) ;
	
	
	public List<BidConfig> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<BidConfig> retBidConfigList = new ArrayList<BidConfig>() ;
		
		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<BidConfig> resultBidConfigList = session.createQuery( "select bidConfig" + 
			                                                           " from BidConfig as bidConfig" +
				                                                       " order by bidConfig.id asc" , 
			                                                           BidConfig.class )
					                                     .getResultList() ;
			
			
			transaction.commit() ;
			
			retBidConfigList = resultBidConfigList ;
			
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
		
		return retBidConfigList ;
		
	}
	
	
	public List<BidConfig> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<BidConfig> retBidConfigList = new ArrayList<BidConfig>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<BidConfig> resultBidConfigList = session.createQuery( "select bidConfig" + 
			                                                           " from BidConfig as bidConfig" + 
					                                                   " where bidConfig.id = :id" , 
					                                                   BidConfig.class )
					                                     .setParameter( "id" , id )
					                                     .getResultList() ;
			
			
			transaction.commit() ;
			
			retBidConfigList = resultBidConfigList ;
			
			
			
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
		
		return retBidConfigList ;
		
	}


}
