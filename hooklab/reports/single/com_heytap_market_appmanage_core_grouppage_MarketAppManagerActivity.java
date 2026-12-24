package com.heytap.market.appmanage.core.grouppage;

import a.a.a.ach;
import a.a.a.c2g;
import a.a.a.cqh;
import a.a.a.dy7;
import a.a.a.ebh;
import a.a.a.ei8;
import a.a.a.fy2;
import a.a.a.l0g;
import a.a.a.wt8;
import a.a.a.zhd;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.market.appmanage.core.download.downloadmgr.DownloadManageFragment;
import com.heytap.market.appmanage.core.uninstall.ui.UninstallAppsFragment;
import com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.AppUpdateFragment;
import com.heytap.market.string.common.R;
import com.nearme.common.util.DeviceUtil;
import com.nearme.common.util.ToastUtil;
import com.nearme.module.ui.activity.BaseTabLayoutActivity;
import com.nearme.platform.util.LogUtility;
import com.nearme.uikit.widget.NearAppBarLayout;
import com.nearme.uikit.widget.appbar.MarketAppbarPageUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class MarketAppManagerActivity extends BaseTabLayoutActivity implements ei8 {

    /* JADX INFO: renamed from: ࢱ, reason: contains not printable characters */
    public static final String f71992 = "select_page";

    /* JADX INFO: renamed from: ࢲ, reason: contains not printable characters */
    public static final int f71993 = 0;

    /* JADX INFO: renamed from: ࢳ, reason: contains not printable characters */
    public static final int f71994 = 1;

    /* JADX INFO: renamed from: ࢴ, reason: contains not printable characters */
    public static final int f71995 = 2;

    /* JADX INFO: renamed from: ࢮ, reason: contains not printable characters */
    private ViewPager f71997;

    /* JADX INFO: renamed from: ࢰ, reason: contains not printable characters */
    private a f71999;

    /* JADX INFO: renamed from: ࢭ, reason: contains not printable characters */
    private final String f71996 = "MarketAppManagerActivity";

    /* JADX INFO: renamed from: ࢯ, reason: contains not printable characters */
    private int f71998 = 0;

    private class a extends FragmentPagerAdapter {

        /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
        private Map<Integer, Fragment> f72000;

        public a(FragmentManager fm) {
            super(fm, 1);
            this.f72000 = new HashMap();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 3;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        @NonNull
        public Fragment getItem(int position) {
            Fragment downloadManageFragment;
            Bundle extras = MarketAppManagerActivity.this.getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            MarketAppbarPageUtil.f86897.m96593(extras, MarketAppManagerActivity.this.m93938(3));
            if (position == 0) {
                downloadManageFragment = new AppUpdateFragment();
            } else {
                downloadManageFragment = position == 1 ? new DownloadManageFragment() : new UninstallAppsFragment();
            }
            downloadManageFragment.setArguments(extras);
            this.f72000.put(Integer.valueOf(position), downloadManageFragment);
            return downloadManageFragment;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            if (position == 0) {
                return MarketAppManagerActivity.this.getString(R.string.upgrade_title);
            }
            return position == 1 ? MarketAppManagerActivity.this.getString(R.string.tab_manager_downloaded) : MarketAppManagerActivity.this.getString(R.string.mk_my_apps);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void unregisterDataSetObserver(@NonNull DataSetObserver observer) {
            try {
                super.unregisterDataSetObserver(observer);
            } catch (IllegalStateException e2) {
                LogUtility.e("MarketAppManagerActivity", "registerToGlobalPlayerManager : " + e2.getMessage());
            }
        }

        /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
        public Fragment m80540(int position) {
            Map<Integer, Fragment> map = this.f72000;
            if (map == null || map.isEmpty() || position < 0 || position >= this.f72000.size()) {
                return null;
            }
            return this.f72000.get(Integer.valueOf(position));
        }
    }

    /* JADX INFO: renamed from: ຏ, reason: contains not printable characters */
    private void m80538() {
        this.f71998 = getIntent().getIntExtra("select_page", 0);
    }

    /* JADX INFO: renamed from: ຐ, reason: contains not printable characters */
    private void m80539() {
        c2g.m5755("5013", null);
        if (((dy7) fy2.m16208(dy7.class)).canLoginAccount()) {
            cqh.m7379(this, "oap://mk/history").m7418(l0g.m30143().m30167(this.f71999.m80540(this.f71997.getCurrentItem()))).m7422();
        } else {
            ToastUtil.getInstance(this).showQuickToast(DeviceUtil.isTablet() ? wt8.f54131.m60845().getPlatformThirdBrandUnSupportLogin() : wt8.f54131.m60845().getThirdBrandUnSupportLogin());
        }
    }

    @Override // com.nearme.module.ui.activity.BaseTabLayoutActivity, com.nearme.module.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewPager viewPager = new ViewPager(this);
        this.f71997 = viewPager;
        viewPager.setId(com.nearme.uikit.R.id.view_pager);
        setContentView(this.f71997);
        setStatusBarImmersive();
        setTitle(R.string.main_app_manager);
        m80538();
        a aVar = new a(getSupportFragmentManager());
        this.f71999 = aVar;
        this.f71997.setAdapter(aVar);
        this.f71997.setCurrentItem(this.f71998);
        this.f84191.setLayoutParams(new NearAppBarLayout.c(-1, ebh.m11644(this, 42.0f)));
        this.f84191.setTabTextSize(ebh.m11644(this, 16.0f));
        this.f84191.setupWithViewPager(this.f71997);
        if (ach.m885()) {
            return;
        }
        this.f84191.setBackgroundColor(getResources().getColor(com.support.appcompat.R.color.coui_color_background_with_card));
    }

    @Override // com.nearme.module.ui.activity.BaseActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!zhd.f60245.mo1232()) {
            return false;
        }
        getMenuInflater().inflate(com.heytap.market.appmanage.core.R.menu.menu_download_history, menu);
        return menu.findItem(com.heytap.market.appmanage.core.R.id.check_download_history) != null;
    }

    @Override // com.nearme.module.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (this.f71997 != null) {
            int intExtra = intent.getIntExtra("select_page", this.f71998);
            this.f71998 = intExtra;
            this.f71997.setCurrentItem(intExtra);
        }
    }

    @Override // com.nearme.module.ui.activity.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() != com.heytap.market.appmanage.core.R.id.check_download_history) {
            return super.onOptionsItemSelected(item);
        }
        m80539();
        return true;
    }

    @Override // a.a.a.ei8
    /* JADX INFO: renamed from: ࢤ */
    public COUIToolbar mo12292() {
        return this.f84192;
    }

    @Override // a.a.a.ei8
    /* JADX INFO: renamed from: ࢬ */
    public NearAppBarLayout mo12293() {
        return this.f84190;
    }

    @Override // a.a.a.ei8
    /* JADX INFO: renamed from: ࢭ */
    public COUITabLayout mo12294() {
        return this.f84191;
    }

    @Override // com.nearme.module.ui.activity.BaseTabLayoutActivity
    /* JADX INFO: renamed from: ഺ */
    public int mo79643() {
        return this.f71997.getCurrentItem();
    }
}
