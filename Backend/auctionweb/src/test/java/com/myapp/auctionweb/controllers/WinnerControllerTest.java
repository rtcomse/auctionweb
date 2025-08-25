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
import com.myapp.auctionweb.models.Winner;
import com.myapp.auctionweb.services.WinnerService;


@WebMvcTest( WinnerController.class )
@WithMockUser
class WinnerControllerTest {
	
	@Autowired
	private MockMvc mockMvc ;
	
	@MockitoBean
	private WinnerService winnerService ;
	
	final String USERNAME_WINNER_1 = "winner1" ;
	final String USERNAME_WINNER_2 = "winner2" ;


	@BeforeEach
	void beforeEachTest () {
		
		Winner winner1 = new Winner() ;
		winner1.setId( Integer.valueOf( 1 ) ) ;
		winner1.setUsername( this.USERNAME_WINNER_1 ) ;
		
		Winner winner2 = new Winner() ;
		winner2.setId( Integer.valueOf( 2 ) ) ;
		winner2.setUsername( this.USERNAME_WINNER_2 ) ;
		
		List<Winner> winnerFindAllList = new ArrayList<Winner>() ;
		winnerFindAllList.add( winner1 ) ;
		winnerFindAllList.add( winner2 ) ;
		
		List<Winner> winnerFindById1List = new ArrayList<Winner>() ;
		winnerFindById1List.add( winner1 ) ;
		
		List<Winner> winnerFindById2List = new ArrayList<Winner>() ;
		winnerFindById2List.add( winner2 ) ;
		
		
		when( this.winnerService.findAll() ).thenReturn( winnerFindAllList ) ;
		when( this.winnerService.findById( winner1.getId() ) ).thenReturn( winnerFindById1List ) ;
		when( this.winnerService.findById( winner2.getId() ) ).thenReturn( winnerFindById2List ) ;
		
		
	}
	
	
	@Test
	void findAllShouldReturnAllWinners() throws Exception {
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/winners" ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Winner> responseWinnerList = objectMapper.readValue(responseJson, new TypeReference<List<Winner>>(){} ) ;

		
		verify( this.winnerService, atLeastOnce() ).findAll() ;
		
		
		assertNotNull( responseWinnerList, "responseWinnerList is Null." ) ;
		
		assertTrue( responseWinnerList.size() == 2, 
				    "responseWinnerList.size() is " + 
				    responseWinnerList.size() + 
		            " (Not 2)." ) ;
		
		assertTrue( responseWinnerList.get( 0 ).getUsername().equals( this.USERNAME_WINNER_1 ), 
				    "responseWinnerList.get( 0 ) is " + 
				    responseWinnerList.get( 0 ).getUsername() + 
				    " (not " + this.USERNAME_WINNER_1 + ")." ) ;
		assertTrue( responseWinnerList.get( 1 ).getUsername().equals( this.USERNAME_WINNER_2 ), 
				    "responseWinnerList.get( 1 ) is " + 
				    responseWinnerList.get( 1 ).getUsername() + 
				    " (not " + this.USERNAME_WINNER_2 + ")." ) ;
		
		
	}
	
	
	@Test
	void findByIdShouldReturnAllWinnersHavingProvidedId() throws Exception {
		
		final Integer PROVIDED_WINNER_ID = Integer.valueOf( 1 ) ;
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/winners/" + PROVIDED_WINNER_ID ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Winner> responseWinnerList = objectMapper.readValue(responseJson, new TypeReference<List<Winner>>(){} ) ;

		
		verify( this.winnerService, atLeastOnce() ).findById( PROVIDED_WINNER_ID ) ;
		
		
		assertNotNull( responseWinnerList, "responseWinnerList is Null." ) ;
		
		assertTrue( responseWinnerList.size() == 1, 
				    "responseWinnerList.size() is " + 
				    responseWinnerList.size() + 
		            " (Not 1)." ) ;
		assertTrue( responseWinnerList.get( 0 ).getUsername().equals( this.USERNAME_WINNER_1 ), 
				    "responseWinnerList.get( 0 ) is " + 
				    responseWinnerList.get( 0 ).getUsername() + 
				    " (not " + this.USERNAME_WINNER_1 + ")." ) ;
		
		
	}
	
	

}
