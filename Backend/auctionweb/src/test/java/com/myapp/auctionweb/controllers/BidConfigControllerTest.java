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
import com.myapp.auctionweb.models.BidConfig;
import com.myapp.auctionweb.services.BidConfigService;


@WebMvcTest( BidConfigController.class )
@WithMockUser
class BidConfigControllerTest {
	
	@Autowired
	private MockMvc mockMvc ;
	
	@MockitoBean
	private BidConfigService bidConfigService ;
	
	
	@BeforeEach
	void beforeEachTest () {
		
		BidConfig bidConfig1 = new BidConfig() ;
		bidConfig1.setId( Integer.valueOf( 1 ) ) ;
		
		BidConfig bidConfig2 = new BidConfig() ;
		bidConfig2.setId( Integer.valueOf( 2 ) ) ;
		
		List<BidConfig> bidConfigFindAllList = new ArrayList<BidConfig>() ;
		bidConfigFindAllList.add( bidConfig1 ) ;
		bidConfigFindAllList.add( bidConfig2 ) ;
		
		List<BidConfig> bidConfigFindById1List = new ArrayList<BidConfig>() ;
		bidConfigFindById1List.add( bidConfig1 ) ;
		
		List<BidConfig> bidConfigFindById2List = new ArrayList<BidConfig>() ;
		bidConfigFindById2List.add( bidConfig2 ) ;
		
		
		when( this.bidConfigService.findAll() ).thenReturn( bidConfigFindAllList ) ;
		when( this.bidConfigService.findById( bidConfig1.getId() ) ).thenReturn( bidConfigFindById1List ) ;
		when( this.bidConfigService.findById( bidConfig2.getId() ) ).thenReturn( bidConfigFindById2List ) ;
		
		
	}
	
	
	@Test
	void findAllShouldReturnAllBidConfigs() throws Exception {
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/bid_configs" ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<BidConfig> responseBidConfigList = objectMapper.readValue(responseJson, new TypeReference<List<BidConfig>>(){} ) ;

		
		verify( this.bidConfigService, atLeastOnce() ).findAll() ;
		
		
		assertNotNull( responseBidConfigList, "responseBidConfigList is Null." ) ;
		
		assertTrue( responseBidConfigList.size() == 2, 
				    "responseBidConfigList.size() is " + 
				    responseBidConfigList.size() + 
		            " (Not 2)." ) ;
		
		assertTrue( responseBidConfigList.get( 0 ).getId().equals( Integer.valueOf( 1 ) ), 
				    "responseBidConfigList.get( 0 ) is " + 
				    responseBidConfigList.get( 0 ).getId() + 
				    " (not " + Integer.valueOf( 1 ) + ")." ) ;
		assertTrue( responseBidConfigList.get( 1 ).getId().equals( Integer.valueOf( 2 ) ), 
				    "responseBidConfigList.get( 1 ) is " + 
				    responseBidConfigList.get( 1 ).getId() + 
				    " (not " + Integer.valueOf( 2 ) + ")." ) ;
		
		
	}
	
	
	@Test
	void findByIdShouldReturnAllBidConfigsHavingProvidedId() throws Exception {
		
		final Integer PROVIDED_BID_CONFIG_ID = Integer.valueOf( 1 ) ;
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/bid_configs/" + PROVIDED_BID_CONFIG_ID ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<BidConfig> responseBidConfigList = objectMapper.readValue(responseJson, new TypeReference<List<BidConfig>>(){} ) ;

		
		verify( this.bidConfigService, atLeastOnce() ).findById( PROVIDED_BID_CONFIG_ID ) ;
		
		
		assertNotNull( responseBidConfigList, "responseBidConfigList is Null." ) ;
		
		assertTrue( responseBidConfigList.size() == 1, 
				    "responseBidConfigList.size() is " + 
				    responseBidConfigList.size() + 
		            " (Not 1)." ) ;
		assertTrue( responseBidConfigList.get( 0 ).getId().equals( PROVIDED_BID_CONFIG_ID ), 
				    "responseBidConfigList.get( 0 ) is " + 
				    responseBidConfigList.get( 0 ).getId() + 
				    " (not " + PROVIDED_BID_CONFIG_ID + ")." ) ;
		
		
	}
	

	

}
