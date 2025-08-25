import { NavLink } from "react-router"


function NavBarLink( props ) {


  function navLinkClassName ( { isActive } ) {

    const activeClassName = "text-[white]" +
                            " bg-[DarkBlue]" + 
                            " inline-block" + 
                            " p-[0.5dvw]" +
                            " rounded-xl" ;

    const notActiveClassName = "inline-block" + 
                               " p-[0.5dvw]" +
                               " rounded-xl"  ;

    if ( isActive ) {

      return activeClassName ;

    }
    else {

      return notActiveClassName ;

    }

  }


  return (
    <div className="flex-none 
                    text-[SteelBlue]
                    text-center
                    p-[1dvw]
                    pl-[2dvw]
    
                    w-[100dvw]
                    
                    md:w-auto">

        <p className="text-2xl">
            <NavLink to={ props.url } className={ navLinkClassName }>

              { props.content }

            </NavLink>
        </p>

    </div>
  )
}

export default NavBarLink