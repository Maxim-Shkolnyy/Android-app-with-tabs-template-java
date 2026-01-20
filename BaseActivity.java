package ro.androidapplication7;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/** Base Activity with shared menu logic. Extend this for all pages. */
public abstract class BaseActivity extends Activity
{
	protected abstract int getCurrentPageId();
	protected abstract int getLayoutId();
	protected int getTitleStringId() { return 0; }
	
	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		super.onCreate(savedInstanceState);
		setContentView(getLayoutId());
		
		if (getTitleStringId() != 0)
		{
			TextView t = (TextView)findViewById(R.id.txtTitle);
			if (t != null) t.setText(getTitleStringId());
		}
		setupMenu();
	}
	
	protected void setupMenu()
	{
		int cur = getCurrentPageId();
		setupBtn(R.id.menuBtnMain, MainActivity.class, cur);
		setupBtn(R.id.menuBtnOther1, Other1Activity.class, cur);
		setupBtn(R.id.menuBtnOther2, Other2Activity.class, cur);
		setupBtn(R.id.menuBtnOther3, Other3Activity.class, cur);
	}
	
	private void setupBtn(int id, final Class<?> cls, int cur)
	{
		Button b = (Button)findViewById(id);
		if (b == null) return;
		
		final boolean active = (id == cur);
		b.setTextColor(getColorCompat(active ? R.color.textActive : R.color.textPrimary));
		
		b.setOnClickListener(new View.OnClickListener() {
			public void onClick(View v) {
				if (!active) {
					Intent i = new Intent(BaseActivity.this, cls);
					i.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
					startActivity(i);
				}
			}
		});
	}
	
	/** Gets color compatible with API 21+ (avoids deprecated getColor warning) */
	@SuppressWarnings("deprecation")
	private int getColorCompat(int colorRes)
	{
		if (Build.VERSION.SDK_INT >= 23)
			return getResources().getColor(colorRes, getTheme());
		else
			return getResources().getColor(colorRes);
	}
}
