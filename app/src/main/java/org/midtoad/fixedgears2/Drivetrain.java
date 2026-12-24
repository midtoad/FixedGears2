package org.midtoad.fixedgears2;

import org.midtoad.fixedgears2.R;
import  org.midtoad.fixedgears2.Euclid;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.util.Log;

public class Drivetrain extends Activity {
	TextView selectionAll;
	TextView numGearRatio;
	TextView numGainRatio;
	TextView numGearInches;
	TextView numDevelopment;
	TextView numSkidPatches;
	TextView txtDevelopment;
	TextView txtGainRatio;
	TextView txtGearRatio;
	TextView txtGearInches;
	TextView txtSkidPatches;
	//TextView getHelp;
	private Spinner spinCrank;
	private Spinner spinRing;
	private Spinner spinCog;
	public String PREFS_NAME = "gearsPrefs";
	Context context;
	int CRANK_INDEX = 2;
	int RING_INDEX = 20;
	int COG_INDEX = 7;
	int TIRE_INDEX = 7;
	int DIAM_INDEX = 7;
	int DIAM = 694;
	Double DIST_METRIC = 1.0;
	Double DIST_IMPERIAL = 3.2808;
	Double SPEED_METRIC = 1.0;
	Double SPEED_IMPERIAL = 0.62137;
	String distName;
	String speedName;
	Double distMult;
	Double speedMult;
	String DEVELOPMENT = "5.64";
	String GEAR_RATIO = "2.59";
	String GAIN_RATIO = "5.44";
	String GEAR_INCHES = "70.7";
	int SKID_PATCHES = 17;
	NumberFormat nf = NumberFormat.getInstance(Locale.US);
	
	@Override
	public void onCreate(Bundle icicle) {
		super.onCreate(icicle);

		String languageToLoad  = "en_US";
		Locale locale = new Locale(languageToLoad);
		Locale.setDefault(locale);
		Configuration config = new Configuration();
		config.locale = locale;
		getBaseContext().getResources().updateConfiguration(config, null);
		
		setContentView(R.layout.drivetrain);
	    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
		
		spinCrank = (Spinner)findViewById(R.id.crank_spinner);
        ArrayAdapter<CharSequence> adapterA = ArrayAdapter.createFromResource(
                this, R.array.CRANKS, android.R.layout.simple_spinner_item);
		adapterA.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		spinCrank.setAdapter(adapterA);
		
		spinRing = (Spinner)findViewById(R.id.ring_spinner);
        ArrayAdapter<CharSequence> adapterB = ArrayAdapter.createFromResource(
                this, R.array.CHAINRINGS, android.R.layout.simple_spinner_item);
		adapterB.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		spinRing.setAdapter(adapterB);

		spinCog = (Spinner)findViewById(R.id.cog_spinner);
        ArrayAdapter<CharSequence> adapterC = ArrayAdapter.createFromResource(
                this, R.array.COGS, android.R.layout.simple_spinner_item);
		adapterC.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		spinCog.setAdapter(adapterC);

		selectionAll = (TextView)findViewById(R.id.all_selection);		

	    //getHelp = (TextView)findViewById(R.id.question1);
	    //getHelp.setOnClickListener(applyOnClickListener);

		int crank_index = mPrefs.getInt("crank_index", CRANK_INDEX);
        int ring_index = mPrefs.getInt("ring_index", RING_INDEX);
        int cog_index = mPrefs.getInt("cog_index", COG_INDEX);
        int tire_index = mPrefs.getInt("tire_index", TIRE_INDEX);
        int diam = mPrefs.getInt("tire_diam", DIAM);
		String[] myTireSizes = getResources().getStringArray(R.array.TIRES);
		String tire_size = myTireSizes[tire_index];
        /*
		Context context = getApplicationContext();
		String msg = "diameter="+diam_index;
		CharSequence text = msg;
		int duration = Toast.LENGTH_SHORT;
		Toast toast = Toast.makeText(context, text, duration);
		toast.show();
		*/ /*
		String[] myDiameters = getResources().getStringArray(R.array.DIAMETERS);
		String diam = myDiameters[diam_index];
		*/
	    spinCrank.setSelection(crank_index);
		spinRing.setSelection(ring_index);
		spinCog.setSelection(cog_index);
		String crank_size = (String) spinCrank.getItemAtPosition(crank_index);
		String ring_size = (String) spinRing.getItemAtPosition(ring_index);
		String cog_size = (String) spinCog.getItemAtPosition(cog_index);
		selectionAll.setText("Init w/ "+crank_size+" mm Crank, "+ring_size+"x"+cog_size + ", "
				+tire_size+" tire of "+diam+"mm diameter");
		
	    Button applyButton = (Button)findViewById(R.id.button_apply);
	    applyButton.setOnClickListener(applyOnClickListener);
	    Button okButton = (Button)findViewById(R.id.button_ok);
	    okButton.setOnClickListener(okOnClickListener);
	    Button cancelButton = (Button)findViewById(R.id.button_cancel);
	    cancelButton.setOnClickListener(cancelOnClickListener);	

		numGearRatio = (TextView)findViewById(R.id.num_gearratio);		
		numGainRatio = (TextView)findViewById(R.id.num_gainratio);		
		numGearInches = (TextView)findViewById(R.id.num_gearinches);
		numSkidPatches = (TextView)findViewById(R.id.num_skidpatches);		
		numDevelopment = (TextView)findViewById(R.id.num_development);
		txtDevelopment = (TextView)findViewById(R.id.text_development);
		txtDevelopment.setOnClickListener(helpOnClickListener);
		txtGainRatio = (TextView)findViewById(R.id.text_gainratio);
		txtGainRatio.setOnClickListener(helpOnClickListener);
		txtGearRatio = (TextView)findViewById(R.id.text_gearratio);
		txtGearRatio.setOnClickListener(helpOnClickListener);
		txtGearInches = (TextView)findViewById(R.id.text_gearinches);
		txtGearInches.setOnClickListener(helpOnClickListener);
		txtSkidPatches = (TextView)findViewById(R.id.text_skidpatches);
		txtSkidPatches.setOnClickListener(helpOnClickListener);
	
	}

	private void makeCalcs(Context context) {
		SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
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
	    		
        int diam_index = mPrefs.getInt("diam_index", DIAM_INDEX);
        int tire_index = mPrefs.getInt("tire_index", TIRE_INDEX);
		String[] myDiameters = getResources().getStringArray(R.array.DIAMETERS);
		String diam = myDiameters[diam_index];
		int diami = Integer.parseInt(diam);
		//Log.e("Message","------> Using tire diam.="+diami);
		String crank_set = (String) spinCrank.getItemAtPosition((int) spinCrank.getSelectedItemId());
		String ring_set = (String) spinRing.getItemAtPosition((int) spinRing.getSelectedItemId());
		String cog_set = (String) spinCog.getItemAtPosition((int) spinCog.getSelectedItemId());
		String[] myTireSizes = getResources().getStringArray(R.array.TIRES);
		String tire_set = myTireSizes[tire_index];
		selectionAll.setText("Using "+crank_set+" mm Crank, "+ring_set+"x"+cog_set + ", "
				+tire_set+" tire of "+diam+"mm diameter");

		DecimalFormat df1 = new DecimalFormat( "#,###,##0.0" );
		DecimalFormat df2 = new DecimalFormat( "#,###,##0.00" );
		float fcrank_set = Float.valueOf(crank_set).floatValue();
		float fring_set = Integer.parseInt(ring_set);
		int iring_set = Integer.parseInt(ring_set);
		float fcog_set = Integer.parseInt(cog_set);
		int icog_set = Integer.parseInt(cog_set);
		float gearRatio = fring_set/fcog_set;
		
		/* Development: Pi x Diameter (in mm) x front(teeth) / rear(teeth) /1000 (mm per m) */
		float dev = (float) (Math.PI * diami * gearRatio /1000.0 * distMult);
		// keep a copy of development in metric for use in Speed.Java
		Log.e("Message","------> Using development="+dev);
		float devm  = (float) (Math.PI * diami * gearRatio /1000.0);
		float dev2 = new Float(df2.format(dev)).floatValue(); 
		float dev2m = new Float(df2.format(devm)).floatValue(); 
		String dev2s = String.valueOf(dev2);
		String dev2ms = String.valueOf(dev2m);
		numDevelopment.setText(dev2s+" "+distName);

		/* Gear Ratio: front(teeth) / rear(teeth) */
		float g2 = new Float(df2.format(gearRatio)).floatValue();
        String g2s = String.valueOf(g2);
		numGearRatio.setText(g2s);
		
		/* Gain Ratio: Radius ratio X front(teeth) / rear(teeth) */
		float gr = diami / fcrank_set / 2 * gearRatio;
		float gr2 = new Float(df2.format(gr)).floatValue();
        String gr2s = String.valueOf(gr2);
		numGainRatio.setText(gr2s);
		
		/* Gear Inches: wheel diameter in inches x front sprocket / rear sprocket */
		float gi = (float) (diami / 25.4 * gearRatio);
		float gi2 = new Float(df1.format(gi)).floatValue(); 
		String gi2s = String.valueOf(gi2);
		numGearInches.setText(gi2s);
		
		
		/* Skid Patches:
		 * Look at your crank/cog ratio.
		44/16 simplifies to 11/4, so there would be 4 skid patches.			
		45/15 simplifies to 3/1 so there would only be 1 skid patch.		
		42/15 simplifies to 14/5, so there would be 5 skid patches.		
		43/15 can't be further simplified, so there would be 15 skid patches.
		
		This is based on the assumption that you always skid with the same foot forward.
		If you are an ambidextrous skidder, and the simplified ratio has an even numerator or denominator, 
			your number of skid patches will be the same.
		If you are an ambidextrous skidder, and both the numerator and denominator are odd, 
			the number of possible skid patches will be doubled.
		 */
		
        /* int sp = mPrefs.getInt("skid_patches", SKID_PATCHES); */
		int sp;
		int p;
		int q;
		int d = Euclid.gcd(iring_set, icog_set);
		/*
		int d2 = Euclid.gcd2(iring_set, icog_set);
		Context context = getApplicationContext();
		CharSequence text = "gcd="+d+", gcd2="+d2;
		int duration = Toast.LENGTH_LONG;
		Toast toast = Toast.makeText(context, text, duration);
		toast.show();
		*/
		sp = 1;
		if (iring_set < icog_set) {
			sp= icog_set / d; 		
	        if (d == 1)
	        	sp = icog_set;
        	}
		if (iring_set == icog_set) 
            sp = 1;
        if (iring_set > icog_set) {
            sp = icog_set / d;
	        if (d == 1)
	        	sp = icog_set;
        	}
        
		
		String sp2s = String.valueOf(sp);
		numSkidPatches.setText(sp2s);

        SharedPreferences.Editor ed = mPrefs.edit();
        ed.putInt("crank_index", (int) spinCrank.getSelectedItemId());
        ed.putInt("ring_index", (int) spinRing.getSelectedItemId());
        ed.putInt("cog_index", (int) spinCog.getSelectedItemId());
        ed.putString("crank_size", crank_set);
        ed.putString("ring_size", ring_set);
        ed.putString("cog_size", cog_set);

        ed.putString("development", dev2s);
        ed.putString("developmentm", dev2ms);
        ed.putString("gear_ratio", g2s);
        ed.putString("gain_ratio", gr2s);
        ed.putString("gear_inches", gi2s);
        ed.putInt("skid_patches", sp);
        
        ed.commit();		
	}
	
	// OK BUTTON
    private Button.OnClickListener okOnClickListener = new Button.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
			context = getApplicationContext();
			makeCalcs(context);
			/*
			Context context = getApplicationContext();
			CharSequence text = "I saved your selection";
			int duration = Toast.LENGTH_SHORT;
			Toast toast = Toast.makeText(context, text, duration);
			toast.show();
			*/
	        finish();
		}
    };

    // APPLY BUTTON
    private Button.OnClickListener applyOnClickListener = new Button.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
            FileOutputStream fOut;
            OutputStreamWriter osw;
            
            try {
				fOut = openFileOutput("FixedGearsErrors.txt", MODE_PRIVATE);
	            osw = new OutputStreamWriter(fOut); 
	            osw.write("Opened file to catch errors\n");
	            osw.flush();
				try {
				context = getApplicationContext();
				//context = null;
				} catch (Exception e) {
		                Log.e("FixedGears Exception", e.toString(), e);
			            osw.write("setting context\n");
			            osw.write(e +"\n");
			            osw.flush();
			            osw.close();
				}
				try {
				makeCalcs(context);	
				} catch (Exception e) {
		            Log.e("FixedGears Exception", e.toString(), e);
			            osw.write("making calcs\n");
			            osw.write(e +"\n");
			            osw.flush();
			            osw.close();
					}
				osw.close();
			} catch (FileNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (IOException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
			}
    };

    // CANCEL BUTTON
    private Button.OnClickListener cancelOnClickListener = new Button.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
		    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
			spinCrank.setSelection(CRANK_INDEX);
			spinRing.setSelection(RING_INDEX);
			spinCog.setSelection(COG_INDEX);
	        SharedPreferences.Editor ed = mPrefs.edit();
	        ed.putInt("crank_index", CRANK_INDEX);
	        ed.putInt("ring_index", RING_INDEX);
	        ed.putInt("cog_index", COG_INDEX);
			String[] myCranks = getResources().getStringArray(R.array.CRANKS);
			String crank_set = myCranks[CRANK_INDEX];
	        ed.putString("crank_size", crank_set);
			String[] myChainrings = getResources().getStringArray(R.array.CHAINRINGS);
			String ring_set = myChainrings[RING_INDEX];
	        ed.putString("ring_size", ring_set);
			String[] myCogs = getResources().getStringArray(R.array.COGS);
			String cog_set = myCogs[COG_INDEX];
	        ed.putString("cog_size", cog_set);
	        ed.putString("crank_size", crank_set);
	        ed.putString("ring_size", ring_set);
	        ed.putString("cog_size", cog_set);      
	        ed.putString("development", DEVELOPMENT);
	        ed.putString("gear_ratio", GEAR_RATIO);
	        ed.putString("gain_ratio", GAIN_RATIO);
	        ed.putString("gear_inches", GEAR_INCHES);
	        ed.putInt("skid_patches", SKID_PATCHES);
	        ed.commit();
	        selectionAll.setText("Reset to "+crank_set+" mm Crank, "+ring_set+"x"+cog_set);
	        finish();
		}
    };

    // HELP BUTTON
    private TextView.OnClickListener helpOnClickListener = new TextView.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
			context = getApplicationContext();
			SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
	        SharedPreferences.Editor ed = mPrefs.edit();
			switch (v.getId()) { 
			case R.id.text_development: 
		        ed.putString("help_label", getString(R.string.text_development));
		        ed.putString("help_text", getString(R.string.help_development));
		        ed.commit();
				break; 
			case R.id.text_gearratio: 
		        ed.putString("help_label", getString(R.string.text_gearratio));
		        ed.putString("help_text", getString(R.string.help_gearratio));
		        ed.commit();
				break; 
			case R.id.text_gainratio: 
		        ed.putString("help_label", getString(R.string.text_gainratio));
		        ed.putString("help_text", getString(R.string.help_gainratio));
		        ed.commit();
				break; 
			case R.id.text_gearinches: 
		        ed.putString("help_label", getString(R.string.text_gearinches));
		        ed.putString("help_text", getString(R.string.help_gearinches));
		        ed.commit();
				break; 
			case R.id.text_skidpatches: 
		        ed.putString("help_label", getString(R.string.text_skidpatches));
		        ed.putString("help_text", getString(R.string.help_skidpatches));
		        ed.commit();
			}
				Intent i = new Intent(context, Help.class); 
				startActivity(i); 

		}

    };


}
