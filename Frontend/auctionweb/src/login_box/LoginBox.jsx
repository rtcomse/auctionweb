import projectData from "../project/ProjectData";
import { use, useState, useRef } from "react" ;
import { LoginContext } from "../contexts/LoginContext";

function LoginBox() {

  const loginContext = use( LoginContext ) ;
  const loginContextRef = useRef( null ) ;
  loginContextRef.current = loginContext ;

  
  const [ showSignupModal, setShowSignupModal ] = useState( false ) ;
  const [ showDeleteModal, setShowDeleteModal ] = useState( false ) ;

  const showSignupModalClassNames = ( showSignupModal ) ? "fixed left-[0%] top-[0%] w-[100dvw] h-[100dvh] bg-[rgba(0,0,0,0.5)]" : "hidden" ;
  const showDeleteModalClassNames = ( showDeleteModal ) ? "fixed left-[0%] top-[0%] w-[100dvw] h-[100dvh] bg-[rgba(0,0,0,0.5)]" : "hidden" ;

  
  const usernameDisplayBlock = (

    <div className="inline-block
                    ml-[1dvw]

                    w-[100dvw]
                    
                    md:w-auto">

        <p className="inline-block 
                      font-bold">
            Username: 
        </p>
        <p className="inline-block 
                      pl-[0.5dvw]">

            { ( loginContext.loginInfoLoaded ) ? 
                loginContext.loginInfo.username :
                "Loading..." }
        </p>

    </div>

  ) ;

  const loginButton = (

    <div className="inline-block
                    ml-[1dvw]
                    font-bold

                    w-[100dvw]
                    
                    md:w-auto">

      <a href={ `${projectData.urlPrefixServer1}/login` }>

        <button className="inline-block
                          p-[1dvw]
                          border-[2px]
                          rounded-xl 

                          active:bg-[SteelBlue] 
                          active:text-[white] 

                          hover:shadow-xl/50 
                          hover:cursor-pointer" type="button">
            Login
        </button>

      </a>

    </div>

  ) ;

  const signupButton = (

    <div className="inline-block
                    ml-[1dvw]
                    font-bold

                    w-[100dvw]
                    
                    md:w-auto">

      <button className="inline-block
                          p-[1dvw]
                          border-[2px]
                          rounded-xl 

                          active:bg-[SteelBlue] 
                          active:text-[white] 

                          hover:shadow-xl/50 
                          hover:cursor-pointer" onClick={ () => setShowSignupModal( true ) } type="button">
          Sign Up
      </button>

    </div>

  ) ;

  const deleteButton = (

    <div className="inline-block
                    ml-[1dvw]
                    font-bold

                    w-[100dvw]
                    
                    md:w-auto">

      <button className="inline-block
                          p-[1dvw]
                          border-[2px]
                          rounded-xl 

                          active:bg-[SteelBlue] 
                          active:text-[white] 

                          hover:shadow-xl/50 
                          hover:cursor-pointer" onClick={ () => setShowDeleteModal( true ) } type="button">
          Delete
      </button>

    </div>

  ) ;

  const logoutButton = (

    <div className="inline-block
                    ml-[1dvw]
                    font-bold
                    
                    w-[100dvw]
                    
                    md:w-auto">

      <a href={ `${projectData.urlPrefixServer1}/custom_logout` }>

        <button className="inline-block
                          p-[1dvw]
                          border-[2px]
                          rounded-xl 

                          active:bg-[SteelBlue] 
                          active:text-[white] 

                          hover:shadow-xl/50 
                          hover:cursor-pointer" type="button">
            Logout
        </button>

      </a>

    </div>

  ) ;


  const signupModal = (

    <div className={ showSignupModalClassNames }>
      <div className="flex flex-col justify-center m-[10dvw] p-[2dvw] bg-[white] border-[2px] rounded-4xl border-[SteelBlue]">
        <div className="flex justify-start">
          <div className="m-[10px] text-4xl font-bold">
            Sign up
          </div>
        </div>
        <hr />
        <div className="p-[5dvw]">
          <form id="signup_form_id_1" 
                action={ `${projectData.urlPrefixServer1}/accounts/create_account` } 
                method="post">
            <div>
              <label for="signup_form_username"> Username: </label>
              <input className="outline-[2px]" 
                      id="signup_form_username" type="text" name="username" maxlength="40" required/> 
            </div>

            <br />

            <div>
              <label for="signup_form_password"> Password: </label>  
              <input className="outline-[2px]" 
                      id="signup_form_password" type="password" name="password" maxlength="40" required />  
            </div>             

          </form>
        </div>
        <hr />
        <div className="flex justify-end">
          <div>
            <button className="p-[10px] m-[10px] ml-[10px] border-[2px] border-[Grey] rounded-2xl bg-[Grey] text-xl font-bold text-[white] active:bg-[white] active:text-[Grey] hover:shadow-xl/50 hover:cursor-pointer" onClick={ () => setShowSignupModal( false ) } type="button" form="signup_form_id_1">
              Close
            </button>
            <button className="p-[10px] m-[10px] ml-[10px] border-[2px] border-[DeepSkyBlue] rounded-2xl bg-[DeepSkyBlue] text-xl font-bold text-[white] active:bg-[white] active:text-[DeepSkyBlue] hover:shadow-xl/50 hover:cursor-pointer" type="reset" form="signup_form_id_1">
              Reset
            </button>
            <button className="p-[10px] m-[10px] ml-[10px] border-[2px] border-[SteelBlue] rounded-2xl bg-[SteelBlue] text-xl font-bold text-[white] active:bg-[white] active:text-[SteelBlue] hover:shadow-xl/50 hover:cursor-pointer" type="submit" form="signup_form_id_1">
              Submit
            </button>
          </div>
        </div>
      </div>
    </div>

  ) ;



  const deleteModal = (

    <div className={ showDeleteModalClassNames }>
      <div className="flex flex-col justify-center m-[10dvw] p-[2dvw] bg-[white] border-[2px] rounded-4xl border-[SteelBlue]">
        <div className="flex justify-start">
          <div className="m-[10px] text-4xl font-bold">
            Delete Account
          </div>
        </div>
        <hr />
        <div>
          <form id="delete_form_id_1" 
                action={ `${projectData.urlPrefixServer1}/accounts/delete_account/current_user` } 
                method="post">

            <p className="m-[100px] text-2xl">
              Delete this account?
            </p>             

          </form>
        </div>
        <hr />
        <div className="flex justify-end">
          <div>
            <button className="p-[10px] m-[10px] ml-[10px] border-[2px] border-[Grey] rounded-2xl bg-[Grey] text-xl font-bold text-[white] active:bg-[white] active:text-[Grey] hover:shadow-xl/50 hover:cursor-pointer" onClick={ () => setShowDeleteModal( false ) } type="button" form="delete_form_id_1">
              Close
            </button>
            <button className="p-[10px] m-[10px] ml-[10px] border-[2px] border-[DeepSkyBlue] rounded-2xl bg-[DeepSkyBlue] text-xl font-bold text-[white] active:bg-[white] active:text-[DeepSkyBlue] hover:shadow-xl/50 hover:cursor-pointer" type="reset" form="delete_form_id_1">
              Reset
            </button>
            <button className="p-[10px] m-[10px] ml-[10px] border-[2px] border-[SteelBlue] rounded-2xl bg-[SteelBlue] text-xl font-bold text-[white] active:bg-[white] active:text-[SteelBlue] hover:shadow-xl/50 hover:cursor-pointer" type="submit" form="delete_form_id_1">
              Submit
            </button>
          </div>
        </div>
      </div>
    </div>

  ) ;




  return (
    <div className="flex-none
                    text-[SteelBlue]
                    text-center
                    text-xl
                    p-[10px]
    
                    w-[100dvw]
                    
                    md:w-auto">

        { usernameDisplayBlock }
        
        { ( loginContext.loginInfoLoaded && !loginContext.loginInfo.isLoggedIn ) ? 
            signupButton :
            null }
        { ( loginContext.loginInfoLoaded && !loginContext.loginInfo.isLoggedIn ) ? 
            loginButton :
            null }
        { ( loginContext.loginInfoLoaded && loginContext.loginInfo.isLoggedIn ) ? 
            deleteButton :
            null }
        { ( loginContext.loginInfoLoaded && loginContext.loginInfo.isLoggedIn ) ? 
            logoutButton :
            null }

        { ( loginContext.loginInfoLoaded ) ? 
            signupModal :
            null }
        { ( loginContext.loginInfoLoaded ) ? 
            deleteModal :
            null }


    </div>
  )
}

export default LoginBox