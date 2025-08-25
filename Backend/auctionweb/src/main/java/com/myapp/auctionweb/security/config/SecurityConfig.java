package com.myapp.auctionweb.security.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.http.HttpMethod ;

import com.myapp.auctionweb.project.ProjectData;
import com.myapp.auctionweb.security.config.services.UserDetailsServiceAccount;



@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Value( "${com.myapp.auctionweb.security.csrf.activate}" )
	private String activateCsrf ;
	
	
	@Bean
	public SecurityFilterChain securityFilterChain ( HttpSecurity http ) throws Exception {
		
		Boolean enableCsrf = Boolean.valueOf( this.activateCsrf ) ;
		
		http.authorizeHttpRequests( ( authorize ) -> authorize
													.requestMatchers( "/auctions" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/init" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/refresh" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/close/next_bid_timeout" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/close/max_num_bids" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/insert" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/guest_usernames" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/helper_usernames" ).permitAll()
													.requestMatchers( "/auctions/{auctionId:^\\d+$}/insert/helper_bid" ).permitAll()
													.requestMatchers( "/auctions/**" ).hasRole( "ADMIN" )
													
													.requestMatchers( "/bid_configs/**" ).hasRole( "ADMIN" )
													
													.requestMatchers( "/products" ).permitAll()
													.requestMatchers( "/products/{productId:^\\d+$}" ).permitAll()
													.requestMatchers( "/products/**" ).hasRole( "ADMIN" )
													
													.requestMatchers( "/winners/**" ).hasRole( "ADMIN" )
													
													.requestMatchers( "/bid_queue/**" ).hasRole( "ADMIN" )
													
													.requestMatchers( "/accounts/create_account" ).permitAll()
													.requestMatchers( "/accounts/delete_account/current_user" ).hasRole( "USER" )
													.requestMatchers( "/accounts/**" ).hasRole( "ADMIN" )
													
													.requestMatchers( "/roles/**" ).hasRole( "ADMIN" )
													
													.anyRequest().permitAll() )
		    .httpBasic( Customizer.withDefaults() )
		    .formLogin( ( form ) -> form.loginProcessingUrl( ( new ProjectData() ).getUrlPrefixServer1() + 
		    		                                         "/login" ) )
		    .logout( ( form ) -> form.logoutRequestMatcher( PathPatternRequestMatcher.withDefaults().matcher( HttpMethod.GET , "/custom_logout" ) ) ) ;
		
		
		if ( !( enableCsrf ) ) {
			
			http.csrf( csrf -> csrf.disable() ) ;
			
		}
		
		
		return http.build() ;
		
	}
	
	
	
	@Bean
	public UserDetailsService userDetailsService () {
		
		return new UserDetailsServiceAccount() ;
		
	}
	
	@Bean
	public static PasswordEncoder passwordEncoder () {
		
		PasswordEncoder retPasswordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder() ;
		
		return retPasswordEncoder ;
		
	}
	
	@Bean
	public static RoleHierarchy roleHierarchy () {
		
		return RoleHierarchyImpl.withDefaultRolePrefix()
				                .role( "ADMIN" ).implies( "USER" )
				                .role( "GUEST" ).implies( "USER" )
				                .role( "HELPER" ).implies( "USER" )
				                .build() ;
		
	}
	
	
		

}
