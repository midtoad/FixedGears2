package org.midtoad.fixedgears2;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;

import org.midtoad.fixedgears2.Skids;

import java.util.Locale;

public class FixedGears extends Activity implements OnClickListener {
    /** Called when the activity is first created. */
	public String PREFS_NAME = "gearsPrefs";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    	String languageToLoad  = "en_US";
    	Locale locale = new Locale(languageToLoad);
    	Locale.setDefault(locale);
    	Configuration config = new Configuration();
    	config.locale = locale;
    	getBaseContext().getResources().updateConfiguration(config, null);

        setContentView(R.layout.main);
        SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
        /* for user-selectable prefs */
        SharedPreferences prefs=PreferenceManager.getDefaultSharedPreferences(this);
        String unitSystem = prefs.getString("unit_names", "metric");       
        
    	int CRANK_INDEX = 2;
    	int RING_INDEX = 20;
    	int COG_INDEX = 7;
    	int TIRE_INDEX = 7;
    	int DIAM_INDEX = 7;
    	int DIAM = 694;
    	String DEVELOPMENT = "5.64";
    	String GEAR_RATIO = "2.59";
    	String GAIN_RATIO = "5.44";
    	String GEAR_INCHES = "64.3";
    	int SKID_PATCHES = 17;

    	
    	SharedPreferences.Editor ed = mPrefs.edit();
    	
        ed.putInt("crank_index", CRANK_INDEX);
        ed.putInt("ring_index", RING_INDEX);
        ed.putInt("cog_index", COG_INDEX);
        ed.putInt("tire_index", TIRE_INDEX);
        ed.putInt("diam_index", DIAM_INDEX);
        
		String[] myCranks = getResources().getStringArray(R.array.CRANKS);
		String crank_set = myCranks[CRANK_INDEX];
        ed.putString("crank_size", crank_set);
        String[] myChainrings = getResources().getStringArray(R.array.CHAINRINGS);
		String ring_set = myChainrings[RING_INDEX];
        ed.putString("ring_size", ring_set);
		String[] myCogs = getResources().getStringArray(R.array.COGS);
		String cog_set = myCogs[COG_INDEX];
        ed.putString("cog_size", cog_set);
		String[] myTires = getResources().getStringArray(R.array.TIRES);
		String tire_set = myTires[TIRE_INDEX];
		ed.putString("tire size", tire_set);
		String[] myDiameters = getResources().getStringArray(R.array.DIAMETERS);
		String diam_set = myDiameters[DIAM_INDEX];
		ed.putInt("tire_diam", Integer.parseInt(diam_set));
        ed.putString("development", DEVELOPMENT);
        ed.putString("gear_ratio", GEAR_RATIO);
        ed.putString("gain_ratio", GAIN_RATIO);
        ed.putString("gear_inches", GEAR_INCHES);
        ed.putInt("skid_patches", SKID_PATCHES);
        
        ed.commit();
        /*
		Context context = getApplicationContext();
		CharSequence text = msg;
		int duration = Toast.LENGTH_SHORT;
		Toast toast = Toast.makeText(context, text, duration);
		toast.show();
		*/
        

        // Set up click listeners for all the buttons
        View drivetrainButton = findViewById(R.id.drivetrain_button);
        drivetrainButton.setOnClickListener(this);
        View tireButton = findViewById(R.id.tire_button);
        tireButton.setOnClickListener(this);
        View skidButton = findViewById(R.id.skid_button);
        skidButton.setOnClickListener(this);
        View speedButton = findViewById(R.id.speed_button);
        speedButton.setOnClickListener(this);
        View alternateButton = findViewById(R.id.alternate_button);
        alternateButton.setOnClickListener(this);
        View aboutButton = findViewById(R.id.about_button);
        aboutButton.setOnClickListener(this);   
        prefs.registerOnSharedPreferenceChangeListener(prefListener); 

    }
    
	
	public void onClick(View v) {
	    switch (v.getId()) {
	    case R.id.drivetrain_button:
	       Intent i = new Intent(this, Drivetrain.class);
	       startActivity(i);
	       break;
	    case R.id.tire_button:
	       Intent i1 = new Intent(this, Tire.class);
	       startActivity(i1);
	       break;
	    case R.id.skid_button:
	       Intent i2 = new Intent(this, Skids.class);
	       startActivity(i2);
	       break;
	    case R.id.speed_button:
	       Intent i3 = new Intent(this, Speed.class);
	       startActivity(i3);
	       break;
	    case R.id.alternate_button:
	       Intent i4 = new Intent(this, Alternate.class);
	       startActivity(i4);
	       break;
	    case R.id.about_button:
	       Intent i5 = new Intent(this, About.class);
	       startActivity(i5);
	       break;
	    // More buttons go here (if any) ...
	       
	    }
	 }

	private SharedPreferences.OnSharedPreferenceChangeListener prefListener= 
		  new SharedPreferences.OnSharedPreferenceChangeListener() { 
		  public void onSharedPreferenceChanged(SharedPreferences sharedPrefs, String key) {
		    if (key.equals("unit_names")) { 
		    	// do stuff
		    	
		    } 
		  } 
		}; 

	  @Override 
	  public boolean onCreateOptionsMenu(Menu menu) { 
	    new MenuInflater(getApplication()).inflate(R.menu.option, menu); 
	    return(super.onCreateOptionsMenu(menu)); 
	  } 
	  
	  @Override
	  public boolean onOptionsItemSelected(MenuItem item) {
	  	switch (item.getItemId()) {
	  		case R.id.prefs:
	  			startActivity(new Intent(this, EditPreferences.class));
	  			return(true);

	  		case R.id.quits:
	  			finish();
	  			return(true);
	  	}

	  	return(super.onOptionsItemSelected(item));
	  }
}
