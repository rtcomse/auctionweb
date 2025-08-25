package com.myapp.auctionweb.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myapp.auctionweb.models.Product;
import com.myapp.auctionweb.repositories.ProductRepository;


@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( ProductService.class ) ;
	
	
	public List<Product> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Product> retProductList = new ArrayList<Product>() ;
		
		
		retProductList = this.productRepository.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retProductList ;
		
	}
	
	
	public List<Product> findById ( Integer id ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "id: {}", id ) ;
		
		List<Product> retProductList = new ArrayList<Product>() ;
		
		
		retProductList = this.productRepository.findById( id ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retProductList ;
		
	}
	


}
