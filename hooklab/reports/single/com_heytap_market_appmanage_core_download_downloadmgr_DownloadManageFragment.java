package com.heytap.market.appmanage.core.download.downloadmgr;

import a.a.a.aid;
import a.a.a.b09;
import a.a.a.c1h;
import a.a.a.c2g;
import a.a.a.c49;
import a.a.a.cqh;
import a.a.a.d75;
import a.a.a.dy7;
import a.a.a.e0g;
import a.a.a.ebh;
import a.a.a.eh5;
import a.a.a.eja;
import a.a.a.ezf;
import a.a.a.fsb;
import a.a.a.fy2;
import a.a.a.gge;
import a.a.a.gh7;
import a.a.a.h56;
import a.a.a.hcd;
import a.a.a.he;
import a.a.a.i49;
import a.a.a.i5d;
import a.a.a.i73;
import a.a.a.i75;
import a.a.a.jh;
import a.a.a.l0g;
import a.a.a.lf0;
import a.a.a.m5h;
import a.a.a.m99;
import a.a.a.ma6;
import a.a.a.n0g;
import a.a.a.na6;
import a.a.a.o19;
import a.a.a.pzf;
import a.a.a.qr2;
import a.a.a.qsb;
import a.a.a.qtg;
import a.a.a.qz4;
import a.a.a.r0a;
import a.a.a.ru3;
import a.a.a.s16;
import a.a.a.st4;
import a.a.a.t0h;
import a.a.a.tg1;
import a.a.a.uph;
import a.a.a.uqg;
import a.a.a.v48;
import a.a.a.vmc;
import a.a.a.vq8;
import a.a.a.vs2;
import a.a.a.w43;
import a.a.a.w5h;
import a.a.a.w65;
import a.a.a.wt8;
import a.a.a.xa1;
import a.a.a.xb8;
import a.a.a.y15;
import a.a.a.ymd;
import a.a.a.yw8;
import a.a.a.zca;
import a.a.a.zhd;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.card.api.constants.CardApiConstants;
import com.heytap.card.api.view.widget.CardDownloadStatus;
import com.heytap.cdo.card.domain.dto.CardDto;
import com.heytap.cdo.client.download.api.data.LocalDownloadInfo;
import com.heytap.cdo.detail.domain.dto.AppListDetailDto;
import com.heytap.market.appmanage.core.R;
import com.heytap.market.appmanage.core.download.downloadmgr.DownloadManageFragment;
import com.heytap.market.appmanage.core.download.installed.InstalledAppDataUtil;
import com.heytap.market.appmanage.core.download.installed.InstalledAppRepository;
import com.heytap.market.appmanage.core.download.widget.DownloadLoginTipView;
import com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment;
import com.heytap.market.download.api.type.DownloadStatus;
import com.heytap.market.download.api.type.IncrementalStatus;
import com.nearme.common.util.AppUtil;
import com.nearme.common.util.DeviceUtil;
import com.nearme.common.util.ListUtils;
import com.nearme.common.util.ToastUtil;
import com.nearme.platform.util.LogUtility;
import com.nearme.uikit.widget.ColorEmptyPage;
import com.nearme.uikit.widget.FontAdapterTextView;
import com.nearme.uikit.widget.appbar.MarketAppbarPageUtil;
import com.oplus.gm.platform.exp.desktopcard.DesktopGuideExitScene;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadManageFragment extends BaseRecyclerViewDownloadFragment<Object[]> {

    /* JADX INFO: renamed from: ຐ, reason: contains not printable characters */
    private static final String f71561 = "DownloadManageFragment";

    /* JADX INFO: renamed from: ຑ, reason: contains not printable characters */
    private static final int f71562 = 10000;

    /* JADX INFO: renamed from: ຒ, reason: contains not printable characters */
    private static final int f71563 = 10001;

    /* JADX INFO: renamed from: ຓ, reason: contains not printable characters */
    private static final int f71564 = 10002;

    /* JADX INFO: renamed from: ຘ, reason: contains not printable characters */
    private static final int f71565 = 10003;

    /* JADX INFO: renamed from: ຠ, reason: contains not printable characters */
    private static final long f71566 = 300;

    /* JADX INFO: renamed from: ࣃ, reason: contains not printable characters */
    private View f71570;

    /* JADX INFO: renamed from: ࣆ, reason: contains not printable characters */
    private View f71573;

    /* JADX INFO: renamed from: ৼ, reason: contains not printable characters */
    private View f71575;

    /* JADX INFO: renamed from: ૹ, reason: contains not printable characters */
    private i75 f71576;

    /* JADX INFO: renamed from: ೱ, reason: contains not printable characters */
    private DownloadManagerAdapter f71578;

    /* JADX INFO: renamed from: ೲ, reason: contains not printable characters */
    private m f71579;

    /* JADX INFO: renamed from: ഩ, reason: contains not printable characters */
    private ColorEmptyPage f71581;

    /* JADX INFO: renamed from: ഺ, reason: contains not printable characters */
    private xa1 f71582;

    /* JADX INFO: renamed from: ൔ, reason: contains not printable characters */
    private gge f71584;

    /* JADX INFO: renamed from: ൟ, reason: contains not printable characters */
    private j f71587;

    /* JADX INFO: renamed from: ຆ, reason: contains not printable characters */
    private boolean f71588;

    /* JADX INFO: renamed from: ຉ, reason: contains not printable characters */
    private long f71589;

    /* JADX INFO: renamed from: ຌ, reason: contains not printable characters */
    private o19<String, LocalDownloadInfo> f71590;

    /* JADX INFO: renamed from: ຎ, reason: contains not printable characters */
    private i f71591;

    /* JADX INFO: renamed from: ࣀ, reason: contains not printable characters */
    private final int f71567 = 1003;

    /* JADX INFO: renamed from: ࣁ, reason: contains not printable characters */
    private final int f71568 = 1004;

    /* JADX INFO: renamed from: ࣂ, reason: contains not printable characters */
    private boolean f71569 = false;

    /* JADX INFO: renamed from: ࣄ, reason: contains not printable characters */
    private boolean f71571 = false;

    /* JADX INFO: renamed from: ࣅ, reason: contains not printable characters */
    private volatile boolean f71572 = false;

    /* JADX INFO: renamed from: ࣇ, reason: contains not printable characters */
    private dy7 f71574 = (dy7) fy2.m16208(dy7.class);

    /* JADX INFO: renamed from: ಀ, reason: contains not printable characters */
    private boolean f71577 = true;

    /* JADX INFO: renamed from: ഄ, reason: contains not printable characters */
    private final eja f71580 = new h(this, l0g.m30143().m30167(this));

    /* JADX INFO: renamed from: ൎ, reason: contains not printable characters */
    private String f71583 = null;

    /* JADX INFO: renamed from: ൕ, reason: contains not printable characters */
    private boolean f71585 = false;

    /* JADX INFO: renamed from: ൖ, reason: contains not printable characters */
    private c1h<AppListDetailDto> f71586 = new a();

    /* JADX INFO: renamed from: ຏ, reason: contains not printable characters */
    private v48 f71592 = new f();

    class a extends c1h<AppListDetailDto> {
        a() {
        }

        @Override // a.a.a.c1h
        public void onTransactionFailedUI(int i, int i1, int i2, Object o) {
            DownloadManageFragment.this.f71572 = false;
        }

        @Override // a.a.a.c1h
        /* JADX INFO: renamed from: Ԩ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onTransactionSuccessUI(int i, int i1, int i2, AppListDetailDto appDetailDtoList) {
            if (DownloadManageFragment.this.getView() == null || !DownloadManageFragment.this.isAdded()) {
                return;
            }
            DownloadManageFragment.this.f71572 = true;
            DownloadManageFragment.this.f71578.m79959(appDetailDtoList == null ? null : appDetailDtoList.getApps());
        }
    }

    class b implements o19<String, LocalDownloadInfo> {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        private Map<String, Integer> f71594 = new HashMap();

        b() {
        }

        @Override // a.a.a.o19
        /* JADX INFO: renamed from: Ԩ */
        public void mo7149(Map<String, LocalDownloadInfo> map) {
            DownloadManageFragment.this.m79793(map);
            DownloadManageFragment.this.m79805(10002, null);
        }

        @Override // a.a.a.o19
        /* JADX INFO: renamed from: ԩ */
        public void mo7150(Map<String, LocalDownloadInfo> map) {
            DownloadManageFragment.this.m79793(map);
            DownloadManageFragment.this.m79805(10002, null);
        }

        @Override // a.a.a.o19
        /* JADX INFO: renamed from: Ԫ */
        public void mo7151(Map<String, LocalDownloadInfo> map) {
            if (y15.isNewSortEnabled()) {
                if (map == null || map.isEmpty() || map.values().contains(null)) {
                    InstalledAppRepository.f71927.m80442();
                } else {
                    InstalledAppRepository.f71927.m80446(map.values());
                }
            }
            DownloadManageFragment.this.m79805(10002, null);
        }

        @Override // a.a.a.o19
        /* JADX INFO: renamed from: ԭ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7148(String s, LocalDownloadInfo localDownloadInfo) {
            Integer num;
            if (localDownloadInfo == null || TextUtils.isEmpty(localDownloadInfo.m77554())) {
                return;
            }
            DownloadManageFragment.this.m79796(localDownloadInfo);
            int iIndex = localDownloadInfo.m77493().index();
            if (localDownloadInfo.m77616() && localDownloadInfo.m77493() == DownloadStatus.INSTALLED && localDownloadInfo.m77488() != null && localDownloadInfo.m77488().m46468() != null) {
                iIndex = localDownloadInfo.m77488().m46468().m28522().index();
            }
            Integer num2 = this.f71594.get(localDownloadInfo.m77554());
            if (num2 == null || num2.intValue() != iIndex) {
                if (iIndex == DownloadStatus.INSTALLED.index() || iIndex == IncrementalStatus.INC_FULLY_LOADED.index()) {
                    this.f71594.remove(localDownloadInfo.m77554());
                } else {
                    this.f71594.put(localDownloadInfo.m77554(), Integer.valueOf(iIndex));
                }
                switch (g.f71601[CardDownloadStatus.valueOf(iIndex).ordinal()]) {
                    case 1:
                    case 2:
                        DownloadManageFragment.this.m79805(10000, localDownloadInfo);
                        break;
                    case 3:
                        DownloadManageFragment.this.m79805(10001, localDownloadInfo);
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        DownloadManageFragment.this.m79805(10002, localDownloadInfo);
                        if (CardDownloadStatus.valueOf(iIndex) == CardDownloadStatus.INSTALLING && !TextUtils.isEmpty(s) && (num = DownloadManageFragment.this.f71578.f71653.get(s)) != null) {
                            DownloadManageFragment.this.f71578.m81766(s, num);
                            break;
                        }
                        break;
                }
            }
        }

        @Override // a.a.a.o19
        /* JADX INFO: renamed from: Ԯ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7153(String s, LocalDownloadInfo localDownloadInfo) {
            DownloadManageFragment.this.m79757(localDownloadInfo);
            DownloadManageFragment.this.m79805(10003, null);
        }

        @Override // a.a.a.o19
        /* JADX INFO: renamed from: ԯ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7152(String s, LocalDownloadInfo localDownloadInfo) {
            DownloadManageFragment.this.m79796(localDownloadInfo);
            DownloadManageFragment.this.m79805(10000, localDownloadInfo);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (v.getTag() instanceof Integer) {
                int iIntValue = ((Integer) v.getTag()).intValue();
                if (iIntValue == 1003) {
                    r0a.m45901(v.getContext(), new Intent("android.settings.WIRELESS_SETTINGS"));
                } else {
                    if (iIntValue != 1004) {
                        return;
                    }
                    cqh.m7379(((BaseRecyclerViewDownloadFragment) DownloadManageFragment.this).f72536, lf0.f28281).m7383(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL).m7418(l0g.m30143().m30167(DownloadManageFragment.this)).m7422();
                }
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            DownloadManageFragment.this.m79815();
            DownloadManageFragment.this.m79824();
            DownloadManageFragment.this.mo79842();
            if (DownloadManageFragment.this.f71578 == null || DownloadManageFragment.this.f71578.getItemCount() <= 0) {
                return;
            }
            DownloadManageFragment.this.f71578.notifyDataSetChanged();
        }
    }

    class e implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        final /* synthetic */ View f71598;

        e(final View val$guideView) {
            this.f71598 = val$guideView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            this.f71598.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }
    }

    class f implements v48 {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Ԩ, reason: contains not printable characters */
        public /* synthetic */ void m79856() {
            if (jh.m26104(DownloadManageFragment.this.getActivity()) || DownloadManageFragment.this.getView() == null) {
                return;
            }
            LogUtility.w(DownloadManageFragment.f71561, "init space clean recommend view in listener");
            DownloadManageFragment.this.mo79842();
        }

        @Override // a.a.a.v48
        public void onChange() {
            t0h.m51437(new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71680.m79856();
                }
            });
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
        static final /* synthetic */ int[] f71601;

        static {
            int[] iArr = new int[CardDownloadStatus.values().length];
            f71601 = iArr;
            try {
                iArr[CardDownloadStatus.PREPARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71601[CardDownloadStatus.RESERVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71601[CardDownloadStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71601[CardDownloadStatus.INC_FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71601[CardDownloadStatus.INC_PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71601[CardDownloadStatus.INC_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f71601[CardDownloadStatus.INSTALLING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f71601[CardDownloadStatus.FINISHED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f71601[CardDownloadStatus.INSTALLED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f71601[CardDownloadStatus.INC_STARTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f71601[CardDownloadStatus.INC_FULLY_LOADED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private static class h implements eja {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        private final WeakReference<DownloadManageFragment> f71602;

        /* JADX INFO: renamed from: ࢧ, reason: contains not printable characters */
        private final String f71603;

        public h(DownloadManageFragment fragment, String statPageKey) {
            this.f71602 = new WeakReference<>(fragment);
            this.f71603 = statPageKey;
        }

        @Override // a.a.a.eja
        /* JADX INFO: renamed from: ޜ */
        public LifecycleOwner mo12() {
            return null;
        }

        @Override // a.a.a.eja
        /* JADX INFO: renamed from: ޞ */
        public void mo13(boolean result, @NonNull he accountInfo) {
            if (this.f71602.get() != null) {
                this.f71602.get().m79824();
            }
            if (result) {
                pzf.m43065().m43076("10005", e0g.f.f9349, n0g.m35056(this.f71603));
            } else {
                pzf.m43065().m43076("10005", e0g.f.f9350, n0g.m35056(this.f71603));
            }
        }
    }

    private static class i implements fsb {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        private WeakReference<DownloadManageFragment> f71604;

        public i(DownloadManageFragment context) {
            this.f71604 = new WeakReference<>(context);
        }

        @Override // a.a.a.fsb
        /* JADX INFO: renamed from: ތ */
        public void mo6391(ru3 connectivityManager, @NonNull qsb networkInfo) {
            try {
                DownloadManageFragment downloadManageFragment = this.f71604.get();
                if (downloadManageFragment != null && downloadManageFragment.getActivity() != null && downloadManageFragment.getView() != null) {
                    if (connectivityManager.isAvailableNetwork(networkInfo) && downloadManageFragment.mo79849()) {
                        downloadManageFragment.f71576.m22689(((BaseRecyclerViewDownloadFragment) downloadManageFragment).f72545);
                        return;
                    }
                    return;
                }
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManageFragment.f71561, "fragment is invalid");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private class j extends Handler {

        /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
        private WeakReference<DownloadManageFragment> f71605;

        public j(DownloadManageFragment managerDownloadFragment) {
            this.f71605 = new WeakReference<>(managerDownloadFragment);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            DownloadManageFragment downloadManageFragment = this.f71605.get();
            if (downloadManageFragment == null || downloadManageFragment.getView() == null || DownloadManageFragment.this.f71576 == null) {
                return;
            }
            Object obj = msg.obj;
            switch (msg.what) {
                case 10000:
                    if (obj instanceof LocalDownloadInfo) {
                        LocalDownloadInfo localDownloadInfo = (LocalDownloadInfo) obj;
                        if (DownloadManageFragment.this.f71578 != null) {
                            if (!DownloadManageFragment.this.m79788(new ArrayList(DownloadManageFragment.this.f71578.m79948()), localDownloadInfo.m77554())) {
                                DownloadManageFragment.this.m79815();
                            } else {
                                DownloadManageFragment.this.m79760();
                                if (DownloadManageFragment.this.mo79849()) {
                                    DownloadManageFragment.this.f71576.m22689(((BaseRecyclerViewDownloadFragment) DownloadManageFragment.this).f72545);
                                }
                            }
                        }
                    }
                    break;
                case 10001:
                    DownloadManageFragment.this.m79815();
                    break;
                case 10002:
                    DownloadManageFragment.this.f71589 = SystemClock.uptimeMillis();
                    DownloadManageFragment.this.f71576.m22688();
                    break;
                case 10003:
                    DownloadManageFragment.this.f71576.m22688();
                    if (obj != null && (obj instanceof LocalDownloadInfo) && ((LocalDownloadInfo) obj).m77551() < 100.0f && DownloadManageFragment.this.mo79849() && !DownloadManageFragment.this.f71576.m22689(((BaseRecyclerViewDownloadFragment) DownloadManageFragment.this).f72545) && DownloadManageFragment.this.f71578 != null) {
                        DownloadManageFragment.this.f71578.m79965(null);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: Ĩ, reason: contains not printable characters */
    private void m79756(boolean isLogin) {
        if (zhd.f60245.mo1232() && this.f72534 != null) {
            if (isLogin) {
                View view = this.f71575;
                if (view != null) {
                    view.setVisibility(8);
                    this.f72534.m96934(this.f71575);
                    return;
                }
                return;
            }
            if (this.f71575 == null) {
                View viewInflate = View.inflate(getActivity(), R.layout.layout_download_login_tip, null);
                this.f71575 = viewInflate;
                this.f72534.m96932(viewInflate);
                pzf.m43065().m43076("10005", e0g.f.f9351, c2g.m5763(this));
                ((DownloadLoginTipView) this.f71575.findViewById(R.id.login_tip)).setLoginClickListener(new View.OnClickListener() { // from class: a.a.a.l65
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f27813.m79812(view2);
                    }
                });
            }
            this.f71575.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ĩ, reason: contains not printable characters */
    public void m79757(LocalDownloadInfo info) {
        if (y15.isNewSortEnabled()) {
            if (info != null) {
                InstalledAppRepository.f71927.m80444(info);
            } else {
                InstalledAppRepository.f71927.m80442();
            }
        }
    }

    /* JADX INFO: renamed from: ī, reason: contains not printable characters */
    private void m79758() {
        View view;
        if (!this.f71571 || (view = this.f71570) == null) {
            return;
        }
        this.f72534.m96934(view);
        this.f71571 = false;
    }

    /* JADX INFO: renamed from: ı, reason: contains not printable characters */
    private void m79759(boolean downloadListEmpty, boolean installedEmpty) {
        xa1 xa1Var;
        View view;
        if (this.f71581 == null || this.f72534 == null || this.f72548 == null) {
            return;
        }
        if (!downloadListEmpty || !installedEmpty) {
            m79758();
        }
        if (!(downloadListEmpty && installedEmpty) && ((xa1Var = this.f71582) == null || xa1Var.getVisibility() != 0)) {
            if (this.f71569) {
                this.f72534.m96934(this.f72548);
                this.f71569 = false;
                this.f71578.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (!this.f71569 && this.f72548 != null) {
            if (aid.m1231().mo1233() && downloadListEmpty && installedEmpty && hcd.m20311()) {
                m79763();
                if (!this.f71571 && (view = this.f71570) != null) {
                    this.f72534.m96932(view);
                    this.f71571 = true;
                }
            }
            this.f72534.m96932(this.f72548);
            this.f71569 = true;
        }
        if (downloadListEmpty && installedEmpty) {
            this.f71581.setVisibility(0);
        } else {
            this.f71581.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ĺ, reason: contains not printable characters */
    public void m79760() {
        j jVar = this.f71587;
        if (jVar == null || jVar.hasMessages(10002)) {
            return;
        }
        this.f71587.sendEmptyMessageDelayed(10002, Math.max(0L, (this.f71589 + 300) - SystemClock.uptimeMillis()));
    }

    /* JADX INFO: renamed from: ľ, reason: contains not printable characters */
    private void m79761(List<LocalDownloadInfo> downloadList, List<w65> installedCacheList) {
        m79759(downloadList.isEmpty(), installedCacheList == null || installedCacheList.isEmpty());
        this.f71578.m79964(downloadList, installedCacheList);
        m79799(downloadList, null, true);
    }

    /* JADX INFO: renamed from: ʰ, reason: contains not printable characters */
    private int m79762(List<LocalDownloadInfo> localDownloadInfoList) {
        if (ListUtils.isNullOrEmpty(localDownloadInfoList)) {
            return -1;
        }
        int size = localDownloadInfoList.size();
        for (int i2 = 0; i2 < size; i2++) {
            LocalDownloadInfo localDownloadInfo = localDownloadInfoList.get(i2);
            if (localDownloadInfo != null) {
                String strM77579 = localDownloadInfo.m77579();
                if (localDownloadInfo.m77493() == DownloadStatus.FAILED && !TextUtils.isEmpty(strM77579)) {
                    if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                        LogUtility.d("cdo_feedback_tag", getClass().getName() + "---strFailCode = " + strM77579 + "---checkDownloadFailDialogCondition is allow , show dialog!");
                    }
                    return i2;
                }
            }
        }
        if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
            LogUtility.d("cdo_feedback_tag", getClass().getName() + "---checkDownloadFailDialogCondition not allow , not show dialog!");
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʱ, reason: contains not printable characters */
    private void m79763() {
        if (this.f71570 != null) {
            return;
        }
        this.f71570 = LayoutInflater.from(this.f72536).inflate(R.layout.list_exp_download_security_banner, (ViewGroup) this.f72534, false);
        final String strM30167 = l0g.m30143().m30167(this);
        View viewFindViewById = this.f71570.findViewById(R.id.exp_download_security_banner_close);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: a.a.a.n65
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f32211.m79817(strM30167, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ʲ, reason: contains not printable characters */
    private void m79764(final View guideView) {
        final int height = guideView.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a.a.a.m65
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DownloadManageFragment.m79774(guideView, height, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new e(guideView));
        valueAnimatorOfFloat.start();
    }

    @NonNull
    /* JADX INFO: renamed from: ʵ, reason: contains not printable characters */
    private String m79767(Intent intent) {
        Object obj = uph.m55377(intent).get("enter_source");
        return obj instanceof String ? (String) obj : "";
    }

    /* JADX INFO: renamed from: ʷ, reason: contains not printable characters */
    private boolean m79768(LocalDownloadInfo info) {
        return InstalledAppDataUtil.m80397(info);
    }

    /* JADX INFO: renamed from: ʸ, reason: contains not printable characters */
    private void m79769() {
        hcd.m20293();
        m79758();
        this.f71570 = null;
        DownloadManagerAdapter downloadManagerAdapter = this.f71578;
        if (downloadManagerAdapter != null) {
            downloadManagerAdapter.m79958();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʺ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void m79808(String action, String pkg, w65 prebuiltRow) {
        if (!isAdded() || this.f71578 == null || this.f71576 == null) {
            return;
        }
        if (!d75.m8634()) {
            this.f71576.m22688();
        } else if (!this.f71578.m79944(action, pkg, prebuiltRow)) {
            this.f71576.m22688();
        } else {
            m79759(this.f71578.m79955(), this.f71578.m79954() == 0);
            m79815();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static /* synthetic */ void m79774(View view, int i2, ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (!(animatedValue instanceof Float) || view.getLayoutParams() == null) {
            return;
        }
        view.getLayoutParams().height = (int) (i2 * ((Float) animatedValue).floatValue());
        view.requestLayout();
    }

    /* JADX INFO: renamed from: ˌ, reason: contains not printable characters */
    private boolean m79785() {
        if (DeviceUtil.isBrandOsV3()) {
            long jM79827 = m79827(st4.m50986());
            if (jM79827 >= 0 && jM79827 < 314572800) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˍ, reason: contains not printable characters */
    private void m79786() {
        m79800();
        ru3 ru3Var = (ru3) fy2.m16212(ru3.class, AppUtil.getAppContext());
        i iVar = new i(this);
        this.f71591 = iVar;
        ru3Var.registerNetworkCallback(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public /* synthetic */ void m79787(String str, String str2) {
        m79808(str, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean m79788(List<LocalDownloadInfo> list, String pkgName) {
        for (LocalDownloadInfo localDownloadInfo : list) {
            if (localDownloadInfo != null && TextUtils.equals(localDownloadInfo.m77554(), pkgName)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ː, reason: contains not printable characters */
    private boolean m79789() {
        if (this.f71585 || getActivity() == null || !h56.m19780(getActivity(), new Runnable() { // from class: a.a.a.k65
            @Override // java.lang.Runnable
            public final void run() {
                this.f25925.m79798();
            }
        }, String.valueOf(mo79839()), DesktopGuideExitScene.EXIT_DOWNLOAD)) {
            return false;
        }
        this.f71585 = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˠ, reason: contains not printable characters */
    public /* synthetic */ void m79791(HashMap map) {
        m5h.m33025();
        b09.f1974.m2654().statSpaceCleanViewClose(map);
        m79764(this.f71582);
        if (this.f71578.m79955() && this.f71578.m79954() == 0) {
            return;
        }
        this.f72534.m96934(this.f72548);
        this.f71569 = false;
        this.f71578.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˢ, reason: contains not printable characters */
    public void m79793(Map<String, LocalDownloadInfo> map) {
        if (y15.isNewSortEnabled()) {
            if (map == null || map.isEmpty() || map.containsValue(null)) {
                InstalledAppRepository.f71927.m80442();
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (LocalDownloadInfo localDownloadInfo : map.values()) {
                if (m79768(localDownloadInfo)) {
                    arrayList.add(localDownloadInfo);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            InstalledAppRepository.f71927.m80432(arrayList);
        }
    }

    /* JADX INFO: renamed from: ˣ, reason: contains not printable characters */
    private static void m79794(CardDto card, String key, Object value) {
        if (card != null) {
            Map<String, Object> ext = card.getExt();
            if (ext == null) {
                ext = new HashMap<>();
                card.setExt(ext);
            }
            ext.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˮ, reason: contains not printable characters */
    public void m79796(LocalDownloadInfo info) {
        if (y15.isNewSortEnabled() && m79768(info)) {
            InstalledAppRepository.f71927.m80431(info);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    public /* synthetic */ void m79798() {
        getActivity().onBackPressed();
    }

    /* JADX INFO: renamed from: Ι, reason: contains not printable characters */
    private void m79799(List<LocalDownloadInfo> downloadList, List<LocalDownloadInfo> installList, boolean installedFromCache) {
        if (this.f71572 || this.f71576 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!downloadList.isEmpty()) {
            for (int i2 = 0; i2 < downloadList.size(); i2++) {
                arrayList.add(Long.valueOf(downloadList.get(i2).m77439()));
            }
        }
        if (!installedFromCache && installList != null && !installList.isEmpty()) {
            for (int i3 = 0; i3 < installList.size(); i3++) {
                arrayList.add(Long.valueOf(installList.get(i3).m77439()));
            }
        }
        if (arrayList.size() > 0) {
            this.f71572 = true;
            this.f71576.m22685(arrayList, this.f71586);
        }
    }

    /* JADX INFO: renamed from: ι, reason: contains not printable characters */
    private void m79800() {
        if (this.f71591 != null) {
            ((ru3) fy2.m16212(ru3.class, AppUtil.getAppContext())).unRegisterNetworkCallback(this.f71591);
            this.f71591 = null;
        }
    }

    /* JADX INFO: renamed from: г, reason: contains not printable characters */
    private void m79801(List<LocalDownloadInfo> downloadList, List<LocalDownloadInfo> installList) {
        int size;
        m79759(downloadList.isEmpty(), installList == null || installList.isEmpty());
        if (y15.isNewSortEnabled()) {
            size = InstalledAppRepository.f71927.m80436();
        } else {
            size = installList == null ? 0 : installList.size();
        }
        this.f71578.m79963(downloadList, installList, size);
        m79799(downloadList, installList, false);
        na6.m35814().mo6669(m81362());
    }

    /* JADX INFO: renamed from: ӏ, reason: contains not printable characters */
    private void m79802(boolean result) {
        if (this.f72534 == null) {
            return;
        }
        if (!result) {
            View view = this.f71573;
            if (view != null) {
                view.setVisibility(8);
                this.f72534.m96934(this.f71573);
                return;
            }
            return;
        }
        if (this.f71573 == null && getActivity() != null) {
            this.f71573 = View.inflate(getActivity(), R.layout.layout_clean_space_hint, null);
            if (DeviceUtil.isTablet()) {
                ((FontAdapterTextView) this.f71573.findViewById(R.id.text_clean_hint)).setText(getActivity().getString(com.heytap.market.string.common.R.string.main_tablet_clean_file_hint));
            }
            this.f71573.setOnClickListener(new View.OnClickListener() { // from class: a.a.a.u65
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f48435.m79811(view2);
                }
            });
            this.f72534.m96932(this.f71573);
            c2g.m5757(e0g.n.f9765, null, null);
        }
        View view2 = this.f71573;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: ւ, reason: contains not printable characters */
    private void m79804() {
        if (this.f71579 == null || getContext() == null) {
            return;
        }
        this.f71579.m80001(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ו, reason: contains not printable characters */
    public void m79805(int what, LocalDownloadInfo localDownloadInfo) {
        j jVar = this.f71587;
        if (jVar == null) {
            return;
        }
        if (what == 10002 && localDownloadInfo == null) {
            m79760();
        } else {
            jVar.removeMessages(what);
            this.f71587.obtainMessage(what, localDownloadInfo).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean m79806() {
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                return arguments.getBoolean("is_from_notification", false);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ء, reason: contains not printable characters */
    private void m79807() {
        w5h.m58912().m58921();
        cqh.m7379(this.f72536, "oap://mk/tshcln").m7411(2).m7422();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: أ, reason: contains not printable characters */
    public /* synthetic */ void m79809(final String str, final String str2) {
        final w65 w65VarM22681 = i75.m22681(AppUtil.getAppContext(), str);
        t0h.m51437(new Runnable() { // from class: a.a.a.v65
            @Override // java.lang.Runnable
            public final void run() {
                this.f50665.m79808(str2, str, w65VarM22681);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public /* synthetic */ void m79810(String str) {
        DownloadManagerAdapter downloadManagerAdapter = this.f71578;
        if (downloadManagerAdapter == null) {
            return;
        }
        m79759(downloadManagerAdapter.m79955(), this.f71578.m79954() == 0);
        m79815();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ٱ, reason: contains not printable characters */
    public /* synthetic */ void m79811(View view) {
        c2g.m5757(e0g.n.f9766, null, null);
        qz4.m45833().gotoClear(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ٲ, reason: contains not printable characters */
    public /* synthetic */ void m79812(View view) {
        c2g.m5756(e0g.f.f9348, "", c2g.m5763(this));
        if (((dy7) fy2.m16208(dy7.class)).canLoginAccount()) {
            this.f71574.login(getActivity(), this.f71580, gh7.m17945(l0g.m30143().m30167(this), ezf.v1.f14173));
        } else {
            ToastUtil.getInstance(getContext()).showQuickToast(DeviceUtil.isTablet() ? wt8.f54131.m60845().getPlatformThirdBrandUnSupportLogin() : wt8.f54131.m60845().getThirdBrandUnSupportLogin());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ٵ, reason: contains not printable characters */
    public void m79814(Intent intent) {
        if (intent == null || intent.getData() == null) {
            return;
        }
        final String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
        if (TextUtils.isEmpty(schemeSpecificPart)) {
            return;
        }
        final String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (y15.isNewSortEnabled()) {
            if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                InstalledAppRepository.f71927.m80445(schemeSpecificPart);
            } else if ("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_REPLACED".equals(action)) {
                LocalDownloadInfo localDownloadInfoMo14290 = qz4.m45830().mo14290(schemeSpecificPart);
                if (m79768(localDownloadInfoMo14290)) {
                    InstalledAppRepository.f71927.m80431(localDownloadInfoMo14290);
                } else {
                    InstalledAppRepository.f71927.m80442();
                }
            } else {
                InstalledAppRepository.f71927.m80442();
            }
            this.f71576.m22688();
            return;
        }
        if (!d75.m8634()) {
            if (this.f71576 == null || !isAdded()) {
                return;
            }
            this.f71576.m22688();
            return;
        }
        if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
            t0h.m51437(new Runnable() { // from class: a.a.a.o65
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34595.m79787(action, schemeSpecificPart);
                }
            });
            return;
        }
        if ("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_REPLACED".equals(action)) {
            t0h.m51434(new Runnable() { // from class: a.a.a.p65
                @Override // java.lang.Runnable
                public final void run() {
                    this.f36735.m79809(schemeSpecificPart, action);
                }
            });
        } else {
            if (this.f71576 == null || !isAdded()) {
                return;
            }
            this.f71576.m22688();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦ, reason: contains not printable characters */
    public void m79815() {
        DownloadManagerAdapter downloadManagerAdapter = this.f71578;
        if (downloadManagerAdapter != null) {
            downloadManagerAdapter.m79960();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ݳ, reason: contains not printable characters */
    public /* synthetic */ void m79816(HashMap map) {
        if (this.f71582.mo61628()) {
            m79807();
        } else {
            m79831();
        }
        this.f71582.setVisibility(8);
        b09.f1974.m2654().statSpaceCleanViewClean(map);
        if (this.f71578.m79955() && this.f71578.m79954() == 0) {
            return;
        }
        this.f72534.m96934(this.f72548);
        this.f71569 = false;
        this.f71578.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ݴ, reason: contains not printable characters */
    public /* synthetic */ void m79817(String str, View view) {
        Map<String, String> map = new HashMap<>();
        map.put("opt_obj", ezf.g0.f13703);
        if (!TextUtils.isEmpty(str)) {
            map = n0g.m35062(str, map);
        }
        pzf.m43065().m43076("10005", "5197", map);
        m79769();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ৲, reason: contains not printable characters */
    public void m79824() {
        boolean zCheckLogin = this.f71574.checkLogin();
        boolean zM79785 = m79785();
        if (getActivity() instanceof DownloadManageActivity) {
            ((DownloadManageActivity) getActivity()).m79755();
        }
        m79756(zCheckLogin);
        m79802(zM79785);
    }

    /* JADX INFO: renamed from: ഽ, reason: contains not printable characters */
    private void m79825(List<LocalDownloadInfo> data) {
        if (!m79806()) {
            if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                LogUtility.d("cdo_feedback_tag", getClass().getName() + "---not from click push--- , not show dialog!");
                return;
            }
            return;
        }
        if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
            LogUtility.d("cdo_feedback_tag", getClass().getName() + "---is from click push--- ,  show dialog!");
        }
        int iM79762 = m79762(data);
        if (iM79762 != -1) {
            qz4.m45833().showDownloadFailedDialog(data.get(iM79762), data.get(iM79762).m77579(), "");
        }
    }

    /* JADX INFO: renamed from: ྋ, reason: contains not printable characters */
    private void m79826() {
        if (getContext() == null || !uqg.isNewAppManagement()) {
            return;
        }
        if (this.f71579 == null) {
            this.f71579 = new m();
        }
        this.f71579.m80000(getContext(), new m.b() { // from class: a.a.a.r65
            @Override // com.heytap.market.appmanage.core.download.downloadmgr.m.b
            /* JADX INFO: renamed from: Ϳ */
            public final void mo30846(Intent intent) {
                this.f41896.m79814(intent);
            }
        });
    }

    /* JADX INFO: renamed from: ჼ, reason: contains not printable characters */
    private long m79827(File path) {
        if (path == null) {
            return -1L;
        }
        return path.getUsableSpace();
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment
    public boolean onBackPressed() {
        if (m79789()) {
            return true;
        }
        if (!ezf.f12719.equals(this.f71583) && !"6".equals(this.f71584.m54128())) {
            return super.onBackPressed();
        }
        qtg.m45463(getActivity());
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        ebh.m11679(this.f72534, -1, 0);
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment, com.heytap.card.api.fragment.BaseLoadingFragment, com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m81356();
        m81359();
        m81362();
        mo81358();
        m81361();
        m81357();
        if (!(getActivity() instanceof DownloadManageActivity)) {
            m79828();
        }
        this.f71587 = new j(this);
        this.f71584 = gge.m17815(uph.m55377(getActivity().getIntent()));
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment, com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        j jVar = this.f71587;
        if (jVar != null) {
            jVar.removeCallbacksAndMessages(null);
        }
        DownloadManagerAdapter downloadManagerAdapter = this.f71578;
        if (downloadManagerAdapter != null) {
            downloadManagerAdapter.onDestroy();
        }
        i75 i75Var = this.f71576;
        if (i75Var != null) {
            i75Var.destroy();
        }
        if (this.f71578 != null) {
            qz4.m45830().mo14297(this.f71578.m79949());
        }
        ((xb8) fy2.m16208(xb8.class)).unregisterStateObserver(this, s16.f43815);
        ((xb8) fy2.m16208(xb8.class)).unregisterStateObserver(this, s16.f43814);
        tg1.m52421(tg1.f46879);
        m79800();
        qr2.m45200().clearPreLoadCache();
        m99.m33274();
    }

    @Override // com.heytap.card.api.fragment.BaseLoadingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        m79804();
        j jVar = this.f71587;
        if (jVar != null) {
            jVar.removeCallbacksAndMessages(null);
        }
        i75 i75Var = this.f71576;
        if (i75Var != null) {
            i75Var.destroy();
        }
        m79800();
        this.f71577 = true;
        this.f71569 = false;
        this.f71571 = false;
        this.f71572 = false;
        this.f72548 = null;
        this.f71581 = null;
        this.f71582 = null;
        this.f71570 = null;
        this.f71575 = null;
        this.f71573 = null;
        this.f72551 = null;
        super.onDestroyView();
        ((vq8) fy2.m16208(vq8.class)).requestNoticeGuideIfNeed(ymd.f58074, String.valueOf(mo79839()));
    }

    @Override // a.a.a.zb8
    public void onEventRecieved(int i2, Object o) {
        if (!(o instanceof Integer) || ((Integer) o).intValue() == 1001) {
            switch (i2) {
                case s16.f43815 /* -200007 */:
                    eh5.m12195(this.f71578.m79947());
                    break;
                case s16.f43814 /* -200006 */:
                    this.f72547.mo3436(this.f71578.m79950());
                    break;
            }
        }
    }

    @Override // com.nearme.module.ui.fragment.BaseFragment
    public void onNewIntent(Intent intent) {
        this.f71584 = gge.m17815(uph.m55377(intent));
        super.onNewIntent(intent);
        String strM79767 = m79767(intent);
        this.f71583 = strM79767;
        if (TextUtils.isEmpty(strM79767)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("enter_source", this.f71583);
        l0g.m30143().m30156(this, map);
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment, com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        m79804();
        super.onPause();
        c49.f4560.m5926().unRegisterListener(this.f71592);
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment, com.nearme.module.ui.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m79826();
        m79815();
        m79824();
        DownloadManagerAdapter downloadManagerAdapter = this.f71578;
        if (downloadManagerAdapter != null) {
            downloadManagerAdapter.onResume();
        }
        c49.f4560.m5926().registerListener(this.f71592);
        if (this.f71577) {
            this.f71577 = false;
            return;
        }
        mo79842();
        if (this.f71576 != null && d75.m8634()) {
            this.f71576.m22688();
        }
        DownloadManagerAdapter downloadManagerAdapter2 = this.f71578;
        if (downloadManagerAdapter2 == null || downloadManagerAdapter2.getItemCount() <= 0) {
            return;
        }
        this.f71578.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ǃ, reason: contains not printable characters */
    void m79828() {
        if (this.f71588 || getContext() == null) {
            return;
        }
        this.f71588 = true;
        qr2.m45200().preLoadRecomenedCard(getContext());
    }

    @Override // com.nearme.module.ui.view.LoadDataView
    /* JADX INFO: renamed from: ǐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void renderView(Object[] data) {
        if (getView() == null) {
            return;
        }
        List<LocalDownloadInfo> list = (List) data[0];
        Object obj = data[1];
        if (d75.m8627(obj)) {
            m79761(list, (List) obj);
        } else {
            m79801(list, (List) obj);
        }
        m79815();
        m79825((List) data[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ʶ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DownloadManagerAdapter mo79834() {
        if (this.f71578 != null) {
            qz4.m45830().mo14297(this.f71578.m79949());
            this.f71578.onDestroy();
        }
        DownloadManagerAdapter downloadManagerAdapter = new DownloadManagerAdapter(getActivity(), l0g.m30143().m30167(this), l0g.m30143().m30167(m81356()), l0g.m30143().m30167(this.f72544), this.f72534, m81357(), m81360(), mo79839(), new vs2(this.f72536, this.f72534, l0g.m30143().m30167(this), null, null), y15.getOutShowCount());
        this.f71578 = downloadManagerAdapter;
        downloadManagerAdapter.m79961(new DownloadManagerAdapter.i() { // from class: a.a.a.q65
            @Override // com.heytap.market.appmanage.core.download.downloadmgr.DownloadManagerAdapter.i
            /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
            public final void mo43809(String str) {
                this.f39548.m79810(str);
            }
        });
        return this.f71578;
    }

    /* JADX INFO: renamed from: ا, reason: contains not printable characters */
    public void m79831() {
        this.f72536.startActivity(new Intent(this.f72536, i49.f21570.m22416().getStorageCleanUninstallAppsActivityClass()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public i75 mo79843() {
        m81355();
        i75 i75Var = this.f71576;
        if (i75Var != null) {
            i75Var.destroy();
        }
        i75 i75Var2 = new i75();
        this.f71576 = i75Var2;
        i75Var2.mo24580(this);
        m79786();
        if (mo79849()) {
            this.f71576.m22689(this.f72545);
            this.f71576.m22686(this.f72544);
        }
        return this.f71576;
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ຩ, reason: contains not printable characters */
    protected void mo79833(int height) {
        if (height > 0) {
            MarketAppbarPageUtil.f86897.m96585(this.f72534, height);
        }
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ྉ, reason: contains not printable characters */
    protected List<ma6> mo79835() {
        return this.f71578.m79951();
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ྌ, reason: contains not printable characters */
    protected o19<String, LocalDownloadInfo> mo79836() {
        if (this.f71590 == null) {
            this.f71590 = new b();
        }
        return this.f71590;
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ဢ, reason: contains not printable characters */
    protected String mo79837() {
        return getString(com.heytap.market.string.common.R.string.empty_no_downloaded);
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ဨ, reason: contains not printable characters */
    protected List<ma6> mo79838() {
        return this.f71578.m79952();
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ၛ, reason: contains not printable characters */
    public int mo79839() {
        return 3005;
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ၜ, reason: contains not printable characters */
    protected List<ma6> mo79840() {
        DownloadManagerAdapter downloadManagerAdapter = this.f71578;
        return downloadManagerAdapter == null ? new ArrayList() : downloadManagerAdapter.m79953();
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ၝ, reason: contains not printable characters */
    protected Map<String, String> mo79841() {
        HashMap map = new HashMap();
        HashMap<String, String> mapM55383 = uph.m55383(getActivity().getIntent());
        if (mapM55383.containsKey(ezf.f0.f13405)) {
            map.putAll(mapM55383);
            this.f72550 = mapM55383;
        }
        if (getActivity() != null) {
            String strM79767 = m79767(getActivity().getIntent());
            this.f71583 = strM79767;
            if (!TextUtils.isEmpty(strM79767)) {
                map.put("enter_source", this.f71583);
            }
        }
        return map;
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ၮ, reason: contains not printable characters */
    protected void mo79842() {
        if (this.f72548 == null) {
            this.f72548 = LayoutInflater.from(this.f72536).inflate(yw8.f58658.m65568().getUninstallColorEmptyPageLayoutRes(), (ViewGroup) null);
        }
        this.f71581 = (ColorEmptyPage) this.f72548.findViewById(R.id.custom_empty_page);
        ViewStub viewStub = (ViewStub) this.f72548.findViewById(com.heytap.market.api.R.id.vs_space_clean);
        int iM20241 = hcd.m20241() * 1048576;
        int iM20240 = hcd.m20240();
        int iM20239 = hcd.m20239();
        Long lM33005 = m5h.m33005();
        int iM33012 = m5h.m33012();
        boolean z = System.currentTimeMillis() - ((long) (iM20239 * 86400000)) > m5h.m33010().longValue();
        if (!zhd.f60245.mo1232() || ((lM33005.longValue() <= iM20241 && iM33012 <= iM20240) || !z)) {
            xa1 xa1Var = this.f71582;
            if (xa1Var != null) {
                xa1Var.setVisibility(8);
            }
        } else {
            if (this.f71582 == null) {
                View viewInflate = viewStub.inflate();
                if (viewInflate instanceof xa1) {
                    this.f71582 = (xa1) viewInflate;
                }
            }
            this.f71582.mo61627(iM20241, iM20240);
            final HashMap map = new HashMap();
            map.putAll(c2g.m5764(l0g.m30143().m30167(this)));
            map.put("trash_size", this.f71582.getTrashSize());
            map.put("app_size", this.f71582.getAppSize() + "");
            b09.f1974.m2654().statSpaceCleanViewShow(map);
            this.f71582.setCleanOnClickListener(new w43() { // from class: a.a.a.s65
                @Override // a.a.a.w43
                /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
                public final void mo49354() {
                    this.f44139.m79816(map);
                }
            });
            this.f71582.setCloseOnClickListener(new i73() { // from class: a.a.a.t65
                @Override // a.a.a.i73
                public final void onClose() {
                    this.f46182.m79791(map);
                }
            });
        }
        ru3 ru3Var = (ru3) fy2.m16212(ru3.class, getContext());
        if (ru3Var.isAvailableNetwork(ru3Var.getNetworkInfoFromCache())) {
            this.f71581.setMessage(mo79837());
            this.f71581.setImage(com.nearme.uikit.R.drawable.uikit_no_download_default_page);
            this.f71581.setSettingText(com.heytap.market.string.common.R.string.empty_find_more_app);
            this.f71581.setActionButtonTag(1004);
            this.f71581.setSettingBtnDraw(false);
            this.f71581.setNeedResetOnConfigChange(false);
        } else {
            this.f71581.setMessage(vmc.m57704());
            this.f71581.setImageAndPlayAnimation(com.nearme.uikit.R.drawable.uikit_net_no_link, zca.f60010, zca.f60011);
            this.f71581.setSettingText(com.heytap.market.string.common.R.string.uk_common_setting);
            this.f71581.setSettingBtnDraw(true);
            this.f71581.setActionButtonTag(1003);
        }
        this.f71581.applyOs17EmptyState();
        this.f71581.setActionButtonOnClickListener(new c());
        this.f72548.setOnClickListener(new d());
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ၺ, reason: contains not printable characters */
    protected void mo79844() {
        this.f72551 = null;
        super.mo79844();
        ebh.m11679(this.f72534, -1, 0);
        m79824();
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ၽ, reason: contains not printable characters */
    protected boolean mo79845() {
        return true;
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ၾ, reason: contains not printable characters */
    protected boolean mo79846() {
        return false;
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ႀ, reason: contains not printable characters */
    protected void mo79847(List<CardDto> responseList) {
        this.f71578.m79966(responseList);
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ႁ, reason: contains not printable characters */
    protected void mo79848(List<CardDto> responseList) {
        ArrayList arrayList = new ArrayList();
        if (!ListUtils.isNullOrEmpty(responseList)) {
            CardDto cardDto = responseList.get(0);
            m79794(cardDto, CardApiConstants.f64698, 1);
            arrayList.add(cardDto);
        }
        this.f71578.m79965(arrayList);
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ჽ, reason: contains not printable characters */
    protected boolean mo79849() {
        return !i5d.m22517().isMinorsMode();
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.BaseRecyclerViewDownloadFragment
    /* JADX INFO: renamed from: ჾ, reason: contains not printable characters */
    protected void mo79850() {
        this.f71576.m25326();
    }
}
