import projectData from "../../project/ProjectData"
import { useState, useEffect } from "react";
import { Link } from "react-router"


function ProductListingPage() {

  document.title = "Product Listing Page" ;


  const [ productListLoaded, setProductListLoaded ] = useState( false ) ;
  const [ productListNode, setProductListNode ] = useState( null ) ;


  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/products` ;
  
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

            let productList = [] ;
            let currProductListNode = null ;

            productList = data ;

            currProductListNode = (

                <div className="w-[100dvw]">

                    { productList.map( ( product ) => (

                        <Link to={`${projectData.urlPrefixFrontendHome}/product_profile_page/${product.id}`}>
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
                                  { `${product.name}` }
                              </button>
                            
                            </div>
                        </Link>

                    ) ) }

                 </div>

            ) ;

            setProductListNode( currProductListNode ) ;
            setProductListLoaded( true ) ;

        } )
        .catch( error => console.error( error ) ) ;

  

  }, [] ) ;


  

  return (
    <div>

      <div className="mt-[5dvh] mb-[10dvh] text-center">  

        <h1 className="text-4xl font-bold"> 
            Product Listing Page
        </h1>

        <p className="m-[2dvh] text-3xl">
            Please select a product from the list below.
        </p>

      </div>

      { ( productListLoaded ) ? productListNode : "Loading..." }

    </div>

  )
}

export default ProductListingPage
