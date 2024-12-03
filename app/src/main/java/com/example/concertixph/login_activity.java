
	 
	/*
	 *	This content is generated from the API File Info.
	 *	(Alt+Shift+Ctrl+I).
	 *
	 *	@desc 		
	 *	@file 		login
	 *	@date 		Tuesday 03rd of December 2024 01:03:25 AM
	 *	@title 		UI
	 *	@author 	
	 *	@keywords 	
	 *	@generator 	Export Kit v1.3.figma
	 *
	 */
	

package exportkit.figma;

import android.app.Activity;
import android.os.Bundle;


import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;

public class login_activity extends Activity {

	
	private View _bg__login;
	private ImageView login_background;
	private TextView login_forgotpass;
	private TextView login_signup;
	private View _login_loginbtn;
	private ImageView login_password;
	private ImageView login_emailaddress;
	private TextView login_title;

	@Override
	public void onCreate(Bundle savedInstanceState) {

		super.onCreate(savedInstanceState);
		setContentView(R.layout.login);

		
		_bg__login = (View) findViewById(R.id._bg__login);
		login_background = (ImageView) findViewById(R.id.login_background);
		login_forgotpass = (TextView) findViewById(R.id.login_forgotpass);
		login_signup = (TextView) findViewById(R.id.login_signup);
		_login_loginbtn = (View) findViewById(R.id._login_loginbtn);
		login_password = (ImageView) findViewById(R.id.login_password);
		login_emailaddress = (ImageView) findViewById(R.id.login_emailaddress);
		login_title = (TextView) findViewById(R.id.login_title);
	
		
		_login_loginbtn.setOnClickListener(new View.OnClickListener() {
		
			public void onClick(View v) {
				
				Intent nextScreen = new Intent(getApplicationContext(), homepage_activity.class);
				startActivity(nextScreen);
			
		
			}
		});
		
		
		//custom code goes here
	
	}
}
	
	