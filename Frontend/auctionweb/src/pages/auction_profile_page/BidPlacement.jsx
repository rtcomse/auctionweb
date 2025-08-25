import projectData from "../../project/ProjectData"
import { useState, useEffect, use, useRef } from "react";
import { Link, useParams } from "react-router"
import { AuctionProfilePageContext } from "../../contexts/AuctionProfilePageContext"; 

function BidPlacement() {

  const auctionProfilePageContext = use( AuctionProfilePageContext ) ;
  const auctionProfilePageContextRef = useRef( null ) ;
  auctionProfilePageContextRef.current = auctionProfilePageContext ;

  const [ nextBidAmountLoaded, setNextBidAmountLoaded ] = useState( false ) ;
  const [ nextBidAmount, setNextBidAmount ] = useState( null ) ;

  const nextBidAmountRef = useRef( null ) ;
  nextBidAmountRef.current = nextBidAmount ;
  

  

  if ( !( nextBidAmountLoaded ) && 
       auctionProfilePageContextRef.current.latestBidLoaded && 
       auctionProfilePageContextRef.current.auctionLoaded ) {

    nextBidAmountRef.current = auctionProfilePageContextRef.current.latestBid + 
                               auctionProfilePageContextRef.current.auction.bidConfig.bidIncrement ;

    setNextBidAmount( nextBidAmountRef.current ) ;
    setNextBidAmountLoaded( true ) ;

  }

  if ( nextBidAmountLoaded && 
       auctionProfilePageContextRef.current.latestBidLoaded && 
       auctionProfilePageContextRef.current.auctionLoaded ) {

    const latestNextBidAmount = auctionProfilePageContextRef.current.latestBid + 
                                auctionProfilePageContextRef.current.auction.bidConfig.bidIncrement ;

    if ( nextBidAmount != latestNextBidAmount ) {

        nextBidAmountRef.current = latestNextBidAmount ;

        setNextBidAmount( nextBidAmountRef.current ) ;
        setNextBidAmountLoaded( true ) ;

    }

  }
  

  function nextBidPlacementHandler () {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions/${auctionProfilePageContextRef.current.auctionId}/insert` ;
  
    fetch( fetchUrl, {
        method: "POST",
        body: ( () => {

            const formData = new FormData() ;

            formData.append( "bid_amount", nextBidAmountRef.current ) ;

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

            if ( retStatus ) {

                nextBidAmountRef.current = nextBidAmountRef.current + 
                                           auctionProfilePageContextRef.current.auction.bidConfig.bidIncrement ;

                setNextBidAmount( nextBidAmountRef.current ) ;
                setNextBidAmountLoaded( true ) ;

            }

        } )
        .catch( error => console.error( error ) ) ;

  

  } ;

  function currencyFormatter ( inputAmount ) {

    const formatter = new Intl.NumberFormat(

        "en-US",
        { style: "currency", currency: "USD", currencyDisplay: "narrowSymbol" }

    ) ;

    return formatter.format( inputAmount ) ;

  }



  return (
    

        <div className="md:w-[32%] md:mt-auto mt-[5dvh] border-[2px] rounded-xl bg-[rgba(255,210,145,0.3)]">
            <div className="p-[2%] m-[-2px] border-[2px] rounded-t-xl bg-[rgba(0,130,255,0.6)] text-center text-2xl font-bold">
                Place Bid
            </div>
            <div className="p-[5%] text-xl">
                <div className="flex justify-center">
                    <div>
                        Next Bid Amount:
                    </div>
                    <div className="pl-[10px]">
                        { ( nextBidAmountLoaded ) ? currencyFormatter( nextBidAmount ) : "Loading..." } 
                    </div>
                </div>
                <div className="p-[20px] text-center">
                    <div>
                        <button className="w-[50%] p-[2%] border-[2px] border-[SteelBlue] rounded-full bg-[SteelBlue] text-xl font-bold text-[white] active:bg-[white] active:text-[SteelBlue] hover:shadow-xl/50 hover:cursor-pointer" type="button" onClick={ nextBidPlacementHandler }>
                            Bid
                        </button> 
                    </div>
                </div>
                
            </div>
        </div>

    

  )
}

export default BidPlacement
