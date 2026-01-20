package ro.androidapplication7;

public class Other2Activity extends BaseActivity
{
	@Override
	protected int getCurrentPageId() { return R.id.menuBtnOther2; }
	
	@Override
	protected int getLayoutId() { return R.layout.other; }
	
	@Override
	protected int getTitleStringId() { return R.string.other2; }
}
