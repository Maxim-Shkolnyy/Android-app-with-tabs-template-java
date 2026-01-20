package ro.androidapplication7;

public class Other3Activity extends BaseActivity
{
	@Override
	protected int getCurrentPageId() { return R.id.menuBtnOther3; }
	
	@Override
	protected int getLayoutId() { return R.layout.other; }
	
	@Override
	protected int getTitleStringId() { return R.string.other3; }
}
