package org.midtoad.fixedgears2;

import java.text.DecimalFormat;
import java.util.Locale;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;

// In this activity we draw a wheel with spokes and red dots to indicate where the skid patches will occur.

public class SkidsView extends Activity { 
	@Override
	public void onCreate(Bundle savedInstanceState) { 
		super.onCreate(savedInstanceState); 

		String languageToLoad  = "en_US";
		Locale locale = new Locale(languageToLoad);
		Locale.setDefault(locale);
		Configuration config = new Configuration();
		config.locale = locale;
		getBaseContext().getResources().updateConfiguration(config, null);
		setContentView(new GraphicsView(this));
	}
	
	public class GraphicsView extends View { 
		public GraphicsView(Context context) {
		super(context);
		} 
		@Override 
		protected void onDraw(Canvas canvas) {
			int iring_size;
			int icog_size;
			int skid_patches;
			int skid_patches_ambi;
			int ns = 1;
			String intro;
			String skids;
			String PREFS_NAME = "gearsPrefs";
			int ring_index;
			int cog_index;
			int ambi_set;
			String crank_size;
			String ring_size;
			String cog_size;
			String sided = getString(R.string.sided);
		    SharedPreferences mPrefs = getSharedPreferences(PREFS_NAME, 0);

			ring_size = mPrefs.getString("ring_size", "60");
			cog_size = mPrefs.getString("cog_size", "10");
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

			String drivetrain = "Using " +ring_size +ring +" x " +cog_size +cog;
			//cx, cy are circle centre, cr is radius
			DisplayMetrics dm = new DisplayMetrics(); 
			getWindowManager().getDefaultDisplay().getMetrics(dm); 
			int screenWidth = dm.widthPixels; 
			int screenHeight = dm.heightPixels;
			//Log.i("Message","-------> Screen Width,Height="+screenWidth+","+screenHeight);

			//coordinates of circle centre and radius; (0,0) is top left of screen
			int cx = screenWidth/2 - 100;
			int cy = screenHeight/2 - 100;
			int cr;
			// is screen wide or tall?
			if (cx > cy) {
				cr = cy - 100;
			}
			else {
				cr = cx - 100;
			}
			//int cr = 125;

			double dx = cx;
			double dy = cy;
			double dx1 = dx;
			double dy1 = dy;
			float ex = cx;
			float ey = cy;
			float th;
			float th2;
			//th is text height used for displaying number of skid patches
			//test for QVGA screens, reduce text size 
			if ((screenHeight <= 320) | (screenWidth <= 320)) {
				th  = 20;
				th2 = 30;
			}
			else {
				th  = 30;
				th2 = 60;
			}
			//float th = 10;
			switch (ambi_set) {
			case 0 : {
				ns = skid_patches;
				sided = String.valueOf(ns) +" "+ getString(R.string.radio_oneleg) +" "+ getString(R.string.text_skidpatches);
				break;
			}
			case 1 : {
				ns = skid_patches_ambi;
				sided = String.valueOf(ns) +" "+ getString(R.string.radio_twolegs) +" "+ getString(R.string.text_skidpatches);
				break;
			}
			}
			double rad = 180.0 / Math.PI;
			DecimalFormat df1 = new DecimalFormat( "###0.0" );
			DecimalFormat df2 = new DecimalFormat( "###0.00" );
			Path circle = new Path(); 
			Path sp = new Path();
			Paint cPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
			Paint sPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
			Paint wPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
			Paint tPaint = new Paint();
			canvas.drawColor(Color.WHITE);
			cPaint.setColor(Color.BLACK);
			sPaint.setColor(Color.RED);
			wPaint.setColor(Color.WHITE);
			tPaint.setColor(Color.BLUE);
			//say how many skids patches we are using
			tPaint.setTextSize(th);
			tPaint.setTextAlign(Paint.Align.LEFT);
			//now say what drivetrain we are using
			canvas.drawText(drivetrain, 20, 50, tPaint);

			// Now draw circle
			circle.addCircle(cx, cy, cr, Direction.CCW); //x, y, radius
			canvas.drawPath(circle, cPaint);
			circle.addCircle(cx, cy, cr, Direction.CCW); //x, y, radius
			canvas.drawPath(circle, wPaint);
			//System.out.println(cx+","+cy+","+cr);
			//Log.i("Message","----->"+cx+","+cy+","+cr);

			double angle = 360.0 / ns / rad;
			for (int i = 0; i < ns; i++) {
				double rangle = angle * (i+1);
				double ranglea = rangle * rad;
				double cos = Math.cos(rangle);
				double sin = Math.sin(rangle);
				dx = cx + cos * cr;
				dy = cy + sin * cr;

				//NumberFormat nf_en = NumberFormat.getInstance(Locale.ENGLISH);
				//String number_ge = nf_en.format();

				//Log.i("----->", "i="+i+", a="+rangle+", "+cos+", "+sin);
				String s1;
				s1 = "===> dx="+Double.toString(dx);
				String s2;
				s2 = "===> dy="+Double.toString(dy);
				//System. out. println(s1+s2);
				//Log.i("----->"+s1+", "+s2);
				//Log.i(s1,s2);
				//Log.i(s2);
				ex = Float.parseFloat(df2.format(dx));
				ey = Float.parseFloat(df2.format(dy));
				//draw spokes to represent skids patches
				canvas.drawLine(cx, cy, ex, ey, cPaint);
				// add red dot to highlight skid patches
				sp.addCircle(ex, ey, 20, Direction.CW);
				canvas.drawPath(sp, sPaint);
			}
			//say what chainring and cog we are using
			tPaint.setTextSize(th2);
			tPaint.setTextAlign(Paint.Align.LEFT);
			canvas.drawText(sided, 20, getHeight()-40, tPaint);
		}
	}
}
