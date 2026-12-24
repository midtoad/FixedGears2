package org.midtoad.fixedgears2;

import java.text.DecimalFormat;
import java.util.Locale;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

// This activity shows which alternative chain rings or cogs you can use to get the desired
// gear ratio if you don't have the appropriate ring or cog on hand

public class Alternate extends Activity implements RadioGroup.OnClickListener {
    TextView alternateResults;
    TextView alternateItems;
    TextView alternateHeader;
    TextView alternateInstructions;
    RadioGroup alternateGroup;
    Context context;
	public static final String PREFS_NAME = "gearsPrefs";
	DecimalFormat df0 = new DecimalFormat("#,###,#00");
	DecimalFormat df1 = new DecimalFormat( "#,###,#00.0" );
	DecimalFormat df2 = new DecimalFormat( "#,###,#00.00" );
	float gearRatio;
	int diami;
	int CRANK_INDEX = 2;
	int RING_INDEX = 20;
	int COG_INDEX = 7;
	int DIAM = 694;
	String GEAR_INCHES = "64.3";
	String COG_SIZE = "17";
	String RING_SIZE = "44";
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    	String languageToLoad  = "en_US";
    	Locale locale = new Locale(languageToLoad);
    	Locale.setDefault(locale);
    	Configuration config = new Configuration();
    	config.locale = locale;
    	getBaseContext().getResources().updateConfiguration(config, null);
        
        setContentView(R.layout.alternate);
        TextView mChoice;
		int ring_index;
		int cog_index;
		String crank_size;
		String ring_size;
		String cog_size;
		String tire_size;
		String gear_inches;
	    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);

		alternateResults = (TextView)findViewById(R.id.alternate_results);		
		alternateItems = (TextView)findViewById(R.id.alternate_items);		
		alternateGroup = (RadioGroup)findViewById(R.id.group_alternate);
		alternateHeader = (TextView)findViewById(R.id.alternate_header);
		alternateInstructions = (TextView)findViewById(R.id.alternate_instructions);		
		
		ring_size = mPrefs.getString("ring_size", "RING_SIZE");
		cog_size = mPrefs.getString("cog_size", COG_SIZE);
        ring_index = mPrefs.getInt("ring_index", RING_INDEX);
        cog_index = mPrefs.getInt("cog_index", COG_INDEX);
        gear_inches = mPrefs.getString("gear_inches", GEAR_INCHES);
        diami = mPrefs.getInt("diameter", DIAM);
		
		/* alternateResults.setText(ring_size
					+getString(R.string.alternate_ring_init) +" x " +cog_size
					+getString(R.string.alternate_cog_init)); */
        alternateResults.setText(ring_size +"x"+ cog_size + " " +getString(R.string.alternate_drivetrain)+
        		" : " +gear_inches+ " " +getString(R.string.text_gearinches_short));
		
		float ringf = Float.parseFloat(ring_size);
		float cogf = Float.parseFloat(cog_size);
		float r = ringf/cogf;
		gearRatio = new Float(df2.format(r)).floatValue(); 

		final RadioButton radio_chainring = (RadioButton) findViewById(R.id.radio_chainring);
		final RadioButton radio_cog = (RadioButton) findViewById(R.id.radio_cog);
		radio_chainring.setOnClickListener(radio_listener);
		radio_cog.setOnClickListener(radio_listener);
		alternateInstructions.setOnClickListener(helpOnClickListener);
    }
    
    // RADIO-BUTTONS
    OnClickListener radio_listener = new OnClickListener() {
        public void onClick(View v) {
            // Perform action on clicks
        	String msg;
            RadioButton rb = (RadioButton) v;
            /*
			Context context = getApplicationContext();
			 CharSequence text = rb.getText(); 
			CharSequence text = String.valueOf(gearRatio);
			int duration = Toast.LENGTH_SHORT;
			Toast toast = Toast.makeText(context, text, duration);
			toast.show(); */

    		/* Gear Inches: wheel diameter in inches x front sprocket / rear sprocket */

		    switch (alternateGroup.getCheckedRadioButtonId()) { 
		      case R.id.radio_chainring: 
		    	    /* ratio = chainring/cog, or required cog = available chainring / desired ratio */
					String[] myChainrings = getResources().getStringArray(R.array.CHAINRINGS);
					msg = "";
					for (String item:myChainrings) {
						float itemf = Float.parseFloat(item); 
						//allow cog size to nearest 0.1
						float cogr = new Float(df1.format(itemf/gearRatio)).floatValue(); 
						//allow cog size only to whole numbers
						float cogr0 = new Float(df0.format(cogr)).floatValue();
						String cogs = String.valueOf(cogr0);

						/* Gear Inches: wheel diameter in inches x ring/cog */
						float rr = itemf/cogr0;
						float gr = new Float(df2.format(rr)).floatValue(); 
			    		float gi = (float) (diami / 25.4 * gr);
			    		float gi2 = new Float(df1.format(gi)).floatValue(); 
			    		String gi2s = String.valueOf(gi2);
						msg += "   " +item+" | " +cogs + " | " +gi2s+"\n";
						}
					alternateItems.setText(msg);
					break; 
		      case R.id.radio_cog: 
		    	    /* ratio = chainring/cog, or required chainring = available cog * desired ratio */
					String[] myCogs = getResources().getStringArray(R.array.COGS);
					msg = "";
					for (String item:myCogs) {
						float itemf = Float.parseFloat(item); 
						//allow ring size to nearest 0.1
						float ringr = new Float(df1.format(itemf * gearRatio)).floatValue();
						//allow ring size only to whole numbers;
						float ringr0 = new Float(df0.format(ringr)).floatValue();
						String rings = String.valueOf(ringr0);

			    		/* Gear Inches: wheel diameter in inches x ring/cog */
						float rr = ringr0/itemf;
						float gr = new Float(df2.format(rr)).floatValue(); 
			    		float gi = (float) (diami / 25.4 * gr);
			    		float gi2 = new Float(df1.format(gi)).floatValue(); 
			    		String gi2s = String.valueOf(gi2);
						msg += "   " +rings+" | " +item + " | " +gi2s+ "\n";

					}
					alternateItems.setText(msg);
					break; 

			}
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
			case R.id.alternate_instructions: 
		        ed.putString("help_label", getString(R.string.alternate_label));
		        ed.putString("help_text", getString(R.string.help_alternate));
		        ed.commit();
				break; 
			}
				Intent i = new Intent(context, Help.class); 
				startActivity(i); 

		}

    };


	public void onClick(View arg0) {
		// TODO Auto-generated method stub
		
	}
}
