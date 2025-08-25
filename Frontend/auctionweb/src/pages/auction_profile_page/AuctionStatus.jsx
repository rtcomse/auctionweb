import projectData from "../../project/ProjectData"
import { useState, useEffect, use, useRef } from "react";
import { Link, useParams } from "react-router"
import { AuctionProfilePageContext } from "../../contexts/AuctionProfilePageContext"; 

function AuctionStatus() {

  const auctionProfilePageContext = use( AuctionProfilePageContext ) ;
  const auctionProfilePageContextRef = useRef( null ) ;
  auctionProfilePageContextRef.current = auctionProfilePageContext ;

  const [ nextBidTimerLoaded, setNextBidTimerLoaded ] = useState( false ) ;
  const [ nextBidTimer, setNextBidTimer ] = useState( null ) ;
  const nextBidTimerRef = useRef( null ) ;
  
  const [ nextBidTimerValueLoaded, setNextBidTimerValueLoaded ] = useState( false ) ;
  const [ nextBidTimerValue, setNextBidTimerValue ] = useState( null ) ;
  const nextBidTimerValueRef = useRef( null ) ;

  const [ bidListSizeLoaded, setBidListSizeLoaded ] = useState( false ) ;
  const [ bidListSize, setBidListSize ] = useState( 0 ) ;
  const bidListSizeRef = useRef( null ) ;
  bidListSizeRef.current = bidListSize ;


  if ( auctionProfilePageContextRef.current.auctionLoaded ) {

    if ( !( nextBidTimerValueLoaded ) ) {
        
      const intervalTimerValue = auctionProfilePageContextRef.current.auction.bidConfig.nextBidTimeout ;

      nextBidTimerValueRef.current = intervalTimerValue ;
      setNextBidTimerValue( nextBidTimerValueRef.current ) ;
      setNextBidTimerValueLoaded( true ) ;

    }

    if ( !( nextBidTimerLoaded ) ) {
        
      const intervalTimer = setInterval( timerUpdate , 1000 ) ;

      nextBidTimerRef.current = intervalTimer ;
      setNextBidTimer( nextBidTimerRef.current ) ;
      setNextBidTimerLoaded( true ) ;

    }

  }


  


  function timerUpdate () {
    

    if ( nextBidTimerValueRef.current == 0 ) {

      if ( nextBidTimerRef.current != null ) {

        clearInterval( nextBidTimerRef.current ) ;

      }

      return ;

    }


    if ( auctionProfilePageContextRef.current.bidListSizeLoaded ) {

        if ( auctionProfilePageContextRef.current.bidListSize >= auctionProfilePageContextRef.current.auction.bidConfig.maxNumBids ) {

            auctionProfilePageContextRef.current.dispatchAuctionClosed( auctionProfilePageContextRef.current.auctionClosedTypes.maxNumBids ) ;

            if ( nextBidTimerRef.current != null ) {

              clearInterval( nextBidTimerRef.current ) ;

            }

            bidListSizeRef.current = auctionProfilePageContextRef.current.bidListSize ;
            setBidListSize( bidListSizeRef.current ) ;
            setBidListSizeLoaded( true ) ;

            return ;

        }
        else if ( nextBidTimerValueRef.current == 1 ) {

            auctionProfilePageContextRef.current.dispatchAuctionClosed( auctionProfilePageContextRef.current.auctionClosedTypes.nextBidTimeout ) ;

            nextBidTimerValueRef.current = nextBidTimerValueRef.current - 1 ;
            setNextBidTimerValue( nextBidTimerValueRef.current ) ;
            setNextBidTimerValueLoaded( true ) ;

            return ;

        }
        else if ( auctionProfilePageContextRef.current.bidListSize > bidListSizeRef.current ) {

          bidListSizeRef.current = auctionProfilePageContextRef.current.bidListSize ;
          setBidListSize( bidListSizeRef.current ) ;
          setBidListSizeLoaded( true ) ;

          const intervalTimerValue = auctionProfilePageContextRef.current.auction.bidConfig.nextBidTimeout ;

          nextBidTimerValueRef.current = intervalTimerValue ;
          setNextBidTimerValue( nextBidTimerValueRef.current ) ;
          setNextBidTimerValueLoaded( true ) ;

          return ;

        }
        else if ( auctionProfilePageContextRef.current.bidListSize <= bidListSizeRef.current ) {

          bidListSizeRef.current = auctionProfilePageContextRef.current.bidListSize ;
          setBidListSize( bidListSizeRef.current ) ;
          setBidListSizeLoaded( true ) ;

          nextBidTimerValueRef.current = nextBidTimerValueRef.current - 1 ;
          setNextBidTimerValue( nextBidTimerValueRef.current ) ;
          setNextBidTimerValueLoaded( true ) ;
          
          return ;

        }

    }
    else if ( nextBidTimerValueRef.current > 0 ) {

          nextBidTimerValueRef.current = nextBidTimerValueRef.current - 1 ;
          setNextBidTimerValue( nextBidTimerValueRef.current ) ;
          setNextBidTimerValueLoaded( true ) ;

          return ;

    }

  }

  useEffect( () => {

    return () => {

        if ( nextBidTimerRef.current != null ) {

            clearInterval( nextBidTimerRef.current ) ;

        }

    } ;

  }, [] ) ;

  


  return (

        

            <div className="md:w-[32%] md:mt-auto mt-[5dvh] border-[2px] rounded-xl bg-[rgba(255,210,145,0.3)]">
                <div className="p-[2%] m-[-2px] border-[2px] rounded-t-xl bg-[rgba(255,0,0,0.6)] text-center text-2xl font-bold">
                    Auction Status
                </div>
                <div className="p-[5%] pl-[20%] text-xl">
                    <div className="flex">
                        <div>
                            Status: 
                        </div>
                        <div className="pl-[10px]">
                            { ( auctionProfilePageContext.auctionLoaded ) ? 
                              auctionProfilePageContext.auction.status : 
                              "Loading..." }
                        </div>
                    </div>
                    <div className="flex">
                        <div>
                            Closed Reason: 
                        </div>
                        <div className="pl-[10px]">
                            { ( auctionProfilePageContext.auctionLoaded ) ? 
                                ( auctionProfilePageContext.auction.status === auctionProfilePageContext.auctionStatusTypes.closed ) ?
                                auctionProfilePageContext.auction.closedReason :
                                "None." : 
                              "Loading..." }
                        </div>
                    </div>
                    <div className="flex">
                        <div>
                            Next Bid Timer: 
                        </div>
                        <div className="pl-[10px]">
                            { ( nextBidTimerValueLoaded ) ? `${nextBidTimerValue} seconds` : "Loading..." }
                        </div>
                    </div>
                    <div className="flex">
                        <div>
                            Number of Bids: 
                        </div>
                        <div className="pl-[10px]">
                            { ( bidListSizeLoaded ) ? bidListSize : "Loading..." }
                        </div>
                    </div>
                </div>
            </div>

        


  )
}

export default AuctionStatus
