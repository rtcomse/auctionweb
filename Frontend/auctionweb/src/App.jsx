import projectData from "./project/ProjectData";
import { createBrowserRouter,
         createRoutesFromElements,
         RouterProvider,
         Route } from "react-router" ;
import HomePage from "./pages/home_page/HomePage";
import AboutPage from "./pages/about_page/AboutPage";
import ProductListingPage from "./pages/product_listing_page/ProductListingPage";
import ProductProfilePage from "./pages/product_profile_page/ProductProfilePage";
import AuctionListingPage from "./pages/auction_listing_page/AuctionListingPage";
import AuctionProfilePage from "./pages/auction_profile_page/AuctionProfilePage";
import DefaultLayout from "./layouts/DefaultLayout";



function App() {

  const router = createBrowserRouter(

    createRoutesFromElements(

      <Route path={`${projectData.urlPrefixFrontendHome}/`} element={<DefaultLayout />} >
        <Route index element={<HomePage />} />
        <Route path="home_page" element={<HomePage />} />
        <Route path="about_page" element={<AboutPage />} />
        <Route path="product_listing_page" element={<ProductListingPage />} />
        <Route path="product_profile_page/:productId" element={<ProductProfilePage />} />
        <Route path="auction_listing_page" element={<AuctionListingPage />} />
        <Route path="auction_profile_page/:auctionId" element={<AuctionProfilePage />} />
      </Route>

    )
    
  ) ;
  

  return (
    <RouterProvider router={router} />
  )
}

export default App
