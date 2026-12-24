package org.midtoad.fixedgears2;

import java.text.DecimalFormat;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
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
import org.midtoad.fixedgears2.R;

public class Prefs {
	String PREFS_NAME = "gearsPrefs";
	Context context = null;
	/*
    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
	*/
    /*
	public void setPrefs(Context context) {
    	int CRANK_INDEX = 2;
    	int RING_INDEX = 20;
    	int COG_INDEX = 7;
    	int TIRE_INDEX = 7;
    	int DIAM_INDEX = 7;
    	String DEVELOPMENT = "5.64";
    	String GEAR_RATIO = "2.59";
    	String GAIN_RATIO = "5.44";
    	String GEAR_INCHES = "70.7";
    	int SKID_PATCHES = 17;

    	SharedPreferences.Editor ed = mPrefs.edit();
        ed.putInt("crank_index", CRANK_INDEX);
        ed.putInt("ring_index", RING_INDEX);
        ed.putInt("cog_index", COG_INDEX);
        ed.putInt("tire_index", TIRE_INDEX);
        ed.putInt("diam_index", DIAM_INDEX);
		String[] myCranks = context.getResources().getStringArray(R.array.CRANKS);
		String crank_set = myCranks[CRANK_INDEX];
        ed.putString("crank_size", crank_set);
        String[] myChainrings = context.getResources().getStringArray(R.array.CHAINRINGS);
		String ring_set = myChainrings[RING_INDEX];
        ed.putString("ring_size", ring_set);
		String[] myCogs = context.getResources().getStringArray(R.array.COGS);
		String cog_set = myCogs[COG_INDEX];
        ed.putString("cog_size", cog_set);
		String[] myTires = context.getResources().getStringArray(R.array.TIRES);
		String tire_set = myTires[TIRE_INDEX];
		ed.putString("tire size", tire_set);
		String[] myDiameters = context.getResources().getStringArray(R.array.DIAMETERS);
		String diam_set = myDiameters[DIAM_INDEX];
		ed.putInt("diameter", Integer.parseInt(diam_set));

        ed.putString("development", DEVELOPMENT);
        ed.putString("gear_ratio", GEAR_RATIO);
        ed.putString("gain_ratio", GAIN_RATIO);
        ed.putString("gear_inches", GEAR_INCHES);
        ed.putInt("skid_patches", SKID_PATCHES);
        
        ed.commit();
    }
    
	private SharedPreferences getSharedPreferences(String prefsName, int i) {
		// TODO Auto-generated method stub
		return null;
	}

	public SharedPreferences getPrefs() {
    	return mPrefs;
    }
*/
}
