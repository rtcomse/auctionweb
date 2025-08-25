import projectData from "../project/ProjectData";
import { useState, useEffect } from "react";
import { Link, useParams } from "react-router"
import { LoginContext } from "../contexts/LoginContext";

function LoginManager( { children } ) {


  class LoginInfo {

    constructor ( isLoggedIn, username ) {

        this.isLoggedIn = isLoggedIn ;
        this.username = username ;

    }

  }

  const [ loginInfoLoaded, setLoginInfoLoaded ] = useState( false ) ;
  const [ loginInfo, setLoginInfo ] = useState( null ) ;

  const [ loginInfoReload, setLoginInfoReload ] = useState( null ) ;


  useEffect( () => {


    const fetchUrl = `${projectData.urlPrefixServer1}/user_details/current_user/username` ;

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

            const usernameList = data ;

            let currLoginInfo = null ;

            if ( usernameList.length > 0 ) {

                currLoginInfo = new LoginInfo( true, usernameList[ 0 ] ) ;

                setLoginInfo( currLoginInfo ) ;
                setLoginInfoLoaded( true ) ;

            }
            else {

                currLoginInfo = new LoginInfo( false, "Not Logged In." ) ;

                setLoginInfo( currLoginInfo ) ;
                setLoginInfoLoaded( true ) ;

            }

        } )
        .catch( error => console.error( error ) ) ;


  }, [ loginInfoReload ] ) ;

  

  const loginContextValue = {

    loginInfoLoaded: loginInfoLoaded,
    setLoginInfoLoaded: setLoginInfoLoaded,

    loginInfo: loginInfo,
    setLoginInfo:setLoginInfo,

    loginInfoReload: loginInfoReload ,
    setLoginInfoReload: setLoginInfoReload


  } ;





  return (
    <LoginContext value={ loginContextValue }>

        { children }        

    </LoginContext>

  )
}

export default LoginManager
