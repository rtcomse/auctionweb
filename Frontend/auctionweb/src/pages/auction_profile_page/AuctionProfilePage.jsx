import projectData from "../../project/ProjectData"
import { useState, useEffect, useReducer } from "react";
import { Link, useParams } from "react-router"
import { AuctionProfilePageContext } from "../../contexts/AuctionProfilePageContext";
import BidPlacement from "./BidPlacement" ;
import AuctionStatus from "./AuctionStatus";
import BidHistory from "./BidHistory";
import HelperBidders from "./HelperBidders";


function AuctionProfilePage() {

  document.title = "Auction Profile Page" ;

  
  const { auctionId } = useParams() ;

  const [ auctionLoaded, setAuctionLoaded ] = useState( false ) ;
  const [ auction, setAuction ] = useState( null ) ;

  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionId}` ;
  
    fetch( fetchUrl )
        .then( response => {
  
            if ( response.ok ) {
  
                const responseData = response.json() ;
                return responseData ;
  
            }
            else {
  
                throw new Error( `Unexpected fetch response status: ${response.status}` ) ;
  
            }
  
        } )
        .then( data => {

            let auctionList = [] ;
            let currAuction = null ;

            auctionList = data ;

            if ( auctionList.length > 0 ) {

                currAuction = auctionList[ 0 ] ;

            }

            
            setAuction( currAuction ) ;
            setAuctionLoaded( true ) ;

        } )
        .catch( error => console.error( error ) ) ;

  

  }, [] ) ;



  const [ auctionInitialized, setAuctionInitialized ] = useState( false ) ;

  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionId}/init` ;
  
    fetch( fetchUrl )
        .then( response => {
  
            if ( response.ok ) {
  
                const responseData = response.json() ;
                return responseData ;
  
            }
            else {
  
                throw new Error( `Unexpected fetch response status: ${response.status}` ) ;
  
            }
  
        } )
        .then( data => {
            
            setAuctionInitialized( true ) ;

        } )
        .catch( error => console.error( error ) ) ;

  

  }, [] ) ;



  const [ guestUsernameLoaded, setGuestUsernameLoaded ] = useState( false ) ;
  const [ guestUsername, setGuestUsername ] = useState( null ) ;

  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionId}/guest_usernames` ;
  
    fetch( fetchUrl )
        .then( response => {
  
            if ( response.ok ) {
  
                const responseData = response.json() ;
                return responseData ;
  
            }
            else {
  
                throw new Error( `Unexpected fetch response status: ${response.status}` ) ;
  
            }
  
        } )
        .then( data => {

            let usernameList = [] ;

            usernameList = data ;


            let currGuestUsername = null ;

            if ( usernameList.length > 0 ) {

                currGuestUsername = usernameList[ 0 ] ;

                setGuestUsername( currGuestUsername ) ;
                setGuestUsernameLoaded( true ) ;

            }


        } )
        .catch( error => console.error( error ) ) ;

  

  }, [] ) ;


  const [ helperUsernameListLoaded, setHelperUsernameListLoaded ] = useState( false ) ;
  const [ helperUsernameList, setHelperUsernameList ] = useState( null ) ;

  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionId}/helper_usernames` ;
  
    fetch( fetchUrl )
        .then( response => {
  
            if ( response.ok ) {
  
                const responseData = response.json() ;
                return responseData ;
  
            }
            else {
  
                throw new Error( `Unexpected fetch response status: ${response.status}` ) ;
  
            }
  
        } )
        .then( data => {

            let usernameList = [] ;

            usernameList = data ;

            
            setHelperUsernameList( usernameList ) ;
            setHelperUsernameListLoaded( true ) ;

        } )
        .catch( error => console.error( error ) ) ;

  

  }, [] ) ;


  const auctionStatusTypes = {

    notOpened: "NOT-OPENED",
    opened: "OPENED",
    closed: "CLOSED"

  }


  const auctionClosedTypes = {

    nextBidTimeout: "NEXT-BID-TIMEOUT",
    maxNumBids: "MAX-NUM-BIDS"

  }


  const [ auctionClosedLoaded, setAuctionClosedLoaded ] = useState( false ) ;

  function reducerAuctionClosed ( auctionClosedState, auctionClosedAction ) {

    let retAuctionClosedState = auctionClosedState ;

    switch ( auctionClosedAction ) {

        case auctionClosedTypes.nextBidTimeout:

            const fetchUrlNextBidTimeout = `${projectData.urlPrefixServer1}/auctions/${auctionId}/close/next_bid_timeout` ;
  
            fetch( fetchUrlNextBidTimeout )
                .then( response => {
  
                    if ( response.ok ) {
  
                        const responseData = response.json() ;
                        return responseData ;
  
                    }
                    else {
  
                        throw new Error( `Unexpected fetch response status: ${response.status}` ) ;
  
                    }
  
                } )
                .then( data => {

                    let auctionList = [] ;
                    let currAuction = null ;

                    auctionList = data ;

                    if ( auctionList.length > 0 ) {

                        currAuction = auctionList[ 0 ] ;

                        if ( currAuction.status === auctionStatusTypes.closed ) {

                            retAuctionClosedState = true ;

                        }

                    }

            
                    setAuction( currAuction ) ;
                    setAuctionLoaded( true ) ;

                    setAuctionClosedLoaded( true ) ;

                } )
                .catch( error => console.error( error ) ) ;

          

            break ;

        case auctionClosedTypes.maxNumBids:

            const fetchUrlMaxNumBids  = `${projectData.urlPrefixServer1}/auctions/${auctionId}/close/max_num_bids` ;
  
            fetch( fetchUrlMaxNumBids )
                .then( response => {
  
                    if ( response.ok ) {
  
                        const responseData = response.json() ;
                        return responseData ;
  
                    }
                    else {
  
                        throw new Error( `Unexpected fetch response status: ${response.status}` ) ;
  
                    }
  
                } )
                .then( data => {

                    let auctionList = [] ;
                    let currAuction = null ;

                    auctionList = data ;

                    if ( auctionList.length > 0 ) {

                        currAuction = auctionList[ 0 ] ;

                        if ( currAuction.status === auctionStatusTypes.closed ) {

                            retAuctionClosedState = true ;

                        }

                    }

            
                    setAuction( currAuction ) ;
                    setAuctionLoaded( true ) ;

                    setAuctionClosedLoaded( true ) ;

                } )
                .catch( error => console.error( error ) ) ;

          

            break ;

        default:

            throw new Error( `Unexpected auctionClosedAction: ${auctionClosedAction}` ) ;

    }

    return retAuctionClosedState ;

  }

  
  const [ auctionClosed, dispatchAuctionClosed ] = useReducer( reducerAuctionClosed, false ) ;

  const [ latestBidLoaded, setLatestBidLoaded ] = useState( false ) ;
  const [ latestBid, setLatestBid ] = useState( null ) ;

  const [ bidListSizeLoaded, setBidListSizeLoaded ] = useState( false ) ;
  const [ bidListSize, setBidListSize ] = useState( null ) ;

  const [ auctionReload, setAuctionReload ] = useState( null ) ;


  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionId}` ;
  
    fetch( fetchUrl )
        .then( response => {
  
            if ( response.ok ) {
  
                const responseData = response.json() ;
                return responseData ;
  
            }
            else {
  
                throw new Error( `Unexpected fetch response status: ${response.status}` ) ;
  
            }
  
        } )
        .then( data => {

            let auctionList = [] ;
            let currAuction = null ;

            auctionList = data ;

            if ( auctionList.length > 0 ) {

                currAuction = auctionList[ 0 ] ;

            }

            
            setAuction( currAuction ) ;
            setAuctionLoaded( true ) ;

        } )
        .catch( error => console.error( error ) ) ;

  

  }, [ auctionReload ] ) ;


  function currencyFormatter ( inputAmount ) {

    const formatter = new Intl.NumberFormat(

        "en-US",
        { style: "currency", currency: "USD", currencyDisplay: "narrowSymbol" }

    ) ;

    return formatter.format( inputAmount ) ;

  }




  const auctionProfilePageContextValue = {

    auctionId: auctionId,

    auctionLoaded: auctionLoaded,
    setAuctionLoaded: setAuctionLoaded,
    auction: auction,
    setAuction: setAuction,

    auctionInitialized: auctionInitialized,

    guestUsernameLoaded: guestUsernameLoaded,
    guestUsername: guestUsername,

    helperUsernameListLoaded: helperUsernameListLoaded,
    helperUsernameList: helperUsernameList,

    auctionStatusTypes: auctionStatusTypes,

    auctionClosedTypes: auctionClosedTypes,
    auctionClosedLoaded: auctionClosedLoaded,
    auctionClosed: auctionClosed,
    dispatchAuctionClosed: dispatchAuctionClosed,

    latestBidLoaded: latestBidLoaded,
    setLatestBidLoaded: setLatestBidLoaded,
    latestBid: latestBid,
    setLatestBid: setLatestBid,

    bidListSizeLoaded: bidListSizeLoaded,
    setBidListSizeLoaded: setBidListSizeLoaded,
    bidListSize: bidListSize,
    setBidListSize: setBidListSize,

    auctionReload: auctionReload,
    setAuctionReload: setAuctionReload

  } ;


  







  return (
    <div>

      <div className="mt-[5dvh] mb-[10dvh] text-center">  

        <h1 className="text-4xl font-bold"> 
            Auction Profile Page
        </h1>

        <p className="m-[2dvh] text-3xl">
            This auction is for the following product: { ( auctionLoaded ) ? auction.product.name : "Loading..." }.
        </p>

      </div>

      <AuctionProfilePageContext value={ auctionProfilePageContextValue }>

        <div className="md:flex
                        mt-[10px]">

            <div className="md:w-[50dvw]">
                { ( auctionLoaded ) ? 
                    (
                        <img className="m-auto
                                        border-[30px]
                                        border-[brown]" 
                            src={ `${projectData.urlPrefixServer2}/product_images/product_${auction.product.id}.png` } 
                            alt="Image for the Product" 
                            width="50%"
                            height="50%" />
                    ) : 
                    "Loading..." }
                
            </div>

            <div className="md:w-[50dvw]
                            border-[2px]
                            border-[SteelBlue]
                            rounded-xl">
                <div className="w-[80%]
                                mt-[20px]
                                m-auto
                                p-[10px]
                                border-[2px]
                                border-[SteelBlue]
                                rounded-full
                                text-center
                                text-2xl
                                font-bold
                                text-[SteelBlue]">
                    Product Details
                </div>
                <div className="flex w-[80%]
                                mt-[20px]
                                m-auto
                                border-[2px]
                                border-[SteelBlue]
                                rounded-full
                                text-center
                                text-2xl
                                font-bold
                                text-[SteelBlue]">

                    <div className="w-[50%]
                                    border-[2px]
                                    border-[SteelBlue]
                                    rounded-l-full
                                    bg-[SteelBlue]
                                    text-[white]">
                        Name:
                    </div>
                    <div className="w-[50%]">
                        { ( auctionLoaded ) ? auction.product.name : "Loading..." }
                    </div>
                </div>
                <div className="w-[80%]
                                h-[50%]
                                mt-[20px]
                                mb-[20px]
                                m-auto
                                border-[2px]
                                border-[SteelBlue]
                                rounded-4xl
                                text-center
                                text-2xl
                                font-bold
                                text-[SteelBlue]">
                                
                    <div className="m-[-2px] 
                                    border-[2px] 
                                    border-[SteelBlue]
                                    rounded-t-4xl
                                    bg-[SteelBlue]
                                    text-[white]">
                                    
                        Description:
                    </div>
                    <div className="p-[10px]">
                        { ( auctionLoaded ) ? auction.product.description : "Loading..." }
                    </div>
                </div>
            </div>

 

        </div>

        <div className="m-[10px] mt-[10dvh] md:flex md:justify-between">

            <div className="md:w-[32%] border-[2px] rounded-xl bg-[rgba(255,210,145,0.3)]">
                <div className="p-[2%] m-[-2px] border-[2px] rounded-t-xl bg-[rgba(0,255,0,1.0)] text-center text-2xl font-bold">
                    Configuration
                </div>
                <div className="p-[5%] pl-[20%] text-xl">
                    <div className="flex">
                        <div>
                            Next Bid Timeout: 
                        </div>
                        <div className="pl-[10px]">
                            { ( auctionLoaded ) ? `${auction.bidConfig.nextBidTimeout} seconds` : "Loading..." }
                        </div>
                    </div>
                    <div className="flex">
                        <div>
                            Maximum Number of Bids: 
                        </div>
                        <div className="pl-[10px]">
                            { ( auctionLoaded ) ? auction.bidConfig.maxNumBids : "Loading..." }
                        </div>
                    </div>
                    <div className="flex">
                        <div>
                            Starting Bid: 
                        </div>
                        <div className="pl-[10px]">
                            { ( auctionLoaded ) ? currencyFormatter( auction.bidConfig.startingBid ) : "Loading..." }
                        </div>
                    </div>
                    <div className="flex">
                        <div>
                            Bid Increment: 
                        </div>
                        <div className="pl-[10px]">
                            { ( auctionLoaded ) ? currencyFormatter( auction.bidConfig.bidIncrement ) : "Loading..." }
                        </div>
                    </div>
                </div>
            </div>

            <BidPlacement />
            <AuctionStatus />

        </div>

        
        <BidHistory />
        <HelperBidders />

      </AuctionProfilePageContext>

     

    </div>

  )
}

export default AuctionProfilePage
