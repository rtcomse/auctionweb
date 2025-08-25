

function AboutPage() {

  document.title = "About Page" ;
  

  return (
    <div>

      
      <div className="md:w-[80dvw] mt-[20dvh] mb-[10dvh] mx-auto p-[10dvh] text-left
                      border-[20px]
                      border-[SteelBlue]
                      rounded-4xl">  

        <h1 className="text-4xl font-bold text-[SteelBlue] text-center"> 
            About 
        </h1>

        <div className="m-[2dvh] text-3xl">
            <p>
              This is an auction website.
            </p>
            <p>
              Users can browse all the auctions for various products.
            </p>
            <p>
              Users can participate in auctions by placing bids.
            </p>
            <br />
            <p>
                The navigation bar at the top can be used to visit the Auction Listing Page by clicking on "Auctions".
            </p>
            <br />
            <p>
                The navigation bar at the top can be used to visit the Product Listing Page by clicking on "Products".
            </p>
        </div>

      </div>
      <div className="md:w-[80dvw] mt-[20dvh] mb-[10dvh] mx-auto p-[10dvh] text-left
                      border-[20px]
                      border-[SteelBlue]
                      rounded-4xl">  

        <h1 className="text-4xl font-bold text-[SteelBlue] text-center"> 
            Auction Listing Page 
        </h1>

        <div className="m-[2dvh] text-3xl">
            <p>
              The Auction Listing Page lists all the auctions.
            </p>
            <p>
              Users can click on one of the auctions in the list to go to the Auction Profile Page for that auction.
            </p>
        </div>

      </div>
      <div className="md:w-[80dvw] mt-[20dvh] mb-[10dvh] mx-auto p-[10dvh] text-left
                      border-[20px]
                      border-[SteelBlue]
                      rounded-4xl">  

        <h1 className="text-4xl font-bold text-[SteelBlue] text-center"> 
            Auction Profile Page 
        </h1>

        <div className="m-[2dvh] text-3xl">
            <p>
              The Auction Profile Page lists all the details for a particular auction.
            </p>
            <br />
            <p>
              This page contains a scaled down image of the product being auctioned.
            </p>
            <p>
              The "Product Details" section includes relevant details about the product.
            </p>
            <br />
            <p>
                The "Configuration" section contains all the configuration information for the auction.
            </p>
            <p>
                After each bid, the auction will wait for "Next Bid Timeout" seconds for the next bid to be placed.
                If no new bid is placed within that time interval, the auction is closed.
            </p>
            <p>
                The auction will be closed after "Maximum Number of Bids" have been received.
            </p>
            <p>
                The value of the first bid must be "Starting Bid".
            </p>
            <p>
                Each subsequent bid value must be at an increment of "Bid Increment".
            </p>
            <br />
            <p>
                The "Place Bid" section allows the user to place a bid by clicking the "Bid" button.
            </p>
            <p>
                The value of the bid that will be placed is "Next Bid Amount".
            </p>
            <p>
                The auction will accept the user's bid if it is the highest bid it has received up to that point.
                Otherwise, the auction will ignore the user's bid.
            </p>
            <br />
            <p>
                The "Auction Status" section shows the current status of the auction.
            </p>
            <p>
                The "Status" of the auction shows whether the auction is currently opened or closed.
            </p>
            <p>
                If the "Status" of the auction is closed, then "Closed Reason" shows whether the auction was closed 
                because the timeout for the next bid has expired or 
                because the maximum number of bids has been reached.
            </p>
            <p>
                The "Next Bid Timer" shows the number of seconds left until
                the timeout for the next bid expires.
                Each time a new bid is placed, the "Next Bid Timer" resets.
            </p>
            <p>
                The "Number of Bids" shows the number of bids that have been accepted by the auction so far.
            </p>
            <br />
            <p>
                The "Bid History" section shows a list of all the bids that have been accepted by the auction so far
                in reverse chronological order.
            </p>
        </div>
      </div>
      <div className="md:w-[80dvw] mt-[20dvh] mb-[10dvh] mx-auto p-[10dvh] text-left
                      border-[20px]
                      border-[SteelBlue]
                      rounded-4xl">  

            <h1 className="text-4xl font-bold text-[SteelBlue] text-center"> 
                Product Listing Page 
            </h1>

            <div className="m-[2dvh] text-3xl">
                <p>
                  The Product Listing Page lists all the products to be auctioned.
                </p>
                <p>
                  Users can click on one of the products in the list to go to the Product Profile Page for that product.
                </p>
            </div>

      </div>
      <div className="md:w-[80dvw] mt-[20dvh] mb-[10dvh] mx-auto p-[10dvh] text-left
                      border-[20px]
                      border-[SteelBlue]
                      rounded-4xl">  

        <h1 className="text-4xl font-bold text-[SteelBlue] text-center"> 
            Product Profile Page 
        </h1>

        <div className="m-[2dvh] text-3xl">
            <p>
              The Product Profile Page lists all the details for a particular product.
            </p>
            <br />
            <p>
              This page contains a full image of the product.
            </p>
            <p>
              The "Product Details" section includes relevant details about the product.
            </p>
        </div>
      </div>

      
      

      

    </div>

  )
}

export default AboutPage
