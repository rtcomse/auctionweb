package com.myapp.auctionweb.controllers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.myapp.auctionweb.models.Product;
import com.myapp.auctionweb.services.ProductService;


@WebMvcTest( ProductController.class )
@WithMockUser
class ProductControllerTest {
	
	@Autowired
	private MockMvc mockMvc ;
	
	@MockitoBean
	private ProductService productService ;
	
	final String NAME_PRODUCT_1 = "product1" ;
	final String NAME_PRODUCT_2 = "product2" ;

	
	@BeforeEach
	void beforeEachTest () {
		
		Product product1 = new Product() ;
		product1.setId( Integer.valueOf( 1 ) ) ;
		product1.setName( NAME_PRODUCT_1 ) ;
		
		Product product2 = new Product() ;
		product2.setId( Integer.valueOf( 2 ) ) ;
		product2.setName( NAME_PRODUCT_2 ) ;
		
		List<Product> productFindAllList = new ArrayList<Product>() ;
		productFindAllList.add( product1 ) ;
		productFindAllList.add( product2 ) ;
		
		List<Product> productFindById1List = new ArrayList<Product>() ;
		productFindById1List.add( product1 ) ;
		
		List<Product> productFindById2List = new ArrayList<Product>() ;
		productFindById2List.add( product2 ) ;
		
		
		when( this.productService.findAll() ).thenReturn( productFindAllList ) ;
		when( this.productService.findById( product1.getId() ) ).thenReturn( productFindById1List ) ;
		when( this.productService.findById( product2.getId() ) ).thenReturn( productFindById2List ) ;
		
		
	}
	
	
	@Test
	void findAllShouldReturnAllProducts() throws Exception {
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/products" ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Product> responseProductList = objectMapper.readValue(responseJson, new TypeReference<List<Product>>(){} ) ;

		
		verify( this.productService, atLeastOnce() ).findAll() ;
		
		
		assertNotNull( responseProductList, "responseProductList is Null." ) ;
		
		assertTrue( responseProductList.size() == 2, 
				    "responseProductList.size() is " + 
				    responseProductList.size() + 
		            " (Not 2)." ) ;
		
		assertTrue( responseProductList.get( 0 ).getName().equals( this.NAME_PRODUCT_1 ), 
				    "responseProductList.get( 0 ) is " + 
				    responseProductList.get( 0 ).getName() + 
				    " (not " + this.NAME_PRODUCT_1 + ")." ) ;
		assertTrue( responseProductList.get( 1 ).getName().equals( this.NAME_PRODUCT_2 ), 
				    "responseProductList.get( 1 ) is " + 
				    responseProductList.get( 1 ).getName() + 
				    " (not " + this.NAME_PRODUCT_2 + ")." ) ;
		
		
	}
	
	
	@Test
	void findByIdShouldReturnAllProductsHavingProvidedId() throws Exception {
		
		final Integer PROVIDED_PRODUCT_ID = Integer.valueOf( 1 ) ;
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/products/" + PROVIDED_PRODUCT_ID ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Product> responseProductList = objectMapper.readValue(responseJson, new TypeReference<List<Product>>(){} ) ;

		
		verify( this.productService, atLeastOnce() ).findById( PROVIDED_PRODUCT_ID ) ;
		
		
		assertNotNull( responseProductList, "responseProductList is Null." ) ;
		
		assertTrue( responseProductList.size() == 1, 
				    "responseProductList.size() is " + 
				    responseProductList.size() + 
		            " (Not 1)." ) ;
		assertTrue( responseProductList.get( 0 ).getName().equals( this.NAME_PRODUCT_1 ), 
				    "responseProductList.get( 0 ) is " + 
				    responseProductList.get( 0 ).getName() + 
				    " (not " + this.NAME_PRODUCT_1 + ")." ) ;
		
		
	}
	
	

}
