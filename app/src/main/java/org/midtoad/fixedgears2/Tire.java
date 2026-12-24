package org.midtoad.fixedgears2;

import java.util.Locale;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.content.Context;
import android.content.res.Configuration;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.util.Log;

public class Tire extends Activity {
	TextView selectionTire;
	private Spinner spinTire;
	int TIRE_INDEX = 2;
	public static final String PREFS_NAME = "gearsPrefs";
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		String languageToLoad  = "en_US";
		Locale locale = new Locale(languageToLoad);
		Locale.setDefault(locale);
		Configuration config = new Configuration();
		config.locale = locale;
		getBaseContext().getResources().updateConfiguration(config, null);

		setContentView(R.layout.tire);
		int tire_index;
	    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
        tire_index = mPrefs.getInt("tire_index",TIRE_INDEX);
    	String[] myDiameters = getResources().getStringArray(R.array.DIAMETERS);

	    /* we display a tire size in words, but we are interested in the diameter */
	    /* fetch the tire-size index, use that to find the correct entry in diameter list */
	    /* TODO: figure out how to use a Spinner containing both diameter & size, but only display size */
		spinTire=(Spinner)findViewById(R.id.tire_spinner);
        ArrayAdapter<CharSequence> adapterD = ArrayAdapter.createFromResource(
                this, R.array.TIRES, android.R.layout.simple_spinner_item);
		spinTire.setAdapter(adapterD);
		
		selectionTire = (TextView)findViewById(R.id.tire_selection);		

        String diam = myDiameters[tire_index];
        int diami = Integer.parseInt(diam);
      	
		spinTire.setSelection(tire_index);
		String tire_size = (String) spinTire.getItemAtPosition(tire_index);
		selectionTire.setText("I will use "+tire_size +" tires with "+diami+"mm diameter");
		
	    Button okButton = (Button) findViewById(R.id.button_tire_ok);
	    okButton.setOnClickListener(okOnClickListener);
	    Button cancelButton = (Button) findViewById(R.id.button_tire_cancel);
	    cancelButton.setOnClickListener(cancelOnClickListener);
	 
	}
    private Button.OnClickListener okOnClickListener = new Button.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
			SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
			int tire_index = (int) spinTire.getSelectedItemId();
			String[] myDiameters = getResources().getStringArray(R.array.DIAMETERS);
	        String diam = myDiameters[tire_index];
	        int diami = Integer.parseInt(diam);
			String tire_set = (String) spinTire.getItemAtPosition(tire_index);
			selectionTire.setText("I will use "+tire_set+" tires with "+diami+"mm diameter");
	        SharedPreferences.Editor ed = mPrefs.edit();
	        ed.putInt("tire_index", tire_index);
	        ed.putInt("diam_index", tire_index);
	        ed.putString("tire_size", tire_set);
	        ed.putInt("tire_diam", diami);
	        ed.commit();
			finish();
		}
    };
    
    private Button.OnClickListener cancelOnClickListener = new Button.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
			SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
	        int tire_index = mPrefs.getInt("tire_index",2);
	    	String[] myDiameters = getResources().getStringArray(R.array.DIAMETERS);
	        String diam = myDiameters[tire_index];
	        int diami = Integer.parseInt(diam);
			spinTire.setSelection(tire_index); 
			String tire_size = (String) spinTire.getItemAtPosition(tire_index);
			selectionTire.setText("I will use "+tire_size+" tires with "+diami+"mm diameter"); 
	        SharedPreferences.Editor ed = mPrefs.edit();
	        ed.putInt("tire_index", tire_index);
	        ed.putString("tire_size", tire_size);
	        ed.commit();
			finish();
		}
    };

}

