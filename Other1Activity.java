package ro.androidapplication7;

public class Other1Activity extends BaseActivity
{
	@Override
	protected int getCurrentPageId() { return R.id.menuBtnOther1; }
	
	@Override
	protected int getLayoutId() { return R.layout.other; }
	
	@Override
	protected int getTitleStringId() { return R.string.other1; }
}
