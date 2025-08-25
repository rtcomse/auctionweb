import projectData from "../../project/ProjectData"
import { useState, useEffect, use, useRef } from "react";
import { Link, useParams } from "react-router"
import { AuctionProfilePageContext } from "../../contexts/AuctionProfilePageContext";
import { LoginContext } from "../../contexts/LoginContext";

function BidHistory() {

  const auctionProfilePageContext = use( AuctionProfilePageContext ) ;
  const auctionProfilePageContextRef = useRef( null ) ;
  auctionProfilePageContextRef.current = auctionProfilePageContext ;

  const loginContext = use( LoginContext ) ;
  const loginContextRef = useRef( null ) ;
  loginContextRef.current = loginContext ;

  const [ reversedBidListLoaded, setReversedBidListLoaded ] = useState( false ) ;
  const [ reversedBidList, setReversedBidList ] = useState( null ) ;

  const [ refreshTimerLoaded, setRefreshTimerLoaded ] = useState( false ) ;
  const [ refreshTimer, setRefreshTimer ] = useState( null ) ;
  const refreshTimerRef = useRef( null ) ;


  if ( !( refreshTimerLoaded ) && 
        auctionProfilePageContextRef.current.auctionLoaded ) {

    const intervalTimer = setInterval( refreshReversedBidList, 1000 ) ;

    refreshTimerRef.current = intervalTimer ;
    setRefreshTimer( refreshTimerRef.current ) ;
    setRefreshTimerLoaded( true ) ;

    auctionProfilePageContextRef.current.setAuctionReload( [] ) ;


  }

  

  function refreshReversedBidList () {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionProfilePageContextRef.current.auctionId}/refresh` ;
  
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

            let bidList = [] ;
            let reversedBidList = [] ;

            bidList = data ;
            reversedBidList = [ ...bidList ].reverse() ;

            setReversedBidList( reversedBidList ) ;
            setReversedBidListLoaded( true ) ;


            if ( reversedBidList.length == 0 ) {

                if ( auctionProfilePageContextRef.current.auctionLoaded ) {

                    const startingLatestBid = auctionProfilePageContextRef.current.auction.bidConfig.startingBid - auctionProfilePageContextRef.current.auction.bidConfig.bidIncrement ;

                    auctionProfilePageContextRef.current.setLatestBid( startingLatestBid ) ;
                    auctionProfilePageContextRef.current.setLatestBidLoaded( true ) ;

                }
                
            }
            else {

                auctionProfilePageContextRef.current.setLatestBid( reversedBidList[ 0 ].bidAmount ) ;
                auctionProfilePageContextRef.current.setLatestBidLoaded( true ) ;

            }

            auctionProfilePageContextRef.current.setBidListSize( reversedBidList.length ) ;
            auctionProfilePageContextRef.current.setBidListSizeLoaded( true ) ;

            auctionProfilePageContextRef.current.setAuctionReload( [] ) ;

            if ( auctionProfilePageContextRef.current.auctionLoaded ) {

                if ( auctionProfilePageContextRef.current.auction.status === auctionProfilePageContextRef.current.auctionStatusTypes.closed ) {

                    if ( refreshTimerRef.current != null ) {

                        clearInterval( refreshTimerRef.current ) ;

                        refreshTimerRef.current = null ;
                        setRefreshTimer( null ) ;

                    }

                }

            }


        } )
        .catch( error => console.error( error ) ) ;

  

  }

  function currencyFormatter ( inputAmount ) {

    const formatter = new Intl.NumberFormat(

        "en-US",
        { style: "currency", currency: "USD", currencyDisplay: "narrowSymbol" }

    ) ;

    return formatter.format( inputAmount ) ;

  }

  useEffect( () => {

    return () => {

        if ( refreshTimerRef.current != null ) {

            clearInterval( refreshTimerRef.current ) ;

        }

    } ;

  }, [] ) ;



  return (

    <div>

        <div className="md:w-[60dvw] min-h-[80dvh] m-auto mt-[10dvh]">
            <div className="text-center text-4xl">
                Bid History
            </div>
            <div>
                { ( reversedBidListLoaded ) ? 
                reversedBidList.map( ( bid, index, inputArray ) => {

                    let borderClassNames = " border-[3px] rounded-full border-[DarkGrey]"

                    if ( loginContext.loginInfoLoaded && 
                            loginContext.loginInfo.isLoggedIn && 
                            loginContext.loginInfo.username === bid.username ) {

                        borderClassNames = " border-[10px] rounded-full border-[rgba(0,130,255,0.6)]"

                    }
                    else if ( loginContext.loginInfoLoaded && 
                                !( loginContext.loginInfo.isLoggedIn )  && 
                                auctionProfilePageContext.guestUsernameLoaded &&
                                auctionProfilePageContext.guestUsername === bid.username ) {


                            borderClassNames = " border-[10px] rounded-full border-[rgba(0,130,255,0.6)]"

                    }

                    return (

                        <div className={ "md:flex justify-stretch w-[100%] text-2xl mt-[10px]" + borderClassNames }>
                            <div className="flex justify-center box-border mt-[3px] md:w-[20%]">
                                <div>
                                    Bid #
                                </div>
                                <div>
                                    { inputArray.length - index }
                                </div>
                            </div>
                            <div className="flex justify-center box-border mt-[3px] md:w-[50%]">
                                <div>
                                    Username:
                                </div>
                                <div className="pl-[10px]">
                                    { bid.username }
                                </div>
                            </div>
                            <div className="flex justify-center box-border mt-[3px] md:w-[30%]">
                                <div>
                                    Amount:
                                </div>
                                <div className="pl-[10px]">
                                    { currencyFormatter( bid.bidAmount ) }
                                </div>
                            </div>
                        </div>

                    ) ;

                } )   : 
                "Loading..." }
            </div>
        </div>

    </div>

  )
}

export default BidHistory
