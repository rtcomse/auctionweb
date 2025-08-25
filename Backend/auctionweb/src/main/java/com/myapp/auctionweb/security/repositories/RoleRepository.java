package com.myapp.auctionweb.security.repositories;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.myapp.auctionweb.security.models.Role;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class RoleRepository {
	
	@PersistenceContext
	private EntityManager entityManager ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( RoleRepository.class ) ;
	
	
	public List<Role> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Role> retRoleList = new ArrayList<Role>() ;
		
		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Role> resultRoleList = session.createQuery( "select role" + 
			                                                 " from Role as role" +
		                                                     " order by role.id asc" , 
					                                         Role.class )
					                           .getResultList() ;
			
			
			transaction.commit() ;
			
			retRoleList = resultRoleList ;
			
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
		
		return retRoleList ;
		
	}
	
	
	public List<Role> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Role> retRoleList = new ArrayList<Role>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Role> resultRoleList = session.createQuery( "select role" + 
			                                                 " from Role as role" + 
					                                         " where role.id = :id" , 
					                                         Role.class )
					                           .setParameter( "id" , id )
					                           .getResultList() ;
			
			
			transaction.commit() ;
			
			retRoleList = resultRoleList ;
			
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
		
		return retRoleList ;
		
	}

}
