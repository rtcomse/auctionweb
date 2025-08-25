

function HomePage() {

  document.title = "Home Page" ;
  

  return (
    <div>

      
      <div className="md:w-[80dvw] mt-[20dvh] mb-[10dvh] mx-auto p-[10dvh] text-center
                      border-[20px]
                      border-[SteelBlue]
                      rounded-4xl">  

        <h1 className="text-4xl font-bold text-[SteelBlue]"> 
            Welcome to the Auction House. 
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
        </div>

      </div>

      

    </div>

  )
}

export default HomePage
