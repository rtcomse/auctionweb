import { Outlet } from "react-router" ;
import NavBar from "../nav_bar/NavBar";
import LoginManager from "../login_box/LoginManager";


function DefaultLayout() {

  return (

    <LoginManager>
        <NavBar />
        <Outlet />
    </LoginManager>
    
  )
}

export default DefaultLayout