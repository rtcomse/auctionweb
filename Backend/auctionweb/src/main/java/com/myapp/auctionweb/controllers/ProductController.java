package com.myapp.auctionweb.controllers;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.auctionweb.models.Product;
import com.myapp.auctionweb.services.ProductService;


@RestController
public class ProductController {
	
	@Autowired
	private ProductService productService ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( ProductController.class ) ;
	
	
	@GetMapping( "/products" )
	public List<Product> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Product> retProductList = new ArrayList<Product>() ;
		
		
		retProductList = this.productService.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retProductList ;
		
	}
	
	
	@GetMapping( "/products/{productId}" )
	public List<Product> findById ( @PathVariable Integer productId ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "productId: {}", productId ) ;
		
		List<Product> retProductList = new ArrayList<Product>() ;
		
		
		retProductList = this.productService.findById( productId ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retProductList ;
		
	}


}
