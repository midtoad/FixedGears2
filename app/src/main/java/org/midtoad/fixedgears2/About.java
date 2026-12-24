
package org.midtoad.fixedgears2;

//import org.midtoad.fixedgears2.R;

import java.util.Locale;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;

public class About extends Activity {
   @Override
   protected void onCreate(Bundle savedInstanceState) {
      super.onCreate(savedInstanceState);

  	String languageToLoad  = "en_US";
	Locale locale = new Locale(languageToLoad);
	Locale.setDefault(locale);
	Configuration config = new Configuration();
	config.locale = locale;
	getBaseContext().getResources().updateConfiguration(config, null);
	setContentView(R.layout.about);
   }
}
