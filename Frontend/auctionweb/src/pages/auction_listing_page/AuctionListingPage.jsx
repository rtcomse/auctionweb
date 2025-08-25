import projectData from "../../project/ProjectData"
import { useState, useEffect } from "react";
import { Link } from "react-router"


function AuctionListingPage() {

  document.title = "Auction Listing Page" ;


  const [ auctionListLoaded, setAuctionListLoaded ] = useState( false ) ;
  const [ auctionListNode, setAuctionListNode ] = useState( null ) ;


  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/auctions` ;
  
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
            let currAuctionListNode = null ;

            auctionList = data ;

            currAuctionListNode = (

                <div className="w-[100dvw]">

                    { auctionList.map( ( auction ) => (

                        <Link to={`${projectData.urlPrefixFrontendHome}/auction_profile_page/${auction.id}`}>
                            <div className="w-[100dvw]
                                            m-auto
                                            my-[20px]
                                            py-[20px]
                                            text-5xl
                                            text-center
                                            text-[SteelBlue]
                                            border-[2px]
                                            border-[SteelBlue]
                                            rounded-full
                                            active:bg-[SteelBlue]
                                            active:text-[white]
                        
                                            md:w-[40dvw]
                                            md:hover:w-[60dvw]
                                            md:hover:my-[50px]
                                            md:hover:py-[50px]
                                        
                                        
                                            transition-[width]
                                            duration-[1s]">
                            
                              <button type="button">
                                  { `${auction.product.name}` }
                              </button>
                            
                            </div>
                        </Link>

                    ) ) }

                 </div>

            ) ;

            setAuctionListNode( currAuctionListNode ) ;
            setAuctionListLoaded( true ) ;

        } )
        .catch( error => console.error( error ) ) ;

  

  }, [] ) ;


  

  return (
    <div>

      <div className="mt-[5dvh] mb-[10dvh] text-center">  

        <h1 className="text-4xl font-bold"> 
            Auction Listing Page
        </h1>

        <p className="m-[2dvh] text-3xl">
            Please select an auction from the list below.
        </p>

      </div>

      { ( auctionListLoaded ) ? auctionListNode : "Loading..." }

    </div>

  )
}

export default AuctionListingPage
