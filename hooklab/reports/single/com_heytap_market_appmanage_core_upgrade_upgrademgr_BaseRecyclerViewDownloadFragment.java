package com.heytap.market.appmanage.core.upgrade.upgrademgr;

import a.a.a.b98;
import a.a.a.dd8;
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
import a.a.a.r46;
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
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.card.api.fragment.BaseLoadingFragment;
import com.heytap.cdo.card.domain.dto.CardDto;
import com.heytap.cdo.card.domain.dto.ViewLayerWrapDto;
import com.heytap.cdo.card.domain.dto.entity.ViewFoot;
import com.heytap.cdo.client.download.api.data.LocalDownloadInfo;
import com.heytap.cdo.client.module.statis.exposure.ExposurePage;
import com.heytap.market.appmanage.core.R;
import com.heytap.market.appmanage.core.download.downloadmgr.DownloadManageFragment;
import com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.AppUpdateFragment;
import com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.adapter.AbstractRecyclerViewBaseAdapter;
import com.nearme.common.util.AppUtil;
import com.nearme.common.util.ListUtils;
import com.nearme.module.ui.presentation.Presenter;
import com.nearme.network.internal.NetWorkError;
import com.nearme.uikit.widget.base.ILoadView;
import com.nearme.uikit.widget.recycler.CdoRecyclerView;
import com.timeTracker.KeyApiTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseRecyclerViewDownloadFragment<T> extends BaseLoadingFragment<T> implements zb8 {

    /* JADX INFO: renamed from: ࢬ, reason: contains not printable characters */
    protected View f72533;

    /* JADX INFO: renamed from: ࢭ, reason: contains not printable characters */
    protected CdoRecyclerView f72534;

    /* JADX INFO: renamed from: ࢮ, reason: contains not printable characters */
    protected AbstractRecyclerViewBaseAdapter f72535;

    /* JADX INFO: renamed from: ࢯ, reason: contains not printable characters */
    protected Context f72536;

    /* JADX INFO: renamed from: ࢰ, reason: contains not printable characters */
    protected final Map<String, String> f72537 = new HashMap();

    /* JADX INFO: renamed from: ࢱ, reason: contains not printable characters */
    private ExposurePage f72538;

    /* JADX INFO: renamed from: ࢲ, reason: contains not printable characters */
    protected ExposurePage f72539;

    /* JADX INFO: renamed from: ࢳ, reason: contains not printable characters */
    private ExposurePage f72540;

    /* JADX INFO: renamed from: ࢴ, reason: contains not printable characters */
    private qa6 f72541;

    /* JADX INFO: renamed from: ࢶ, reason: contains not printable characters */
    private qa6 f72542;

    /* JADX INFO: renamed from: ࢷ, reason: contains not printable characters */
    private qa6 f72543;

    /* JADX INFO: renamed from: ࢸ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> f72544;

    /* JADX INFO: renamed from: ࢹ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> f72545;

    /* JADX INFO: renamed from: ࢺ, reason: contains not printable characters */
    protected LinearLayout.LayoutParams f72546;

    /* JADX INFO: renamed from: ࢻ, reason: contains not printable characters */
    protected b98 f72547;

    /* JADX INFO: renamed from: ࢼ, reason: contains not printable characters */
    protected View f72548;

    /* JADX INFO: renamed from: ࢽ, reason: contains not printable characters */
    protected Fragment f72549;

    /* JADX INFO: renamed from: ࢾ, reason: contains not printable characters */
    protected Map<String, String> f72550;

    /* JADX INFO: renamed from: ࢿ, reason: contains not printable characters */
    protected BottomPaddingItemDecoration f72551;

    class a extends RecyclerView.OnScrollListener {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                BaseRecyclerViewDownloadFragment.this.m81365();
            } else if (newState == 1 || newState == 2) {
                BaseRecyclerViewDownloadFragment.this.m81353();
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
            List<ma6> listMo79840 = BaseRecyclerViewDownloadFragment.this.mo79840();
            if (listMo79840 != null && listMo79840.size() > 0) {
                arrayList.addAll(listMo79840);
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
            List<ma6> listMo79835 = BaseRecyclerViewDownloadFragment.this.mo79835();
            if (listMo79835 != null && listMo79835.size() > 0) {
                arrayList.addAll(listMo79835);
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
            List<ma6> listMo79838 = BaseRecyclerViewDownloadFragment.this.mo79838();
            if (listMo79838 != null && listMo79838.size() > 0) {
                arrayList.addAll(listMo79838);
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
        private int f72556 = 0;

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
                    BaseRecyclerViewDownloadFragment.this.m81354(this, viewLayerWrapDtoM26823, n0g.m35061(response));
                    HashMap map = new HashMap();
                    StringBuilder sb = new StringBuilder();
                    int i = this.f72556 + 1;
                    this.f72556 = i;
                    sb.append(i);
                    sb.append("");
                    map.put("downloadRecommendRequestTimes", sb.toString());
                    BaseRecyclerViewDownloadFragment.this.m81352(map);
                    l0g.m30143().m30156(this, map);
                    BaseRecyclerViewDownloadFragment.this.mo79848(viewLayerWrapDtoM26823.getCards());
                    BaseRecyclerViewDownloadFragment.this.mo80344(ebh.m11644(AppUtil.getAppContext(), 114.0f));
                    ViewFoot viewFoot = viewLayerWrapDtoM26823.getViewFoot();
                    if (viewFoot != null && (cards = viewFoot.getCards()) != null && cards.size() > 0) {
                        ((mv8) fy2.m16208(mv8.class)).initStatPageInfo(l0g.m30143().m30167(BaseRecyclerViewDownloadFragment.this), BaseRecyclerViewDownloadFragment.this.f72537);
                        ((mv8) fy2.m16208(mv8.class)).initDataAndShow(cards.get(0));
                    }
                }
                BaseRecyclerViewDownloadFragment.this.m81350();
                na6.m35814().mo6669(BaseRecyclerViewDownloadFragment.this.mo81358());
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
                KeyApiTracker.m102458(BaseRecyclerViewDownloadFragment.this.f72549, response);
                ViewLayerWrapDto viewLayerWrapDtoM26823 = response.m26823();
                if (viewLayerWrapDtoM26823 != null) {
                    BaseRecyclerViewDownloadFragment.this.m81354(this, viewLayerWrapDtoM26823, n0g.m35061(response));
                    List<CardDto> cards2 = viewLayerWrapDtoM26823.getCards();
                    if (!ListUtils.isNullOrEmpty(cards2)) {
                        BaseRecyclerViewDownloadFragment.this.mo79847(cards2);
                        BaseRecyclerViewDownloadFragment.this.m81350();
                        na6.m35814().mo6669(BaseRecyclerViewDownloadFragment.this.m81361());
                    }
                    BaseRecyclerViewDownloadFragment.this.mo80344(ebh.m11644(AppUtil.getAppContext(), 52.0f));
                    ViewFoot viewFoot = viewLayerWrapDtoM26823.getViewFoot();
                    if (viewFoot == null || (cards = viewFoot.getCards()) == null || cards.size() <= 0) {
                        return;
                    }
                    ((mv8) fy2.m16208(mv8.class)).initStatPageInfo(l0g.m30143().m30167(BaseRecyclerViewDownloadFragment.this), BaseRecyclerViewDownloadFragment.this.f72537);
                    ((mv8) fy2.m16208(mv8.class)).initDataAndShow(cards.get(0));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ၡ, reason: contains not printable characters */
    private Map<String, String> m81349(int pageId) {
        HashMap map = new HashMap();
        map.put("page_id", String.valueOf(pageId));
        map.put("module_id", "");
        map.put(ezf.f12764, pageId + "_" + tz7.f48034.m53604().getNewAppManagerPageTag());
        map.putAll(mo79841());
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ⴧ, reason: contains not printable characters */
    public void m81350() {
        final ExposurePage exposurePage = this instanceof DownloadManageFragment ? this.f72540 : null;
        if (this instanceof AppUpdateFragment) {
            exposurePage = this.f72539;
        }
        if (exposurePage == null || this.f72534 == null) {
            return;
        }
        r46.m46402(new dd8() { // from class: a.a.a.la1
            @Override // a.a.a.dd8
            /* JADX INFO: renamed from: Ϳ */
            public final void mo9010() {
                na6.m35814().mo6669(exposurePage);
            }
        }, exposurePage, this.f72534);
    }

    /* JADX INFO: renamed from: ჿ, reason: contains not printable characters */
    private void m81351() {
        if (this.f72538 != null) {
            na6.m35814().mo6666(this.f72538.mStatPageKey);
        }
        if (this.f72539 != null) {
            na6.m35814().mo6666(this.f72539.mStatPageKey);
        }
        if (this.f72540 != null) {
            na6.m35814().mo6666(this.f72540.mStatPageKey);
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
        this.f72536 = getContext();
        this.f72549 = this;
        this.f72537.put("stat_page_key", l0g.m30143().m30167(this));
        l0g.m30143().m30173(this, m81349(mo79839()));
        this.f72546 = new LinearLayout.LayoutParams(-1, -2);
        if (mo79845()) {
            ((xb8) fy2.m16208(xb8.class)).registerStateObserver(this, s16.f43815);
            ((xb8) fy2.m16208(xb8.class)).registerStateObserver(this, s16.f43814);
            qz4.m45830().mo14300(mo79836());
        }
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f72545 != null) {
            l0g.m30143().m30168(this.f72545);
        }
        if (this.f72544 != null) {
            l0g.m30143().m30168(this.f72544);
        }
        if (mo79845()) {
            ((xb8) fy2.m16208(xb8.class)).unregisterStateObserver(this, s16.f43815);
            ((xb8) fy2.m16208(xb8.class)).unregisterStateObserver(this, s16.f43814);
            qz4.m45830().mo14312(mo79836());
        }
        ((mv8) fy2.m16208(mv8.class)).onDestroy();
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, a.a.a.mh8
    public void onFragmentGone() {
        super.onFragmentGone();
        m81353();
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m81351();
        ((mv8) fy2.m16208(mv8.class)).onViewPause();
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m81365();
        ((mv8) fy2.m16208(mv8.class)).initStatPageInfo(l0g.m30143().m30167(this), this.f72537);
        ((mv8) fy2.m16208(mv8.class)).onViewResume(getActivity());
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        KeyApiTracker.m102461(this.f72549, null);
        mo79843();
        mo79850();
    }

    @Override // com.heytap.card.api.fragment.BaseLoadingFragment
    /* JADX INFO: renamed from: ຓ */
    public View mo72453(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.f72533 = inflater.inflate(mo80342(), container, false);
        mo79844();
        mo79842();
        mo80343(this.f72533);
        return this.f72533;
    }

    /* JADX INFO: renamed from: ຩ */
    protected abstract void mo79833(int height);

    /* JADX INFO: renamed from: ຬ, reason: contains not printable characters */
    protected void m81352(Map<String, String> statPageMap) {
        Map<String, String> map = this.f72550;
        if (map == null || statPageMap == null) {
            return;
        }
        statPageMap.putAll(map);
    }

    @CallSuper
    /* JADX INFO: renamed from: ໞ, reason: contains not printable characters */
    protected void m81353() {
        if (this.f72538 != null) {
            na6.m35814().mo6667(this.f72538);
        }
        if (this.f72539 != null) {
            na6.m35814().mo6667(this.f72539);
        }
        if (this.f72540 != null) {
            na6.m35814().mo6667(this.f72540);
        }
    }

    /* JADX INFO: renamed from: ໟ */
    protected abstract AbstractRecyclerViewBaseAdapter mo79834();

    /* JADX INFO: renamed from: ྈ, reason: contains not printable characters */
    protected void m81354(Object host, ViewLayerWrapDto result, String reqId) {
        HashMap map = new HashMap();
        map.put("page_id", String.valueOf(mo79839()));
        map.put("req_id", reqId);
        if (result.getStat() != null) {
            map.putAll(result.getStat());
        }
        Bundle arguments = this.f64954;
        if (arguments == null) {
            arguments = getArguments();
        }
        map.put("module_id", arguments != null ? new q41(arguments).m43504("") : "");
        map.put(ezf.f12764, mo79839() + "_" + tz7.f48034.m53604().getNewAppManagerPageTag());
        m81352(map);
        l0g.m30143().m30156(host, map);
    }

    /* JADX INFO: renamed from: ྉ */
    protected List<ma6> mo79835() {
        return null;
    }

    /* JADX INFO: renamed from: ྌ */
    protected abstract o19<String, LocalDownloadInfo> mo79836();

    /* JADX INFO: renamed from: ဢ */
    protected abstract String mo79837();

    /* JADX INFO: renamed from: ဨ */
    protected List<ma6> mo79838() {
        return null;
    }

    /* JADX INFO: renamed from: ၚ */
    protected int mo80342() {
        return R.layout.fragment_update_manager_recyclerview;
    }

    /* JADX INFO: renamed from: ၛ */
    protected abstract int mo79839();

    /* JADX INFO: renamed from: ၜ */
    protected List<ma6> mo79840() {
        return null;
    }

    /* JADX INFO: renamed from: ၝ */
    protected Map<String, String> mo79841() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: ၥ */
    protected void mo80343(View mContentView) {
    }

    /* JADX INFO: renamed from: ၦ, reason: contains not printable characters */
    protected b98 m81355() {
        if (this.f72547 == null) {
            this.f72547 = qz4.m45830().mo14324(this.f72536);
        }
        return this.f72547;
    }

    /* JADX INFO: renamed from: ၮ */
    protected void mo79842() {
    }

    /* JADX INFO: renamed from: ၯ */
    protected abstract Presenter mo79843();

    /* JADX INFO: renamed from: ၰ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> m81356() {
        if (this.f72545 == null) {
            this.f72545 = new e();
            Intent intent = getActivity().getIntent();
            l0g.m30143().m30154(this.f72545, uph.m55382(intent), uph.m55383(intent), null);
        }
        return this.f72545;
    }

    /* JADX INFO: renamed from: ၵ, reason: contains not printable characters */
    protected qa6 m81357() {
        if (this.f72542 == null) {
            this.f72542 = new qa6(this.f72536, l0g.m30143().m30167(m81356()), mo81358());
        }
        return this.f72542;
    }

    /* JADX INFO: renamed from: ၶ, reason: contains not printable characters */
    protected ExposurePage mo81358() {
        if (this.f72539 == null) {
            this.f72539 = new c(l0g.m30143().m30167(m81356()));
        }
        return this.f72539;
    }

    /* JADX INFO: renamed from: ၷ, reason: contains not printable characters */
    protected jrb<jq3<ViewLayerWrapDto>> m81359() {
        if (this.f72544 == null) {
            this.f72544 = new f();
            Intent intent = getActivity().getIntent();
            l0g.m30143().m30154(this.f72544, uph.m55382(intent), uph.m55383(intent), null);
        }
        return this.f72544;
    }

    /* JADX INFO: renamed from: ၸ, reason: contains not printable characters */
    protected qa6 m81360() {
        if (this.f72543 == null) {
            this.f72543 = new qa6(this.f72536, l0g.m30143().m30167(m81359()), m81361());
        }
        return this.f72543;
    }

    /* JADX INFO: renamed from: ၹ, reason: contains not printable characters */
    protected ExposurePage m81361() {
        if (this.f72540 == null) {
            this.f72540 = new d(l0g.m30143().m30167(m81359()));
        }
        return this.f72540;
    }

    /* JADX INFO: renamed from: ၺ */
    protected void mo79844() {
        this.f72534 = (CdoRecyclerView) this.f72533.findViewById(R.id.update_list);
        this.f72535 = mo79834();
        mo81364();
        this.f72534.setClipToPadding(false);
        mo79833(this.f64954.getInt("key_empty_header_view_height"));
        this.f72534.addOnScrollListener(new a());
    }

    /* JADX INFO: renamed from: ၻ, reason: contains not printable characters */
    protected ExposurePage m81362() {
        if (this.f72538 == null) {
            this.f72538 = new b(l0g.m30143().m30167(this));
        }
        return this.f72538;
    }

    /* JADX INFO: renamed from: ၼ, reason: contains not printable characters */
    protected qa6 m81363() {
        if (this.f72541 == null) {
            this.f72541 = new qa6(this.f72536, l0g.m30143().m30167(this), m81362());
        }
        return this.f72541;
    }

    /* JADX INFO: renamed from: ၽ */
    protected abstract boolean mo79845();

    /* JADX INFO: renamed from: ၾ */
    protected abstract boolean mo79846();

    /* JADX INFO: renamed from: ၿ, reason: contains not printable characters */
    protected void mo81364() {
        this.f72534.setAdapter(this.f72535);
    }

    /* JADX INFO: renamed from: ႀ */
    protected void mo79847(List<CardDto> list) {
    }

    /* JADX INFO: renamed from: ႁ */
    protected abstract void mo79848(List<CardDto> responseList);

    /* JADX INFO: renamed from: ႎ */
    protected void mo80344(int paddingBottom) {
        if (this.f72534 == null || this.f72551 != null) {
            return;
        }
        BottomPaddingItemDecoration bottomPaddingItemDecoration = new BottomPaddingItemDecoration(paddingBottom);
        this.f72551 = bottomPaddingItemDecoration;
        this.f72534.addItemDecoration(bottomPaddingItemDecoration);
    }

    @CallSuper
    /* JADX INFO: renamed from: Ⴭ, reason: contains not printable characters */
    protected void m81365() {
        if (this.f72538 != null) {
            na6.m35814().mo6669(this.f72538);
        }
        if (this.f72539 != null) {
            na6.m35814().mo6669(this.f72539);
        }
        if (this.f72540 != null) {
            na6.m35814().mo6669(this.f72540);
        }
    }

    /* JADX INFO: renamed from: ჽ */
    protected abstract boolean mo79849();

    /* JADX INFO: renamed from: ჾ */
    protected abstract void mo79850();
}
