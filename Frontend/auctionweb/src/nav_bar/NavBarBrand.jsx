import projectData from "../project/ProjectData"
import { Link } from "react-router"


function NavBarBrand() {

  
  return (
    <Link to={`${projectData.urlPrefixFrontendHome}/home_page`}>
      <div className="flex-none 
                      text-[SteelBlue]
                      text-center
                      p-[10px]
    
                      w-[100dvw]
                    
                      md:w-auto">
        
        <p className="text-5xl">
            Auction House
        </p>

      </div>
    </Link>
  )
}

export default NavBarBrand
