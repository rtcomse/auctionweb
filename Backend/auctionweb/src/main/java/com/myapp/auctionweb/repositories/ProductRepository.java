package com.myapp.auctionweb.repositories;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.myapp.auctionweb.models.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class ProductRepository {
	
	@PersistenceContext
	private EntityManager entityManager ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( ProductRepository.class ) ;
	
	
	public List<Product> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Product> retProductList = new ArrayList<Product>() ;
		
		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Product> resultProductList = session.createQuery( "select product" + 
			                                                       " from Product as product" +
			                                                       " order by product.id asc" , 
			                                                       Product.class )
					                                 .getResultList() ;
			
			
			transaction.commit() ;
			
			retProductList = resultProductList ;
			
			
			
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
		
		return retProductList ;
		
	}
	
	
	public List<Product> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Product> retProductList = new ArrayList<Product>() ;
		

		Session session = this.entityManager.unwrap( Session.class ) ;
		
		Transaction transaction = null ;
		
		
		try {
			
			transaction = session.beginTransaction() ;
			
			
			List<Product> resultProductList = session.createQuery( "select product" + 
			                                                       " from Product as product" + 
					                                               " where product.id = :id" , 
					                                               Product.class )
					                                 .setParameter( "id" , id )
					                                 .getResultList() ;
			
			
			transaction.commit() ;
			
			retProductList = resultProductList ;
			
			
			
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
		
		return retProductList ;
		
	}


}
