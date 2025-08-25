import projectData from "../../project/ProjectData"
import { useState, useEffect } from "react";
import { Link, useParams } from "react-router"

function ProductProfilePage() {

  document.title = "Product Profile Page" ;
  
  
  const { productId } = useParams() ;

  const [ productLoaded, setProductLoaded ] = useState( false ) ;
  const [ product, setProduct ] = useState( null ) ;


  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/products/${productId}` ;
  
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
            let currProduct = null ;

            productList = data ;

            if ( productList.length > 0 ) {

                currProduct = productList[ 0 ] ;

            }

            setProduct( currProduct ) ;
            setProductLoaded( true ) ;

        } )
        .catch( error => console.error( error ) ) ;

  

  }, [] ) ;





  return (
    <div>

      <div className="mt-[5dvh] mb-[10dvh] text-center">  

        <h1 className="text-4xl font-bold"> 
            Product Profile Page
        </h1>

        <p className="m-[2dvh] text-3xl">
            This page contains details about the following product: { ( productLoaded ) ? product.name : "Loading..." }.
        </p>

      </div>

      <div className="w-[100dvw]
                      mt-[10px]">
        <img className="m-auto
                        border-[30px]
                        border-[brown]" 
            src={ `${projectData.urlPrefixServer2}/product_images/product_${productId}.png` } 
            alt="Image for the Product" />
      </div>

      <div className="m-[10px]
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
                { ( productLoaded ) ? product.name : "Loading..." }
            </div>
        </div>
        <div className="w-[80%]
                        h-[50dvh]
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
                { ( productLoaded ) ? product.description : "Loading..." }
            </div>
        </div>
      </div>

      

    </div>

  )
}

export default ProductProfilePage
