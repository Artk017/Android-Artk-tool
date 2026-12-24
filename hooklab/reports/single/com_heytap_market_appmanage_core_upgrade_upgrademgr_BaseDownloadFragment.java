package com.heytap.market.appmanage.core.upgrade.upgrademgr;

import a.a.a.b98;
import a.a.a.ebh;
import a.a.a.ezf;
import a.a.a.fy2;
import a.a.a.jq3;
import a.a.a.jrb;
import a.a.a.l0g;
import a.a.a.ma6;
import a.a.a.mv8;
import a.a.a.n0g;
import a.a.a.na6;
import a.a.a.o19;
import a.a.a.q41;
import a.a.a.qa6;
import a.a.a.qz4;
import a.a.a.s16;
import a.a.a.tz7;
import a.a.a.uph;
import a.a.a.xb8;
import a.a.a.zb8;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.heytap.card.api.fragment.BaseLoadingFragment;
import com.heytap.cdo.card.domain.dto.CardDto;
import com.heytap.cdo.card.domain.dto.ViewLayerWrapDto;
import com.heytap.cdo.card.domain.dto.entity.ViewFoot;
import com.heytap.cdo.client.download.api.data.LocalDownloadInfo;
import com.heytap.cdo.client.module.statis.exposure.ExposurePage;
import com.heytap.market.appmanage.core.R;
import com.nearme.common.util.AppUtil;
import com.nearme.common.util.ListUtils;
import com.nearme.module.ui.presentation.Presenter;
import com.nearme.network.internal.NetWorkError;
import com.nearme.uikit.widget.CDOListView;
import com.nearme.uikit.widget.base.ILoadView;
import com.timeTracker.KeyApiTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseDownloadFragment<T> extends BaseLoadingFragment<T> implements zb8 {

    /* JADX INFO: renamed from: ࢬ, reason: contains not printable characters */
    protected View f72510;

    /* JADX INFO: renamed from: ࢭ, reason: contains not printable characters */
    protected CDOListView f72511;

    /* JADX INFO: renamed from: ࢮ, reason: contains not printable characters */
    protected Context f72512;

    /* JADX INFO: renamed from: ࢯ, reason: contains not printable characters */
    protected final Map<String, String> f72513 = new HashMap();

    /* JADX INFO: renamed from: ࢰ, reason: contains not printable characters */
    private ExposurePage f72514;

    /* JADX INFO: renamed from: ࢱ, reason: contains not printable characters */
    private ExposurePage f72515;

    /* JADX INFO: renamed from: ࢲ, reason: contains not printable characters */
    private ExposurePage f72516;

    /* JADX INFO: renamed from: ࢳ, reason: contains not printable characters */
    private qa6 f72517;

    /* JADX INFO: renamed from: ࢴ, reason: contains not printable characters */
    private qa6 f72518;

    /* JADX INFO: renamed from: ࢶ, reason: contains not printable characters */
    private qa6 f72519;

    /* JADX INFO: renamed from: ࢷ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> f72520;

    /* JADX INFO: renamed from: ࢸ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> f72521;

    /* JADX INFO: renamed from: ࢹ, reason: contains not printable characters */
    protected LinearLayout.LayoutParams f72522;

    /* JADX INFO: renamed from: ࢺ, reason: contains not printable characters */
    protected b98 f72523;

    /* JADX INFO: renamed from: ࢻ, reason: contains not printable characters */
    protected View f72524;

    /* JADX INFO: renamed from: ࢼ, reason: contains not printable characters */
    protected Fragment f72525;

    class a implements AbsListView.OnScrollListener {
        a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i1, int i2) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int scrollState) {
            if (scrollState == 0) {
                BaseDownloadFragment.this.mo80024();
            } else if (scrollState == 1 || scrollState == 2) {
                BaseDownloadFragment.this.mo80019();
            }
        }
    }

    class b extends ExposurePage {
        b(String statPageKey) {
            super(statPageKey);
        }

        @Override // com.heytap.cdo.client.module.statis.exposure.ExposurePage
        public List<ma6> getExposures() {
            ArrayList arrayList = new ArrayList();
            List<ma6> listMo80147 = BaseDownloadFragment.this.mo80147();
            if (listMo80147 != null && listMo80147.size() > 0) {
                arrayList.addAll(listMo80147);
            }
            return arrayList;
        }
    }

    class c extends ExposurePage {
        c(String statPageKey) {
            super(statPageKey);
        }

        @Override // com.heytap.cdo.client.module.statis.exposure.ExposurePage
        public List<ma6> getExposures() {
            ArrayList arrayList = new ArrayList();
            List<ma6> listM81329 = BaseDownloadFragment.this.m81329();
            if (listM81329 != null && listM81329.size() > 0) {
                arrayList.addAll(listM81329);
            }
            return arrayList;
        }

        @Override // com.heytap.cdo.client.module.statis.exposure.ExposurePage
        public boolean needCheckStatPageVisible() {
            return false;
        }
    }

    class d extends ExposurePage {
        d(String statPageKey) {
            super(statPageKey);
        }

        @Override // com.heytap.cdo.client.module.statis.exposure.ExposurePage
        public List<ma6> getExposures() {
            ArrayList arrayList = new ArrayList();
            List<ma6> listM81330 = BaseDownloadFragment.this.m81330();
            if (listM81330 != null && listM81330.size() > 0) {
                arrayList.addAll(listM81330);
            }
            return arrayList;
        }

        @Override // com.heytap.cdo.client.module.statis.exposure.ExposurePage
        public boolean needCheckStatPageVisible() {
            return false;
        }
    }

    class e extends jrb<jq3<ViewLayerWrapDto>> {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        private int f72530 = 0;

        e() {
        }

        @Override // a.a.a.jrb
        /* JADX INFO: renamed from: Ԩ */
        public void mo1183(NetWorkError error) {
        }

        @Override // a.a.a.jrb
        /* JADX INFO: renamed from: Ԫ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1184(jq3<ViewLayerWrapDto> response) {
            List<CardDto> cards;
            if (response != null) {
                ViewLayerWrapDto viewLayerWrapDtoM26823 = response.m26823();
                if (viewLayerWrapDtoM26823 != null) {
                    l0g.m30143().m30170(this);
                    BaseDownloadFragment.this.m81328(this, viewLayerWrapDtoM26823, n0g.m35061(response));
                    HashMap map = new HashMap();
                    StringBuilder sb = new StringBuilder();
                    int i = this.f72530 + 1;
                    this.f72530 = i;
                    sb.append(i);
                    sb.append("");
                    map.put("downloadRecommendRequestTimes", sb.toString());
                    l0g.m30143().m30156(this, map);
                    BaseDownloadFragment.this.mo80023(viewLayerWrapDtoM26823.getCards());
                    BaseDownloadFragment.this.m81344(ebh.m11644(AppUtil.getAppContext(), 114.0f));
                    ViewFoot viewFoot = viewLayerWrapDtoM26823.getViewFoot();
                    if (viewFoot != null && (cards = viewFoot.getCards()) != null && cards.size() > 0) {
                        ((mv8) fy2.m16208(mv8.class)).initStatPageInfo(l0g.m30143().m30167(BaseDownloadFragment.this), BaseDownloadFragment.this.f72513);
                        ((mv8) fy2.m16208(mv8.class)).initDataAndShow(cards.get(0));
                    }
                }
                na6.m35814().mo6669(BaseDownloadFragment.this.m81337());
            }
        }
    }

    class f extends jrb<jq3<ViewLayerWrapDto>> {
        f() {
        }

        @Override // a.a.a.jrb
        /* JADX INFO: renamed from: Ԩ */
        public void mo1183(NetWorkError error) {
        }

        @Override // a.a.a.jrb
        /* JADX INFO: renamed from: Ԫ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1184(jq3<ViewLayerWrapDto> response) {
            List<CardDto> cards;
            if (response != null) {
                KeyApiTracker.m102458(BaseDownloadFragment.this.f72525, response);
                ViewLayerWrapDto viewLayerWrapDtoM26823 = response.m26823();
                if (viewLayerWrapDtoM26823 != null) {
                    BaseDownloadFragment.this.m81328(this, viewLayerWrapDtoM26823, n0g.m35061(response));
                    List<CardDto> cards2 = viewLayerWrapDtoM26823.getCards();
                    if (!ListUtils.isNullOrEmpty(cards2)) {
                        BaseDownloadFragment.this.m81343(cards2);
                        na6.m35814().mo6669(BaseDownloadFragment.this.m81340());
                    }
                    BaseDownloadFragment.this.m81344(ebh.m11644(AppUtil.getAppContext(), 52.0f));
                    ViewFoot viewFoot = viewLayerWrapDtoM26823.getViewFoot();
                    if (viewFoot == null || (cards = viewFoot.getCards()) == null || cards.size() <= 0) {
                        return;
                    }
                    ((mv8) fy2.m16208(mv8.class)).initStatPageInfo(l0g.m30143().m30167(BaseDownloadFragment.this), BaseDownloadFragment.this.f72513);
                    ((mv8) fy2.m16208(mv8.class)).initDataAndShow(cards.get(0));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ၛ, reason: contains not printable characters */
    private Map<String, String> m81326(int pageId) {
        HashMap map = new HashMap();
        map.put("page_id", String.valueOf(pageId));
        map.put("module_id", "");
        map.put(ezf.f12764, pageId + "_" + tz7.f48034.m53604().getNewAppManagerPageTag());
        map.putAll(m81332());
        return map;
    }

    /* JADX INFO: renamed from: ႎ, reason: contains not printable characters */
    private void m81327() {
        if (this.f72514 != null) {
            na6.m35814().mo6666(this.f72514.mStatPageKey);
        }
        if (this.f72515 != null) {
            na6.m35814().mo6666(this.f72515.mStatPageKey);
        }
        if (this.f72516 != null) {
            na6.m35814().mo6666(this.f72516.mStatPageKey);
        }
    }

    @Override // com.heytap.card.api.fragment.BaseLoadingFragment, com.nearme.module.ui.view.LoadDataView
    public void hideLoading() {
        ILoadView iLoadView = this.f64952;
        if (iLoadView != null) {
            iLoadView.mo75008(false);
        }
    }

    @Override // com.heytap.card.api.fragment.BaseLoadingFragment, com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f72512 = getContext();
        this.f72525 = this;
        this.f72513.put("stat_page_key", l0g.m30143().m30167(this));
        l0g.m30143().m30173(this, m81326(mo80086()));
        this.f72522 = new LinearLayout.LayoutParams(-1, -2);
        if (mo80088()) {
            ((xb8) fy2.m16208(xb8.class)).registerStateObserver(this, s16.f43815);
            ((xb8) fy2.m16208(xb8.class)).registerStateObserver(this, s16.f43814);
            qz4.m45830().mo14300(mo80084());
        }
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f72521 != null) {
            l0g.m30143().m30168(this.f72521);
        }
        if (this.f72520 != null) {
            l0g.m30143().m30168(this.f72520);
        }
        if (mo80088()) {
            ((xb8) fy2.m16208(xb8.class)).unregisterStateObserver(this, s16.f43815);
            ((xb8) fy2.m16208(xb8.class)).unregisterStateObserver(this, s16.f43814);
            qz4.m45830().mo14312(mo80084());
        }
        ((mv8) fy2.m16208(mv8.class)).onDestroy();
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, a.a.a.mh8
    public void onFragmentGone() {
        super.onFragmentGone();
        mo80019();
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m81327();
        ((mv8) fy2.m16208(mv8.class)).onViewPause();
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        mo80024();
        ((mv8) fy2.m16208(mv8.class)).initStatPageInfo(l0g.m30143().m30167(this), this.f72513);
        ((mv8) fy2.m16208(mv8.class)).onViewResume(getActivity());
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        KeyApiTracker.m102461(this.f72525, null);
        mo80087();
        mo80089();
    }

    @Override // com.heytap.card.api.fragment.BaseLoadingFragment
    /* JADX INFO: renamed from: ຓ */
    public View mo72453(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.f72510 = inflater.inflate(m81331(), container, false);
        mo80021();
        m81334();
        mo80020(this.f72510);
        return this.f72510;
    }

    /* JADX INFO: renamed from: ຠ */
    protected abstract void mo80018(int height);

    @CallSuper
    /* JADX INFO: renamed from: ຨ */
    protected void mo80019() {
        if (this.f72514 != null) {
            na6.m35814().mo6667(this.f72514);
        }
        if (this.f72515 != null) {
            na6.m35814().mo6667(this.f72515);
        }
        if (this.f72516 != null) {
            na6.m35814().mo6667(this.f72516);
        }
    }

    /* JADX INFO: renamed from: ຩ */
    protected abstract BaseAdapter mo80083();

    /* JADX INFO: renamed from: ຬ, reason: contains not printable characters */
    protected void m81328(Object host, ViewLayerWrapDto result, String reqId) {
        HashMap map = new HashMap();
        map.put("page_id", String.valueOf(mo80086()));
        map.put("req_id", reqId);
        if (result.getStat() != null) {
            map.putAll(result.getStat());
        }
        Bundle arguments = this.f64954;
        if (arguments == null) {
            arguments = getArguments();
        }
        map.put("module_id", arguments != null ? new q41(arguments).m43504("") : "");
        map.put(ezf.f12764, mo80086() + "_" + tz7.f48034.m53604().getNewAppManagerPageTag());
        l0g.m30143().m30156(host, map);
    }

    /* JADX INFO: renamed from: ໞ, reason: contains not printable characters */
    protected List<ma6> m81329() {
        return null;
    }

    /* JADX INFO: renamed from: ໟ */
    protected abstract o19<String, LocalDownloadInfo> mo80084();

    /* JADX INFO: renamed from: ྈ */
    protected abstract String mo80085();

    /* JADX INFO: renamed from: ྉ, reason: contains not printable characters */
    protected List<ma6> m81330() {
        return null;
    }

    /* JADX INFO: renamed from: ྌ, reason: contains not printable characters */
    protected int m81331() {
        return R.layout.fragment_update_manager;
    }

    /* JADX INFO: renamed from: ဢ */
    protected abstract int mo80086();

    /* JADX INFO: renamed from: ဨ */
    protected List<ma6> mo80147() {
        return null;
    }

    /* JADX INFO: renamed from: ၚ, reason: contains not printable characters */
    protected Map<String, String> m81332() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: ၜ */
    protected void mo80020(View mContentView) {
    }

    /* JADX INFO: renamed from: ၝ, reason: contains not printable characters */
    protected b98 m81333() {
        if (this.f72523 == null) {
            this.f72523 = qz4.m45830().mo14324(this.f72512);
        }
        return this.f72523;
    }

    /* JADX INFO: renamed from: ၡ, reason: contains not printable characters */
    protected void m81334() {
    }

    /* JADX INFO: renamed from: ၥ */
    protected void mo80021() {
        CDOListView cDOListView = (CDOListView) this.f72510.findViewById(R.id.update_list);
        this.f72511 = cDOListView;
        cDOListView.setSelector(com.nearme.uikit.R.drawable.transparent);
        mo80018(this.f64954.getInt("key_empty_header_view_height"));
        this.f72511.setAdapter((ListAdapter) mo80083());
        this.f72511.setClipToPadding(false);
        this.f72511.setDivider(null);
        this.f72511.addOnScrollListener(new a());
    }

    /* JADX INFO: renamed from: ၦ */
    protected abstract Presenter mo80087();

    /* JADX INFO: renamed from: ၮ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> m81335() {
        if (this.f72521 == null) {
            this.f72521 = new e();
            Intent intent = getActivity().getIntent();
            l0g.m30143().m30154(this.f72521, uph.m55382(intent), uph.m55383(intent), null);
        }
        return this.f72521;
    }

    /* JADX INFO: renamed from: ၯ, reason: contains not printable characters */
    protected qa6 m81336() {
        if (this.f72518 == null) {
            this.f72518 = new qa6(this.f72512, l0g.m30143().m30167(m81335()), m81337());
        }
        return this.f72518;
    }

    /* JADX INFO: renamed from: ၰ, reason: contains not printable characters */
    protected ExposurePage m81337() {
        if (this.f72515 == null) {
            this.f72515 = new c(l0g.m30143().m30167(m81335()));
        }
        return this.f72515;
    }

    /* JADX INFO: renamed from: ၵ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> m81338() {
        if (this.f72520 == null) {
            this.f72520 = new f();
            Intent intent = getActivity().getIntent();
            l0g.m30143().m30154(this.f72520, uph.m55382(intent), uph.m55383(intent), null);
        }
        return this.f72520;
    }

    /* JADX INFO: renamed from: ၶ, reason: contains not printable characters */
    protected qa6 m81339() {
        if (this.f72519 == null) {
            this.f72519 = new qa6(this.f72512, l0g.m30143().m30167(m81338()), m81340());
        }
        return this.f72519;
    }

    /* JADX INFO: renamed from: ၷ, reason: contains not printable characters */
    protected ExposurePage m81340() {
        if (this.f72516 == null) {
            this.f72516 = new d(l0g.m30143().m30167(m81338()));
        }
        return this.f72516;
    }

    /* JADX INFO: renamed from: ၸ, reason: contains not printable characters */
    protected ExposurePage m81341() {
        if (this.f72514 == null) {
            this.f72514 = new b(l0g.m30143().m30167(this));
        }
        return this.f72514;
    }

    /* JADX INFO: renamed from: ၹ, reason: contains not printable characters */
    protected qa6 m81342() {
        if (this.f72517 == null) {
            this.f72517 = new qa6(this.f72512, l0g.m30143().m30167(this), m81341());
        }
        return this.f72517;
    }

    /* JADX INFO: renamed from: ၺ */
    protected abstract boolean mo80088();

    /* JADX INFO: renamed from: ၻ */
    protected abstract boolean mo80022();

    /* JADX INFO: renamed from: ၼ, reason: contains not printable characters */
    protected void m81343(List<CardDto> list) {
    }

    /* JADX INFO: renamed from: ၽ */
    protected abstract void mo80023(List<CardDto> responseList);

    /* JADX INFO: renamed from: ၾ, reason: contains not printable characters */
    protected void m81344(int paddingBottom) {
        CDOListView cDOListView = this.f72511;
        if (cDOListView == null || paddingBottom == cDOListView.getPaddingBottom()) {
            return;
        }
        CDOListView cDOListView2 = this.f72511;
        cDOListView2.setPadding(cDOListView2.getPaddingLeft(), this.f72511.getPaddingTop(), this.f72511.getPaddingRight(), paddingBottom);
    }

    @CallSuper
    /* JADX INFO: renamed from: ၿ */
    protected void mo80024() {
        if (this.f72514 != null) {
            na6.m35814().mo6669(this.f72514);
        }
        if (this.f72515 != null) {
            na6.m35814().mo6669(this.f72515);
        }
        if (this.f72516 != null) {
            na6.m35814().mo6669(this.f72516);
        }
    }

    /* JADX INFO: renamed from: ႀ */
    protected abstract boolean mo80025();

    /* JADX INFO: renamed from: ႁ */
    protected abstract void mo80089();
}
