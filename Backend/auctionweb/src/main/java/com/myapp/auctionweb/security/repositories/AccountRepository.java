package com.myapp.auctionweb.security.repositories;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.myapp.auctionweb.security.models.Account;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;


@Repository
public class AccountRepository {
	
	@PersistenceContext
	private EntityManager entityManager ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( AccountRepository.class ) ;
	
	
	public List<Account> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Account> retAccountList = new ArrayList<Account>() ;
		
		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Account> resultAccountList = session.createQuery( "select account" + 
			                                                       " from Account as account" +
			                                                       " order by account.id asc" , 
			                                                       Account.class )
					                                 .getResultList() ;
			
			
			transaction.commit() ;
			
			retAccountList = resultAccountList ;
			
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
		
		return retAccountList ;
		
	}
	
	
	public List<Account> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Account> retAccountList = new ArrayList<Account>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Account> resultAccountList = session.createQuery( "select account" + 
			                                                       " from Account as account" + 
					                                               " where account.id = :id" , 
					                                               Account.class )
					                           .setParameter( "id" , id )
					                           .getResultList() ;
			
			
			transaction.commit() ;
			
			retAccountList = resultAccountList ;
			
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
		
		return retAccountList ;
		
	}
	
	
	@Transactional( rollbackFor = { Exception.class } )
	public List<Account> findByUsername ( String username ) {
		
		LOGGER.debug( "ENTER: findByUsername ()" ) ;
		LOGGER.debug( "username: {}", username ) ;
		
		List<Account> retAccountList = new ArrayList<Account>() ;
		
		
		try {
			
			CriteriaBuilder criteriaBuilder = this.entityManager.getCriteriaBuilder() ;
			CriteriaQuery<Account> criteriaQuery = criteriaBuilder.createQuery( Account.class ) ;
			
			
			Root<Account> criteriaQueryRootAccount = criteriaQuery.from( Account.class ) ;
			
			criteriaQuery.select( criteriaQueryRootAccount ) ;
			
			criteriaQuery.where( criteriaBuilder.equal( criteriaQueryRootAccount.get( "username" ), username ) ) ;
			
			
			TypedQuery<Account> typedQuery = this.entityManager.createQuery( criteriaQuery ) ;
			
			List<Account> resultAccountList = typedQuery.getResultList() ;
			
			
			
			retAccountList = resultAccountList ;
			
			
		}
		catch ( Exception e ) {
			
			LOGGER.error( "Exception: {}", e ) ;
			
			throw e ;
			
		}
		
		
		
		
		LOGGER.debug( "EXIT: findByUsername ()" ) ;
		
		return retAccountList ;
		
	}

		
	
	public void persist ( Account inputAccount ) {
		
		LOGGER.debug( "ENTER: persist ()" ) ;
		LOGGER.debug( "inputAccount: {}", inputAccount ) ;
		
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			session.persist( inputAccount ) ;
			
			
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
	
	
	
	public List<Account> merge ( Account inputAccount ) {
		
		LOGGER.debug( "ENTER: merge ()" ) ;
		LOGGER.debug( "inputAccount: {}", inputAccount ) ;
		
		List<Account> retAccountList = new ArrayList<Account>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Account> resultAccountList = new ArrayList<Account>() ;
			
			
			Account resultAccount = session.merge( inputAccount ) ;
			
			
			resultAccountList.add( resultAccount ) ;
			
			
			transaction.commit() ;
			
			retAccountList = resultAccountList ;
			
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
		
		return retAccountList ;
		
	}
	
	
	public void remove ( Account inputAccount ) {
		
		LOGGER.debug( "ENTER: remove ()" ) ;
		LOGGER.debug( "inputAccount: {}", inputAccount ) ;
		
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			Account resultAccount = session.merge( inputAccount ) ;
			session.remove( resultAccount ) ;
			
			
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
