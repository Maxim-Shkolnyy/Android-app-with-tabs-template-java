package ro.androidapplication7;

public class MainActivity extends BaseActivity
{
	@Override
	protected int getCurrentPageId() { return R.id.menuBtnMain; }
	
	@Override
	protected int getLayoutId() { return R.layout.main; }
}
