package com.myapp.auctionweb.controllers;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.auctionweb.models.Auction;
import com.myapp.auctionweb.models.Winner;
import com.myapp.auctionweb.rabbitmq.models.Bid;
import com.myapp.auctionweb.rabbitmq.services.BidQueueService;
import com.myapp.auctionweb.rabbitmq.services.BidQueueSyncService;
import com.myapp.auctionweb.security.models.Account;
import com.myapp.auctionweb.security.models.Role;
import com.myapp.auctionweb.security.services.AccountService;
import com.myapp.auctionweb.security.services.RoleService;
import com.myapp.auctionweb.services.AuctionService;
import com.myapp.auctionweb.services.WinnerService;


@RestController
public class AuctionController {
	
	@Autowired
	private AuctionService auctionService ;
	@Autowired
	private WinnerService winnerService ;
	@Autowired
	private BidQueueService bidQueueService ;
	@Autowired
	private BidQueueSyncService bidQueueSyncService ;
	
	@Autowired
	private RoleService roleService ;
	@Autowired
	private AccountService accountService ;
	
	
	// LOGGER
	private static final Logger LOGGER = LoggerFactory.getLogger( AuctionController.class ) ;
	
	
	@GetMapping( "/auctions" )
	public List<Auction> findAll () {
		
		LOGGER.debug( "ENTER: findAll ()" ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		retAuctionList = this.auctionService.findAll() ;
		
		
		LOGGER.debug( "EXIT: findAll ()" ) ;
		
		return retAuctionList ;
		
	}
	
	
	@GetMapping( "/auctions/{auctionId}" )
	public List<Auction> findById ( @PathVariable Integer auctionId ) {
		
		LOGGER.debug( "ENTER: findById ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		retAuctionList = this.auctionService.findById( auctionId ) ;
		
		
		LOGGER.debug( "EXIT: findById ()" ) ;
		
		return retAuctionList ;
		
	}
	
	
	@GetMapping( "/auctions/{auctionId}/init" )
	public List<Auction> init ( @PathVariable Integer auctionId ) {
		
		LOGGER.debug( "ENTER: init ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;
		
		if ( matchedAuctionList.size() == 0 ) {
			
			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: init ()" ) ;
			
			return retAuctionList ;
			
		}
		
		Auction matchedAuction = matchedAuctionList.getFirst() ;
		
		final String STATUS_OPENED = "OPENED" ;
		
		if ( !( matchedAuction.getStatus().equals( STATUS_OPENED ) ) ) {
			
			String matchedQueueName = matchedAuction.getProduct().getName() ;
			
			synchronized ( this.bidQueueSyncService.getLock( matchedQueueName ) ) {
				
				matchedAuction.setStatus( STATUS_OPENED ) ;
				matchedAuction.setClosedReason( null ) ;
				
				
				if ( matchedAuction.getWinner() != null ) {

					Winner matchedAuctionWinner = matchedAuction.getWinner() ;
					
					matchedAuction.setWinner( null ) ;
					
					this.winnerService.remove( matchedAuctionWinner ) ;
					

				}

				
				List<Auction> resultAuction = this.auctionService.merge( matchedAuction ) ;
				
				this.bidQueueService.deleteBidQueue( matchedQueueName, this.bidQueueSyncService ) ;
				
				
				retAuctionList.add( resultAuction.getFirst() ) ;
				
			}
			
		}
		else {
			
			retAuctionList.add( matchedAuction ) ;
			
		}
		
		
		
		LOGGER.debug( "EXIT: init ()" ) ;
		
		return retAuctionList ;
		
	}	
	
	
	@GetMapping( "/auctions/{auctionId}/refresh" )
	public List<Bid> refresh ( @PathVariable Integer auctionId ) {
		
		LOGGER.debug( "ENTER: refresh ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		
		List<Bid> retBidList = new ArrayList<Bid>() ;
		
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;
		
		if ( matchedAuctionList.size() == 0 ) {
			
			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: refresh ()" ) ;
			
			return retBidList ;
			
		}
		
		Auction matchedAuction = matchedAuctionList.getFirst() ;
		
		String matchedQueueName = matchedAuction.getProduct().getName() ;
		
		synchronized ( this.bidQueueSyncService.getLock( matchedQueueName ) ) {
			
			retBidList = this.bidQueueService.retrieveBidHistory( matchedQueueName, this.bidQueueSyncService ) ;
			
		}
		
		
		LOGGER.debug( "EXIT: refresh ()" ) ;
		
		return retBidList ;
		
	}		
	
	
	@GetMapping( "/auctions/{auctionId}/close/next_bid_timeout" )
	public List<Auction> closeNextBidTimeout ( @PathVariable Integer auctionId ) {
		
		LOGGER.debug( "ENTER: closeNextBidTimeout ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;
		
		if ( matchedAuctionList.size() == 0 ) {
			
			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: closeNextBidTimeout ()" ) ;
			
			return retAuctionList ;
			
		}
		
		Auction matchedAuction = matchedAuctionList.getFirst() ;
		
		final String STATUS_CLOSED = "CLOSED" ;
		final String CLOSED_REASON = "NEXT-BID-TIMEOUT" ;
		
		if ( !( matchedAuction.getStatus().equals( STATUS_CLOSED ) ) ) {
			
			String matchedQueueName = matchedAuction.getProduct().getName() ;
			
			synchronized ( this.bidQueueSyncService.getLock( matchedQueueName ) ) {
				
				matchedAuction.setStatus( STATUS_CLOSED ) ;
				matchedAuction.setClosedReason( CLOSED_REASON ) ;
				
				if ( matchedAuction.getWinner() != null ) {

					Winner matchedAuctionWinner = matchedAuction.getWinner() ;
					
					this.winnerService.remove( matchedAuctionWinner ) ;

				}

				matchedAuction.setWinner( null ) ;
				
				List<Bid> winningBidList = this.bidQueueService.retrieveWinningBid( matchedQueueName, this.bidQueueSyncService ) ;
				
				if ( winningBidList.size() > 0 ) {
					
					Bid winningBid = winningBidList.getFirst() ;
					
					Winner createdWinner = new Winner() ;
					createdWinner.setUsername( winningBid.getUsername() ) ;
					createdWinner.setBid( winningBid.getBidAmount() ) ;
					
					this.winnerService.persist( createdWinner ) ;
					
					matchedAuction.setWinner( createdWinner ) ;
					
				}
				
				
				
				List<Auction> resultAuction = this.auctionService.merge( matchedAuction ) ;
				
				retAuctionList.add( resultAuction.getFirst() ) ;
				
			}
			
		}
		else {
			
			retAuctionList.add( matchedAuction ) ;
			
		}
		
		
		
		LOGGER.debug( "EXIT: closeNextBidTimeout ()" ) ;
		
		return retAuctionList ;
		
	}	
	
	
	@GetMapping( "/auctions/{auctionId}/close/max_num_bids" )
	public List<Auction> closeMaxNumBids ( @PathVariable Integer auctionId ) {
		
		LOGGER.debug( "ENTER: closeMaxNumBids ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		
		List<Auction> retAuctionList = new ArrayList<Auction>() ;
		
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;
		
		if ( matchedAuctionList.size() == 0 ) {
			
			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: closeMaxNumBids ()" ) ;
			
			return retAuctionList ;
			
		}
		
		Auction matchedAuction = matchedAuctionList.getFirst() ;
		
		final String STATUS_CLOSED = "CLOSED" ;
		final String CLOSED_REASON = "MAX-NUM-BIDS" ;
		
		if ( !( matchedAuction.getStatus().equals( STATUS_CLOSED ) ) ) {
			
			String matchedQueueName = matchedAuction.getProduct().getName() ;
			
			synchronized ( this.bidQueueSyncService.getLock( matchedQueueName ) ) {
				
				matchedAuction.setStatus( STATUS_CLOSED ) ;
				matchedAuction.setClosedReason( CLOSED_REASON ) ;
				
				if ( matchedAuction.getWinner() != null ) {

					Winner matchedAuctionWinner = matchedAuction.getWinner() ;
					
					this.winnerService.remove( matchedAuctionWinner ) ;

				}

				matchedAuction.setWinner( null ) ;
				
				List<Bid> winningBidList = this.bidQueueService.retrieveWinningBid( matchedQueueName, this.bidQueueSyncService ) ;
				
				if ( winningBidList.size() > 0 ) {
					
					Bid winningBid = winningBidList.getFirst() ;
					
					Winner createdWinner = new Winner() ;
					createdWinner.setUsername( winningBid.getUsername() ) ;
					createdWinner.setBid( winningBid.getBidAmount() ) ;
					
					this.winnerService.persist( createdWinner ) ;
					
					matchedAuction.setWinner( createdWinner ) ;
					
				}
				
				
				
				List<Auction> resultAuction = this.auctionService.merge( matchedAuction ) ;
				
				retAuctionList.add( resultAuction.getFirst() ) ;
				
			}
			
		}
		else {
			
			retAuctionList.add( matchedAuction ) ;
			
		}
		
		
		
		LOGGER.debug( "EXIT: closeMaxNumBids ()" ) ;
		
		return retAuctionList ;
		
	}		
	
	
	@PostMapping( "/auctions/{auctionId}/insert" )
	public Boolean insertBid ( @PathVariable Integer auctionId, 
			                   @RequestParam( "bid_amount" ) Integer inputBidAmount ) {
		
		LOGGER.debug( "ENTER: insertBid ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		LOGGER.debug( "inputBidAmount: {}", inputBidAmount ) ;
		
		Boolean retStatus = Boolean.valueOf( false ) ;
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;

		if ( matchedAuctionList.size() == 0 ) {

			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: insertBid ()" ) ;

			return retStatus ;

		}

		Auction matchedAuction = matchedAuctionList.getFirst() ;

		String matchedQueueName = matchedAuction.getProduct().getName() ;
		
		
		List<Bid> bidHistoryList = this.bidQueueService.retrieveBidHistory( matchedQueueName, this.bidQueueSyncService ) ;
		
		if ( bidHistoryList.size() == matchedAuction.getBidConfig().getMaxNumBids() ) {
			
			LOGGER.error( "Already have maximum number of bids: {}", bidHistoryList.size() );
			LOGGER.debug( "EXIT: insertBid ()" ) ;

			return retStatus ;
			
		}
		
		
		
		
		List<Account> accountList = new ArrayList<Account>() ;
		
		accountList = this.accountService.findByGuest() ;
		
		
		List<Account> authenticatedAccountList = this.accountService.findByAuthenticated() ;
		
		if ( authenticatedAccountList.size() > 0 ) {
			
			accountList = authenticatedAccountList ;
			
		}
		
		
		Account selectedAccount = accountList.getFirst() ;
		
		Bid createdBid = new Bid() ;
		createdBid.setUsername( selectedAccount.getUsername() ) ;
		createdBid.setBidAmount( inputBidAmount ) ;
		
		retStatus = this.bidQueueService.insertBid( matchedQueueName, createdBid, this.bidQueueSyncService ) ;
		
		
		LOGGER.debug( "EXIT: insertBid ()" ) ;
		
		return retStatus ;
		
	}		
	
	
	@GetMapping( "/auctions/{auctionId}/guest_usernames" )
	public List<String> guestUsernames ( @PathVariable Integer auctionId ) {
		
		LOGGER.debug( "ENTER: guestUsernames ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		
		
		List<String> retUsernameList = new ArrayList<String>() ;
		
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;

		if ( matchedAuctionList.size() == 0 ) {

			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: guestUsernames ()" ) ;

			return retUsernameList ;

		}

		
		List<Account> guestAccountList = this.accountService.findByGuest() ;
		
		for ( int i = 0 ; i < guestAccountList.size() ; i++ ) {
			
			retUsernameList.add( guestAccountList.get(i).getUsername() ) ;
			
		}
		
		
		
		
		LOGGER.debug( "EXIT: guestUsernames ()" ) ;
		
		return retUsernameList ;
		
	}		
	
	
	@GetMapping( "/auctions/{auctionId}/helper_usernames" )
	public List<String> helperUsernames ( @PathVariable Integer auctionId ) {
		
		LOGGER.debug( "ENTER: helperUsernames ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		
		
		List<String> retUsernameList = new ArrayList<String>() ;
		
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;

		if ( matchedAuctionList.size() == 0 ) {

			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: helperUsernames ()" ) ;

			return retUsernameList ;

		}

		
		
		final String ROLE_HELPER = "ROLE_HELPER" ;
		
		List<Role> helperRoleList = this.roleService.findAll() ;
		
		Integer helperRoleId = null ;
		
		for ( int i = 0 ; i < helperRoleList.size() ; i++ ) {
			
			if ( helperRoleList.get( i ).getName().equals( ROLE_HELPER ) ) {
				
				helperRoleId = helperRoleList.get( i ).getId() ;
				break ;
				
			}
			
		}
		
		if ( helperRoleId == null ) {
			
			LOGGER.error( "No role with name: {}", ROLE_HELPER );
			LOGGER.debug( "EXIT: helperUsernames ()" ) ;

			return retUsernameList ;
			
		}
		
		
		List<Account> accountList = this.accountService.findAll() ;
		
		List<String> helperAccountUsernameList = new ArrayList<String>() ;
		
		for ( int i = 0 ; i < accountList.size() ; i++ ) {
			
			Account currAccount = accountList.get(i) ;
			
			for ( int j = 0 ; j < currAccount.getRoles().size() ; j++ ) {
				
				if ( currAccount.getRoles().get(j).getId().equals(helperRoleId) ) {
					
					helperAccountUsernameList.add( currAccount.getUsername() ) ;
					break ;
					
				}
				
			}
			
		}
		
		
		retUsernameList = helperAccountUsernameList ;
		
		
		
		LOGGER.debug( "EXIT: helperUsernames ()" ) ;
		
		return retUsernameList ;
		
	}		
	
	
	@PostMapping( "/auctions/{auctionId}/insert/helper_bid" )
	public Boolean insertHelperBid ( @PathVariable Integer auctionId, 
									 @RequestParam( "helper_username" ) String inputHelperUsername,
			                         @RequestParam( "bid_amount" ) Integer inputBidAmount ) {
		
		LOGGER.debug( "ENTER: insertHelperBid ()" ) ;
		LOGGER.debug( "auctionId: {}", auctionId ) ;
		LOGGER.debug( "inputHelperUsername: {}", inputHelperUsername ) ;
		LOGGER.debug( "inputBidAmount: {}", inputBidAmount ) ;
		
		Boolean retStatus = Boolean.valueOf( false ) ;
		
		List<Auction> matchedAuctionList = this.auctionService.findById( auctionId ) ;

		if ( matchedAuctionList.size() == 0 ) {

			LOGGER.error( "No auction found with given id: {}", auctionId );
			LOGGER.debug( "EXIT: insertHelperBid ()" ) ;

			return retStatus ;

		}

		Auction matchedAuction = matchedAuctionList.getFirst() ;

		String matchedQueueName = matchedAuction.getProduct().getName() ;
		
		
		List<Bid> bidHistoryList = this.bidQueueService.retrieveBidHistory( matchedQueueName, this.bidQueueSyncService ) ;
		
		if ( bidHistoryList.size() == matchedAuction.getBidConfig().getMaxNumBids() ) {
			
			LOGGER.error( "Already have maximum number of bids: {}", bidHistoryList.size() );
			LOGGER.debug( "EXIT: insertHelperBid ()" ) ;

			return retStatus ;
			
		}
		
		
		List<Account> helperAccountList = this.accountService.findByUsername( inputHelperUsername ) ;
		
		if ( helperAccountList.size() == 0 ) {

			LOGGER.error( "No account found with given username: {}", inputHelperUsername );
			LOGGER.debug( "EXIT: insertHelperBid ()" ) ;

			return retStatus ;

		}
		
		Account helperAccount = helperAccountList.getFirst() ;
		
		boolean helperAccountHasCorrectRole = false ;
		
		final String ROLE_HELPER = "ROLE_HELPER" ;
		
		for ( int i = 0 ; i < helperAccount.getRoles().size() ; i++ ) {
			
			if ( helperAccount.getRoles().get(i).getName().equals( ROLE_HELPER ) ) {
				
				helperAccountHasCorrectRole = true ;
				
			}
			
		}
		
		if ( !( helperAccountHasCorrectRole ) ) {

			LOGGER.error( "Account does not have required role: {}", ROLE_HELPER );
			LOGGER.debug( "EXIT: insertHelperBid ()" ) ;

			return retStatus ;

		}
		
		
		Bid createdBid = new Bid() ;
		createdBid.setUsername( inputHelperUsername ) ;
		createdBid.setBidAmount( inputBidAmount ) ;
		
		retStatus = this.bidQueueService.insertBid( matchedQueueName, createdBid, this.bidQueueSyncService ) ;
		
		
		LOGGER.debug( "EXIT: insertHelperBid ()" ) ;
		
		return retStatus ;
		
	}		
	


}
