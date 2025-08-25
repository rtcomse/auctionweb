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
import com.myapp.auctionweb.models.Auction;
import com.myapp.auctionweb.models.Product;
import com.myapp.auctionweb.rabbitmq.models.Bid;
import com.myapp.auctionweb.rabbitmq.services.BidQueueService;
import com.myapp.auctionweb.rabbitmq.services.BidQueueSyncService;
import com.myapp.auctionweb.security.services.AccountService;
import com.myapp.auctionweb.security.services.RoleService;
import com.myapp.auctionweb.services.AuctionService;
import com.myapp.auctionweb.services.WinnerService;


@WebMvcTest( AuctionController.class )
@WithMockUser
class AuctionControllerTest {
	
	@Autowired
	private MockMvc mockMvc ;
	
	@MockitoBean
	private AuctionService auctionService ;
	@MockitoBean
	private WinnerService winnerService ;
	@MockitoBean
	private BidQueueService bidQueueService ;
	@MockitoBean
	private BidQueueSyncService bidQueueSyncService ;
	
	@MockitoBean
	private RoleService roleService ;
	@MockitoBean
	private AccountService accountService ;
	
	final String AUCTION_STATUS_OPENED = "OPENED" ;
	final String AUCTION_STATUS_CLOSED = "CLOSED" ;
	final String AUCTION_STATUS_CLOSED_REASON_NEXT_BID_TIMEOUT = "NEXT-BID-TIMEOUT" ;
	final String AUCTION_STATUS_CLOSED_REASON_MAX_NUM_BIDS = "MAX-NUM-BIDS" ;
	
	final String PRODUCT_1_NAME = "product1" ;
	
	final Integer PRODUCT_1_BID_1_AMOUNT = Integer.valueOf( 2000 ) ;
	final Integer PRODUCT_1_BID_2_AMOUNT = Integer.valueOf( 3000 ) ;
	
	

	@BeforeEach
	void beforeEachTest () {
		
		Auction auction1 = new Auction() ;
		auction1.setId( Integer.valueOf( 1 ) ) ;
		auction1.setStatus( this.AUCTION_STATUS_OPENED ) ;
		Product product1 = new Product() ;
		product1.setId( Integer.valueOf( 1 ) ) ;
		product1.setName( PRODUCT_1_NAME ) ;
		auction1.setProduct( product1 ) ;
		
		Auction auction2 = new Auction() ;
		auction2.setId( Integer.valueOf( 2 ) ) ;
		
		List<Auction> auctionFindAllList = new ArrayList<Auction>() ;
		auctionFindAllList.add( auction1 ) ;
		auctionFindAllList.add( auction2 ) ;
		
		List<Auction> auctionFindById1List = new ArrayList<Auction>() ;
		auctionFindById1List.add( auction1 ) ;
		
		List<Auction> auctionFindById2List = new ArrayList<Auction>() ;
		auctionFindById2List.add( auction2 ) ;
		
		String product1Lock = new String( product1.getName() ) ;
		
		List<Bid> product1BidList = new ArrayList<Bid>() ;
		
		Bid product1Bid1 = new Bid() ;
		product1Bid1.setBidAmount( this.PRODUCT_1_BID_1_AMOUNT ) ;
		
		List<Bid> product1Bid1List = new ArrayList<>() ;
		product1Bid1List.add( product1Bid1 ) ;
		
		Bid product1Bid2 = new Bid() ;
		product1Bid2.setBidAmount( this.PRODUCT_1_BID_2_AMOUNT ) ;
		
		List<Bid> product1Bid2List = new ArrayList<>() ;
		product1Bid2List.add( product1Bid2 ) ;
		
		product1BidList.add( product1Bid1 ) ;
		product1BidList.add( product1Bid2 ) ;
		
		
		when( this.auctionService.findAll() ).thenReturn( auctionFindAllList ) ;
		when( this.auctionService.findById( auction1.getId() ) ).thenReturn( auctionFindById1List ) ;
		when( this.auctionService.findById( auction2.getId() ) ).thenReturn( auctionFindById2List ) ;
		
		when( this.auctionService.merge( auction1 ) ).thenReturn( auctionFindById1List ) ;
		when( this.auctionService.merge( auction2 ) ).thenReturn( auctionFindById2List ) ;
		
		when( this.bidQueueSyncService.getLock( product1.getName() ) ).thenReturn( product1Lock ) ;
		
		when( this.bidQueueService.retrieveBidHistory( product1.getName(), this.bidQueueSyncService ) )
		.thenReturn( product1BidList ) ;
		when( this.bidQueueService.retrieveWinningBid( product1.getName() , this.bidQueueSyncService ) )
		.thenReturn( product1Bid2List ) ;
		
		
	}
	
	
	@Test
	void findAllShouldReturnAllAuctions() throws Exception {
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/auctions" ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Auction> responseAuctionList = objectMapper.readValue(responseJson, new TypeReference<List<Auction>>(){} ) ;

		
		verify( this.auctionService, atLeastOnce() ).findAll() ;
		
		
		assertNotNull( responseAuctionList, "responseAuctionList is Null." ) ;
		
		assertTrue( responseAuctionList.size() == 2, 
				    "responseAuctionList.size() is " + 
				    responseAuctionList.size() + 
		            " (Not 2)." ) ;
		
		assertTrue( responseAuctionList.get( 0 ).getId().equals( Integer.valueOf( 1 ) ), 
				    "responseAuctionList.get( 0 ) is " + 
				    responseAuctionList.get( 0 ).getId() + 
				    " (not " + Integer.valueOf( 1 ) + ")." ) ;
		assertTrue( responseAuctionList.get( 1 ).getId().equals( Integer.valueOf( 2 ) ), 
				    "responseAuctionList.get( 1 ) is " + 
				    responseAuctionList.get( 1 ).getId() + 
				    " (not " + Integer.valueOf( 2 ) + ")." ) ;
		
		
	}
	
	
	@Test
	void findByIdShouldReturnAllAuctionsHavingProvidedId() throws Exception {
		
		final Integer PROVIDED_AUCTION_ID = Integer.valueOf( 1 ) ;
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/auctions/" + PROVIDED_AUCTION_ID ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Auction> responseAuctionList = objectMapper.readValue(responseJson, new TypeReference<List<Auction>>(){} ) ;

		
		verify( this.auctionService, atLeastOnce() ).findById( PROVIDED_AUCTION_ID ) ;
		
		
		assertNotNull( responseAuctionList, "responseAuctionList is Null." ) ;
		
		assertTrue( responseAuctionList.size() == 1, 
				    "responseAuctionList.size() is " + 
				    responseAuctionList.size() + 
		            " (Not 1)." ) ;
		assertTrue( responseAuctionList.get( 0 ).getId().equals( PROVIDED_AUCTION_ID ), 
				    "responseAuctionList.get( 0 ) is " + 
				    responseAuctionList.get( 0 ).getId() + 
				    " (not " + PROVIDED_AUCTION_ID + ")." ) ;
		
		
	}
	
	
	@Test
	void refreshShouldReturnBidListForAuctionHavingProvidedId() throws Exception {
		
		final Integer PROVIDED_AUCTION_ID = Integer.valueOf( 1 ) ;
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/auctions/" + PROVIDED_AUCTION_ID + "/refresh" ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Bid> responseBidList = objectMapper.readValue(responseJson, new TypeReference<List<Bid>>(){} ) ;

		
		verify( this.auctionService, atLeastOnce() ).findById( PROVIDED_AUCTION_ID ) ;
		verify( this.bidQueueSyncService, atLeastOnce() ).getLock( this.PRODUCT_1_NAME ) ;
		verify( this.bidQueueService, atLeastOnce() ).retrieveBidHistory( this.PRODUCT_1_NAME , this.bidQueueSyncService ) ;
		
		
		assertNotNull( responseBidList, "responseBidList is Null." ) ;
		
		assertTrue( responseBidList.size() == 2, 
				    "responseBidList.size() is " + 
				    responseBidList.size() + 
		            " (Not 2)." ) ;
		assertTrue( responseBidList.get( 0 ).getBidAmount().equals( this.PRODUCT_1_BID_1_AMOUNT ), 
				    "responseBidList.get( 0 ) is " + 
				    responseBidList.get( 0 ).getBidAmount() + 
				    " (not " + this.PRODUCT_1_BID_1_AMOUNT + ")." ) ;
		assertTrue( responseBidList.get( 1 ).getBidAmount().equals( this.PRODUCT_1_BID_2_AMOUNT ), 
			    	"responseBidList.get( 1 ) is " + 
			    	responseBidList.get( 1 ).getBidAmount() + 
			    	" (not " + this.PRODUCT_1_BID_2_AMOUNT + ")." ) ;
		
		
	}
	
	
	@Test
	void closeNextBidTimeoutShouldReturnAuctionWithStatusClosedForAuctionHavingProvidedId() throws Exception {
		
		final Integer PROVIDED_AUCTION_ID = Integer.valueOf( 1 ) ;
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/auctions/" + PROVIDED_AUCTION_ID + "/close/next_bid_timeout" ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Auction> responseAuctionList = objectMapper.readValue(responseJson, new TypeReference<List<Auction>>(){} ) ;

		
		verify( this.auctionService, atLeastOnce() ).findById( PROVIDED_AUCTION_ID ) ;
		verify( this.bidQueueSyncService, atLeastOnce() ).getLock( this.PRODUCT_1_NAME ) ;
		verify( this.bidQueueService, atLeastOnce() ).retrieveWinningBid( this.PRODUCT_1_NAME , this.bidQueueSyncService ) ;
		
		
		assertNotNull( responseAuctionList, "responseAuctionList is Null." ) ;
		
		assertTrue( responseAuctionList.size() == 1, 
				    "responseAuctionList.size() is " + 
				    responseAuctionList.size() + 
		            " (Not 1)." ) ;
		assertTrue( responseAuctionList.get( 0 ).getId().equals( PROVIDED_AUCTION_ID ), 
				    "responseAuctionList.get( 0 ) is " + 
				    responseAuctionList.get( 0 ).getId() + 
				    " (not " + PROVIDED_AUCTION_ID + ")." ) ;
		assertTrue( responseAuctionList.get( 0 ).getStatus().equals( this.AUCTION_STATUS_CLOSED ), 
			    	"responseAuctionList.get( 0 ).getStatus() is " + 
			    	responseAuctionList.get( 0 ).getStatus() + 
			    	" (not " + this.AUCTION_STATUS_CLOSED + ")." ) ;
		assertTrue( responseAuctionList.get( 0 ).getClosedReason().equals( this.AUCTION_STATUS_CLOSED_REASON_NEXT_BID_TIMEOUT ), 
		    		"responseAuctionList.get( 0 ).getClosedReason() is " + 
		    		responseAuctionList.get( 0 ).getClosedReason() + 
		    		" (not " + this.AUCTION_STATUS_CLOSED_REASON_NEXT_BID_TIMEOUT + ")." ) ;
		
		
	}
	
	
	@Test
	void closeMaxNumBidsShouldReturnAuctionWithStatusClosedForAuctionHavingProvidedId() throws Exception {
		
		final Integer PROVIDED_AUCTION_ID = Integer.valueOf( 1 ) ;
		
		MvcResult mvcResult = this.mockMvc.perform( get( "/auctions/" + PROVIDED_AUCTION_ID + "/close/max_num_bids" ) )
				                          .andDo( print() )
		                                  .andExpect( status().isOk() )
		                                  .andReturn() ;
		
		String responseJson = mvcResult.getResponse().getContentAsString() ;
		
		ObjectMapper objectMapper = new ObjectMapper() ;
		
		List<Auction> responseAuctionList = objectMapper.readValue(responseJson, new TypeReference<List<Auction>>(){} ) ;

		
		verify( this.auctionService, atLeastOnce() ).findById( PROVIDED_AUCTION_ID ) ;
		verify( this.bidQueueSyncService, atLeastOnce() ).getLock( this.PRODUCT_1_NAME ) ;
		verify( this.bidQueueService, atLeastOnce() ).retrieveWinningBid( this.PRODUCT_1_NAME , this.bidQueueSyncService ) ;
		
		
		assertNotNull( responseAuctionList, "responseAuctionList is Null." ) ;
		
		assertTrue( responseAuctionList.size() == 1, 
				    "responseAuctionList.size() is " + 
				    responseAuctionList.size() + 
		            " (Not 1)." ) ;
		assertTrue( responseAuctionList.get( 0 ).getId().equals( PROVIDED_AUCTION_ID ), 
				    "responseAuctionList.get( 0 ) is " + 
				    responseAuctionList.get( 0 ).getId() + 
				    " (not " + PROVIDED_AUCTION_ID + ")." ) ;
		assertTrue( responseAuctionList.get( 0 ).getStatus().equals( this.AUCTION_STATUS_CLOSED ), 
			    	"responseAuctionList.get( 0 ).getStatus() is " + 
			    	responseAuctionList.get( 0 ).getStatus() + 
			    	" (not " + this.AUCTION_STATUS_CLOSED + ")." ) ;
		assertTrue( responseAuctionList.get( 0 ).getClosedReason().equals( this.AUCTION_STATUS_CLOSED_REASON_MAX_NUM_BIDS ), 
		    		"responseAuctionList.get( 0 ).getClosedReason() is " + 
		    		responseAuctionList.get( 0 ).getClosedReason() + 
		    		" (not " + this.AUCTION_STATUS_CLOSED_REASON_MAX_NUM_BIDS + ")." ) ;
		
		
	}

	

}
