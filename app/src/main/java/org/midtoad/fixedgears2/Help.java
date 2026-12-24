package org.midtoad.fixedgears2;

import java.text.DecimalFormat;
import java.util.Locale;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.util.Log;
import org.midtoad.fixedgears2.Euclid;
import org.midtoad.fixedgears2.R;

public class Help extends Activity {
	public String PREFS_NAME = "gearsPrefs";
	TextView helpLabel;
	TextView helpText;

	@Override
	public void onCreate(Bundle icicle) {
		SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);
		super.onCreate(icicle);

		String languageToLoad  = "en_US";
		Locale locale = new Locale(languageToLoad);
		Locale.setDefault(locale);
		Configuration config = new Configuration();
		config.locale = locale;
		getBaseContext().getResources().updateConfiguration(config, null);

		String help_label = mPrefs.getString("help_label", getString(R.string.help_label));
		Log.v("Help","------> help label from prefs="+getString(R.string.help_label));
		String help_text  = mPrefs.getString("help_text", getString(R.string.help_text));
		setContentView(R.layout.help);
		
		helpLabel = (TextView)findViewById(R.id.help_label);
		helpText  = (TextView)findViewById(R.id.help_text);
		
		helpLabel.setText(help_label);
		helpText.setText(help_text);
	}

}