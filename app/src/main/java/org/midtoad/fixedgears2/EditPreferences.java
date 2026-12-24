package org.midtoad.fixedgears2;

import java.util.Locale;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle; 
import android.preference.PreferenceActivity; 
import android.preference.PreferenceManager;

public class EditPreferences extends PreferenceActivity { 
	// Option names and default values 
	private static final String OPT_UNITS = "units"; 
	private static final boolean OPT_UNITS_DEF = false; 
	@Override 
	protected void onCreate(Bundle savedInstanceState) { 
	super.onCreate(savedInstanceState); 

	String languageToLoad  = "en_US";
	Locale locale = new Locale(languageToLoad);
	Locale.setDefault(locale);
	Configuration config = new Configuration();
	config.locale = locale;
	getBaseContext().getResources().updateConfiguration(config, null);
	
	addPreferencesFromResource(R.xml.preferences); 
	} 
	
	/** Get the current value of the units option */ 
	public static boolean getUnits(Context context) { 
	return PreferenceManager.getDefaultSharedPreferences(context) 
	.getBoolean(OPT_UNITS, OPT_UNITS_DEF); 
	} 

} 
