import projectData from "../../project/ProjectData"
import { useState, useEffect, useRef, use } from "react";
import { Link, useParams } from "react-router"
import { AuctionProfilePageContext } from "../../contexts/AuctionProfilePageContext";

function HelperBidders() {

  const auctionProfilePageContext = use( AuctionProfilePageContext ) ;
  const auctionProfilePageContextRef = useRef( null ) ;
  auctionProfilePageContextRef.current = auctionProfilePageContext ;

  const [ refreshTimerListLoaded, setRefreshTimerListLoaded ] = useState( false ) ;
  const [ refreshTimerList, setRefreshTimerList ] = useState( null ) ;

  const refreshTimerListRef = useRef( null ) ;
  refreshTimerListRef.current = refreshTimerList ;



  if ( !( refreshTimerListLoaded ) && 
        auctionProfilePageContextRef.current.auctionLoaded && 
        auctionProfilePageContextRef.current.latestBidLoaded &&
        auctionProfilePageContextRef.current.helperUsernameListLoaded ) {

    let timeoutDurationList = [] ;

    for ( let i = 0 ; i < auctionProfilePageContextRef.current.helperUsernameList.length ; i++ ) {

        timeoutDurationList.push( ( 8 * ( i + 1 ) ) * 1000 ) ;

    }

    let refreshTimerList = [] ;

    for ( let i = 0 ; i < auctionProfilePageContextRef.current.helperUsernameList.length ; i++ ) {

        let intervalTimer = setInterval( insertHelperBid( auctionProfilePageContextRef.current.helperUsernameList[ i ], i ), 
                                         timeoutDurationList[ i ] ) ;

        refreshTimerList.push( intervalTimer ) ;

        refreshTimerListRef.current = refreshTimerList ;
        setRefreshTimerList( refreshTimerListRef.current ) ;
        setRefreshTimerListLoaded( true ) ;

    }

  }

  
  function insertHelperBid ( inputHelperUsername, inputTimerIndex ) { return () => {

    let nextBidAmount = auctionProfilePageContextRef.current.latestBid + 
                        auctionProfilePageContextRef.current.auction.bidConfig.bidIncrement ;

    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionProfilePageContextRef.current.auctionId}/insert/helper_bid` ;
  
    fetch( fetchUrl, {
        method: "POST",
        body: ( () => {

            const formData = new FormData() ;

            formData.append( "helper_username", inputHelperUsername ) ;
            formData.append( "bid_amount", nextBidAmount ) ;

            return formData ;

        } ) ()
    } )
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

            let retStatus = JSON.parse( data ) ;

            if ( !( retStatus ) ) {


                if ( auctionProfilePageContextRef.current.auction.status === auctionProfilePageContextRef.current.auctionStatusTypes.closed ) {

                    if ( refreshTimerListRef.current != null ) {

                        for ( let i = 0 ; i < refreshTimerListRef.current.length ; i++ ) {

                            clearInterval( refreshTimerListRef.current[ i ] ) ;

                        }

                        refreshTimerListRef.current = null ;
                        setRefreshTimerList( null ) ;

                    }
                    
                }


            }

        } )
        .catch( error => console.error( error ) ) ;

  

  } }


  useEffect( () => {

    return () => {

        if ( refreshTimerListRef.current != null ) {

            for ( let i = 0 ; i < refreshTimerListRef.current.length ; i++ ) {

                clearInterval( refreshTimerListRef.current[ i ] ) ;

            }

        }

    } ;

  }, [] ) ;





  return (

    <div>
    </div>

  )
}

export default HelperBidders
