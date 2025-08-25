import projectData from "../project/ProjectData";
import { use } from "react" ;
import NavBarBrand from "./NavBarBrand";
import NavBarLink from "./NavBarLink";
import LoginBox from "../login_box/LoginBox";


function NavBar() {

  
  return (
    <div className="flex flex-row flex-wrap
                    bg-[white]
                    border-b-[2px]
                    border-[SteelBlue]">
        <NavBarBrand />
        <NavBarLink content="Auctions" url={`${projectData.urlPrefixFrontendHome}/auction_listing_page`} />
        <NavBarLink content="Products" url={`${projectData.urlPrefixFrontendHome}/product_listing_page`} />
        <NavBarLink content="About" url={`${projectData.urlPrefixFrontendHome}/about_page`} />
        <div className="flex-1">

        </div>
        <LoginBox />
    </div>
  )
}

export default NavBar