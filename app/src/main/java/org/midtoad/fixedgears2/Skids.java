
package org.midtoad.fixedgears2;

import java.util.Locale;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class Skids extends Activity {
	TextView skidsContent;
	TextView skidsResults;
	TextView skidsCombo;
	int iring_size;
	int icog_size;
	int ambi_set;
	int skid_patches;
	int skid_patches_ambi;
	String intro;
	String skids;
	public static final String PREFS_NAME = "gearsPrefs";
	RadioGroup skidsGroup;
	Button helpButton;
	Button viewButton;
	Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    	String languageToLoad  = "en_US";
    	Locale locale = new Locale(languageToLoad);
    	Locale.setDefault(locale);
    	Configuration config = new Configuration();
    	config.locale = locale;
    	getBaseContext().getResources().updateConfiguration(config, null);

        setContentView(R.layout.skids);
		int ring_index;
		int cog_index;
		String crank_size;
		String ring_size;
		String cog_size;
	    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);

		skidsResults = (TextView)findViewById(R.id.skid_results);
		skidsCombo   = (TextView)findViewById(R.id.skid_combo);
		skidsGroup = (RadioGroup)findViewById(R.id.group_skids);
		viewButton = (Button)findViewById(R.id.button_view);
		
		ring_size = mPrefs.getString("ring_size", "48");
		cog_size = mPrefs.getString("cog_size", "17");
		iring_size = Integer.parseInt(ring_size);
		icog_size = Integer.parseInt(cog_size);
        ring_index = mPrefs.getInt("ring_index", 20);
        cog_index = mPrefs.getInt("cog_index", 7);
        skid_patches = mPrefs.getInt("skid_patches", 3);
        skid_patches_ambi = mPrefs.getInt("skid_patches_ambi", 3);
        ambi_set = mPrefs.getInt("ambidextrous", 0);
		
        intro = getString(R.string.skid_results);
        String ring  = getString(R.string.alternate_ring_init);
        String cog   = getString(R.string.alternate_cog_init);
		skids = String.valueOf(skid_patches);

		skidsResults.setText(" "+intro+" "+skids+"  ");
		skidsCombo.setText("("+ring_size+ring+" x "+cog_size+cog+")");
		final RadioButton radio_oneleg = (RadioButton) findViewById(R.id.radio_oneleg);
		final RadioButton radio_twolegs = (RadioButton) findViewById(R.id.radio_twolegs);
		radio_twolegs.setOnClickListener(radio_listener);
		radio_oneleg.setOnClickListener(radio_listener);
		skidsResults.setOnClickListener(helpOnClickListener);
		viewButton.setOnClickListener(viewOnClickListener);
		
    }

    // RADIO BUTTON
    OnClickListener radio_listener = new OnClickListener() {
        public void onClick(View v) {
    	    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
	        SharedPreferences.Editor ed = mPrefs.edit();
            // Perform action on clicks
        	String msg = "";
      	    int ringToCheck = iring_size;
    	    int skid_patches2 = skid_patches;
            RadioButton rb = (RadioButton) v;

            /* If you are an ambidextrous skidder, and 
			the numerator of the original ratio is even, 
			the number of possible skid patches will double.
			in the case of ring < cog, even denominator causes doubling */
		    switch (skidsGroup.getCheckedRadioButtonId()) { 
		      case R.id.radio_oneleg: {
		    	  msg = " (One-legged skids)";
		    	  skid_patches2 = skid_patches;
		    	  ambi_set = 0;
				  break; 
		      	  }		
		      case R.id.radio_twolegs: {
		    	  msg = " (Two-legged skids)";
		    	  ambi_set = 1;
		    	  if (iring_size >= icog_size) 
		    		  ringToCheck = iring_size;
		    	  if (iring_size < icog_size)
		    		  ringToCheck = icog_size;
		    	  int sum = isOdd(ringToCheck);		    	  
		    	  if (sum == 0) 
		    		  skid_patches2 = skid_patches * 2;
		    	  else
		    		  skid_patches2 = skid_patches;
		    	  break;		    	  		
		      	  }
		    }
  		    skids = String.valueOf(skid_patches2);
		    skidsResults.setText(" "+intro+" "+skids+ "  ");

	        ed.putInt("skid_patches", skid_patches);
	        ed.putInt("skid_patches_ambi", skid_patches2);
	        ed.putInt("ambidextrous", ambi_set);
	        ed.commit();

		    /*
			Context context = getApplicationContext();
			CharSequence text = rb.getText(); 
			int duration = Toast.LENGTH_SHORT;
			Toast toast = Toast.makeText(context, text+msg, duration);
			toast.show(); */
		    }
        
        private int isOdd(int num) {
        	if ((num % 2) == 0)
        		/* return 0 for even or 1 for odd */
        		return 0;
        		else return 1;
        }
        
    };

    // HELP ICON
    private TextView.OnClickListener helpOnClickListener = new TextView.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
			context = getApplicationContext();
			SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
	        SharedPreferences.Editor ed = mPrefs.edit();
			switch (v.getId()) { 
			case R.id.skid_results: 
		        ed.putString("help_label", getString(R.string.skid_label));
		        ed.putString("help_text", getString(R.string.help_skidpatches));
		        ed.commit();
				break; 
			}
				Intent i = new Intent(context, Help.class); 
				startActivity(i); 
		}
    };

    // HELP BUTTON
    private Button.OnClickListener help2OnClickListener = new Button.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
			context = getApplicationContext();
			SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
	        SharedPreferences.Editor ed = mPrefs.edit();
			Intent i = new Intent(context, Help.class); 
			startActivity(i); 
		}
    };


    // VIEW BUTTON
    private Button.OnClickListener viewOnClickListener = new Button.OnClickListener(){
		/* @Override */
		public void onClick(View v) {
			context = getApplicationContext();
			SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
	        SharedPreferences.Editor ed = mPrefs.edit();
			Intent i = new Intent(context, SkidsView.class); 
			startActivity(i); 
		}
    };
}


