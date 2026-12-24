package org.midtoad.fixedgears2;

import java.text.DecimalFormat;
import java.util.Locale;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

public class Speed extends Activity implements SeekBar.OnSeekBarChangeListener {   
    SeekBar mSeekBar;
	TextView speedResults;
	TextView cadenceDefaultNum;
	TextView speedDefaultNum;
	TextView cadenceCurrentNum;
	TextView speedCurrentNum;
	TextView cadenceMin;
	TextView cadenceActual;
	TextView cadenceMax;
	TextView speedName1;
	TextView speedName2; 
	Context context;
	Double DIST_METRIC = 1.0;
	Double DIST_IMPERIAL = 3.2808;
	Double SPEED_METRIC = 1.0;
	Double SPEED_IMPERIAL = 0.62137;
	Double dev2kmh = 16.66667;
	String distName;
	String speedName;
	Double distMult;
	Double speedMult;
	public static final String PREFS_NAME = "gearsPrefs";
	int CADENCE_MIN = 0;
	int CADENCE = 90;
	int CADENCE_MAX = 200;
	String s1 = String.valueOf(CADENCE_MIN);
	String s2 = String.valueOf(CADENCE);
	String s3 = String.valueOf(CADENCE_MAX);

	float SPEED;
	DecimalFormat df1 = new DecimalFormat( "#,###,#00.0" );
	DecimalFormat df2 = new DecimalFormat( "#,###,#00.00" );
   
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		String languageToLoad  = "en_US";
		Locale locale = new Locale(languageToLoad);
		Locale.setDefault(locale);
		Configuration config = new Configuration();
		config.locale = locale;
		getBaseContext().getResources().updateConfiguration(config, null);
		
		setContentView(R.layout.speed);
		int crank_index;
		int ring_index;
		int cog_index;
		int tire_index;
		int tire_diam;
		String crank_size;
		String ring_size;
		String cog_size;
		String tire_size;
		String development;
		String developmentm;
	    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
		context = getApplicationContext();

    	/* String[] myUnitNames = getResources().getStringArray(R.array.unit_names); */
    	String[] myDistances = getResources().getStringArray(R.array.distance);
    	String[] mySpeeds = getResources().getStringArray(R.array.speed);
	    if (EditPreferences.getUnits(context)) { 
	    	// if true, we are using metric
	    	distName = myDistances[0];
	    	speedName = mySpeeds[0];
	    	distMult = DIST_METRIC;
	    	speedMult = SPEED_METRIC;
	    	}
	    else {
	    	distName = myDistances[1];
	    	speedName = mySpeeds[1];
	    	distMult = DIST_IMPERIAL;
	    	speedMult = SPEED_IMPERIAL;
	    }

	    speedResults = (TextView)findViewById(R.id.speed_results);
		cadenceMin = (TextView)findViewById(R.id.cadence_min);
		cadenceActual = (TextView)findViewById(R.id.cadence_actual);
		cadenceMax = (TextView)findViewById(R.id.cadence_max);
	    cadenceMin.setText(" "+s1);
	    cadenceActual.setText(" "+s2);
	    cadenceMax.setText(" "+s3);
        mSeekBar = (SeekBar)findViewById(R.id.seek);
        mSeekBar.setProgress(CADENCE);
        mSeekBar.setOnSeekBarChangeListener(this);

		cadenceDefaultNum = (TextView)findViewById(R.id.cadence_default_num);
		speedDefaultNum = (TextView)findViewById(R.id.speed_default_num);
		cadenceCurrentNum = (TextView)findViewById(R.id.cadence_current_num);
		speedCurrentNum = (TextView)findViewById(R.id.speed_current_num);	
		
		speedName1 = (TextView)findViewById(R.id.speed_name1);
		speedName1.setText(speedName);
		speedName2 = (TextView)findViewById(R.id.speed_name2);
		speedName2.setText(speedName);
		
		crank_size = mPrefs.getString("crank_size", "180");
		ring_size = mPrefs.getString("ring_size", "60");
		cog_size = mPrefs.getString("cog_size", "10");
        tire_size = mPrefs.getString("tire_size","31");
        tire_diam = mPrefs.getInt("tire_diam", 750);
        crank_index = mPrefs.getInt("crank_index", 2);
        ring_index = mPrefs.getInt("ring_index", 20);
        cog_index = mPrefs.getInt("cog_index", 7);
        tire_index = mPrefs.getInt("tire_index",2);
        development = mPrefs.getString("development","7.5");
        developmentm = mPrefs.getString("developmentm","7.5");
		
		speedResults.setText(crank_size+" mm Crank, "
				+ring_size+"x"+cog_size+ " drivetrain, " +tire_size +" tires of "
				+tire_diam+"mm diameter");
		
		/* To calculate speed for any cadence, make use of Development: 1 rev of pedals = Xm development
		 * If we know the cadence in rpm, we can calculate the development in m/min. 
		 * Then multiply by 60 min/hr and divide by 1000 to put in km/h, i.e. divide by 1000/60 = 100/6 = 16.66667
		 */
		
		/* development needs to be calculated here since tire size may changed after Drivetrain screen was visited */
		/* Development: Pi x Diameter (mm) x front(teeth) / rear(teeth) /1000 (mm per m) */
		float fring_set = Integer.parseInt(ring_size);
		float fcog_set = Integer.parseInt(cog_size);
		float gearRatio = fring_set/fcog_set;
		float devf = (float) (Math.PI * tire_diam * gearRatio /1000.0);	
		/* float devf = Float.parseFloat(development); */
		double speed = CADENCE * devf / dev2kmh * speedMult;
		float speed2 = new Float(df1.format(speed)).floatValue(); 
		String speed2s = String.valueOf(speed2);
		cadenceDefaultNum.setText(s2);
		speedDefaultNum.setText(speed2s);
		/* set initial value of "current" to the same as the default */
		cadenceCurrentNum.setText(s2);
		speedCurrentNum.setText(speed2s);

	    }

		public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
		    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
			String developmentm;
						
	        developmentm = mPrefs.getString("developmentm","7.5");
			float devf = Float.parseFloat(developmentm);
			double speed = (progress * devf / dev2kmh) * speedMult;
			float speed3 = new Float(df1.format(speed)).floatValue(); 
			String speed3s = String.valueOf(speed3);
			//String progresss = String.valueOf(progress);
			String s4 = String.valueOf(progress);
			cadenceCurrentNum.setText(" "+s4);
			cadenceActual.setText(" "+s4);
			speedCurrentNum.setText(" "+speed3s);
			
		}

		public void onStartTrackingTouch(SeekBar seekBar) {
	        /* mTrackingText.setText(getString(R.string.seekbar_tracking_on)); */
			
		}

		public void onStopTrackingTouch(SeekBar seekBar) {
	        /* mTrackingText.setText(getString(R.string.seekbar_tracking_off)); */
			
		}
 }
