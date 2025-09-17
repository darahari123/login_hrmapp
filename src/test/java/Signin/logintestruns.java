package Signin;

import POM.My_Info_Contactdetails;
import POM.changepassword;
import POM.login;
import POM.loginhrm;
import POM.logout;

public class logintestruns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		loginhrm x = new loginhrm();
		x.loginhr();
		
		
		login x1= new login();
		 x1.loginpage();
			
		My_Info_Contactdetails details= new My_Info_Contactdetails();
		details.info();
		details.Fill_contact();
		
		
     changepassword chng=new changepassword();
     chng.changepasswd();
	 
     
     logout out = new logout() ;
     out.logoutshrm();
    	 
     
		
		
		

		
		
	}



}
