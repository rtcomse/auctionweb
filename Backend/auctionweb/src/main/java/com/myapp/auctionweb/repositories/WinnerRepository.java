package com.myapp.auctionweb.repositories;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.myapp.auctionweb.models.Winner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class WinnerRepository {
	
	@PersistenceContext
	private EntityManager entityManager ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( WinnerRepository.class ) ;
	
	
	public List<Winner> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		
		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Winner> resultWinnerList = session.createQuery( "select winner" + 
			                                                     " from Winner as winner" +
			                                                     " order by winner.id asc" , 
			                                                     Winner.class )
					                               .getResultList() ;
			
			
			transaction.commit() ;
			
			retWinnerList = resultWinnerList ;
			
			
			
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
		
		return retWinnerList ;
		
	}
	
	
	public List<Winner> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Winner> resultWinnerList = session.createQuery( "select winner" + 
			                                                     " from Winner as winner" + 
					                                             " where winner.id = :id" , 
					                                             Winner.class )
					                           .setParameter( "id" , id )
					                           .getResultList() ;
			
			
			transaction.commit() ;
			
			retWinnerList = resultWinnerList ;
			
			
			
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
		
		return retWinnerList ;
		
	}
	
	
	public void persist ( Winner inputWinner ) {
		
		LOGGER.debug( "ENTER: persist ()" ) ;
		LOGGER.debug( "inputWinner: {}", inputWinner ) ;
		
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			session.persist( inputWinner ) ;
			
			
			transaction.commit() ;
			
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
		
		
		
		
		LOGGER.debug( "EXIT: persist ()" ) ;
		
		return ;
		
	}	
	
	
	
	public List<Winner> merge ( Winner inputWinner ) {
		
		LOGGER.debug( "ENTER: merge ()" ) ;
		LOGGER.debug( "inputWinner: {}", inputWinner ) ;
		
		List<Winner> retWinnerList = new ArrayList<Winner>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Winner> resultWinnerList = new ArrayList<Winner>() ;
			
			
			Winner resultWinner = session.merge( inputWinner ) ;
			
			
			resultWinnerList.add( resultWinner ) ;
			
			
			transaction.commit() ;
			
			retWinnerList = resultWinnerList ;
			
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
		
		return retWinnerList ;
		
	}
	
	
	public void remove ( Winner inputWinner ) {
		
		LOGGER.debug( "ENTER: remove ()" ) ;
		LOGGER.debug( "inputWinner: {}", inputWinner ) ;
		
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			Winner resultWinner = session.merge( inputWinner ) ;
			session.remove( resultWinner ) ;
			
			
			transaction.commit() ;
			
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
		
		
		
		
		LOGGER.debug( "EXIT: remove ()" ) ;
		
		return ;
		
	}	
		
	
	
	


}
