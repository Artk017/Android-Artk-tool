package com.heytap.market.appmanage.core.download.downloadmgr;

import a.a.a.aid;
import a.a.a.b75;
import a.a.a.b98;
import a.a.a.bw;
import a.a.a.c2g;
import a.a.a.cl7;
import a.a.a.cp2;
import a.a.a.cqh;
import a.a.a.cy2;
import a.a.a.d75;
import a.a.a.dzd;
import a.a.a.e0g;
import a.a.a.e28;
import a.a.a.e75;
import a.a.a.ea8;
import a.a.a.ebh;
import a.a.a.eh5;
import a.a.a.ezf;
import a.a.a.fy2;
import a.a.a.g85;
import a.a.a.gac;
import a.a.a.ggi;
import a.a.a.hcd;
import a.a.a.i85;
import a.a.a.id6;
import a.a.a.igf;
import a.a.a.ik9;
import a.a.a.il9;
import a.a.a.j1a;
import a.a.a.j30;
import a.a.a.jh8;
import a.a.a.jm9;
import a.a.a.k56;
import a.a.a.ka8;
import a.a.a.l48;
import a.a.a.ll9;
import a.a.a.lv8;
import a.a.a.ma6;
import a.a.a.n0g;
import a.a.a.n88;
import a.a.a.naa;
import a.a.a.pzf;
import a.a.a.qm5;
import a.a.a.qr2;
import a.a.a.qz4;
import a.a.a.r15;
import a.a.a.r38;
import a.a.a.ru3;
import a.a.a.s45;
import a.a.a.t0h;
import a.a.a.t9h;
import a.a.a.tg1;
import a.a.a.ts4;
import a.a.a.ube;
import a.a.a.vs2;
import a.a.a.vs8;
import a.a.a.w65;
import a.a.a.wag;
import a.a.a.wk9;
import a.a.a.x11;
import a.a.a.x45;
import a.a.a.xkd;
import a.a.a.y15;
import a.a.a.y97;
import a.a.a.z25;
import a.a.a.z45;
import a.a.a.z51;
import a.a.a.zhd;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.rotateview.COUIRotateView;
import com.heytap.card.api.constants.CardApiConstants;
import com.heytap.cdo.card.domain.dto.CardDto;
import com.heytap.cdo.card.domain.dto.CardStyleEnum;
import com.heytap.cdo.client.download.api.data.LocalDownloadInfo;
import com.heytap.cdo.client.download.stat.IDownloadStatManagerCreator;
import com.heytap.cdo.client.download.ui.notification.dcd.ChannelType;
import com.heytap.cdo.common.domain.dto.ResourceDto;
import com.heytap.cdo.detail.domain.dto.AppDetailDto;
import com.heytap.cdo.detail.domain.dto.detail.BaseDetailDto;
import com.heytap.market.appmanage.core.R;
import com.heytap.market.appmanage.core.download.downloadmgr.DownloadManagerAdapter;
import com.heytap.market.appmanage.core.download.installed.InstalledAppDataUtil;
import com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.RecyclerViewViewHolder;
import com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.adapter.AbstractRecyclerViewBaseAdapter;
import com.heytap.market.download.api.type.DownloadStatus;
import com.heytap.market.download.api.type.ExpectNetworkType;
import com.heytap.market.download.api.type.IncrementalStatus;
import com.nearme.common.util.AppUtil;
import com.nearme.common.util.ListUtils;
import com.nearme.network.dual.DualNetworkManager;
import com.nearme.platform.util.LogUtility;
import com.nearme.uikit.widget.recycler.CdoRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadManagerAdapter extends AbstractRecyclerViewBaseAdapter<Object, RecyclerViewViewHolder> implements vs8, AbsListView.RecyclerListener, ea8 {

    /* JADX INFO: renamed from: ຑ, reason: contains not printable characters */
    private static final int f71607 = 1;

    /* JADX INFO: renamed from: ຒ, reason: contains not printable characters */
    private static final String f71608 = "DownloadManagerAdapter";

    /* JADX INFO: renamed from: ࢨ, reason: contains not printable characters */
    private i f71609;

    /* JADX INFO: renamed from: ࢩ, reason: contains not printable characters */
    private y97 f71610;

    /* JADX INFO: renamed from: ࢪ, reason: contains not printable characters */
    private final int f71611;

    /* JADX INFO: renamed from: ࢫ, reason: contains not printable characters */
    private final int f71612;

    /* JADX INFO: renamed from: ࢬ, reason: contains not printable characters */
    private final int f71613;

    /* JADX INFO: renamed from: ࢭ, reason: contains not printable characters */
    private final int f71614;

    /* JADX INFO: renamed from: ࢮ, reason: contains not printable characters */
    private final int f71615;

    /* JADX INFO: renamed from: ࢯ, reason: contains not printable characters */
    private final int f71616;

    /* JADX INFO: renamed from: ࢰ, reason: contains not printable characters */
    private final int f71617;

    /* JADX INFO: renamed from: ࢱ, reason: contains not printable characters */
    private final int f71618;

    /* JADX INFO: renamed from: ࢲ, reason: contains not printable characters */
    private final int f71619;

    /* JADX INFO: renamed from: ࢳ, reason: contains not printable characters */
    private final int f71620;

    /* JADX INFO: renamed from: ࢴ, reason: contains not printable characters */
    private final jm9 f71621;

    /* JADX INFO: renamed from: ࢶ, reason: contains not printable characters */
    private jh8<LocalDownloadInfo> f71622;

    /* JADX INFO: renamed from: ࢷ, reason: contains not printable characters */
    private TextView f71623;

    /* JADX INFO: renamed from: ࢸ, reason: contains not printable characters */
    private COUIRotateView f71624;

    /* JADX INFO: renamed from: ࢾ, reason: contains not printable characters */
    private int f71630;

    /* JADX INFO: renamed from: ࢿ, reason: contains not printable characters */
    private boolean f71631;

    /* JADX INFO: renamed from: ࣄ, reason: contains not printable characters */
    private Context f71636;

    /* JADX INFO: renamed from: ࣅ, reason: contains not printable characters */
    private String f71637;

    /* JADX INFO: renamed from: ࣆ, reason: contains not printable characters */
    private ka8 f71638;

    /* JADX INFO: renamed from: ࣇ, reason: contains not printable characters */
    private b98 f71639;

    /* JADX INFO: renamed from: ৼ, reason: contains not printable characters */
    private boolean f71640;

    /* JADX INFO: renamed from: ૹ, reason: contains not printable characters */
    private TextView f71641;

    /* JADX INFO: renamed from: ಀ, reason: contains not printable characters */
    private LocalDownloadInfo f71642;

    /* JADX INFO: renamed from: ೱ, reason: contains not printable characters */
    private COUIPopupListWindow f71643;

    /* JADX INFO: renamed from: ೲ, reason: contains not printable characters */
    private r15 f71644;

    /* JADX INFO: renamed from: ഄ, reason: contains not printable characters */
    private dzd f71645;

    /* JADX INFO: renamed from: ഩ, reason: contains not printable characters */
    private naa<String, t9h, String> f71646;

    /* JADX INFO: renamed from: ൔ, reason: contains not printable characters */
    private vs2 f71649;

    /* JADX INFO: renamed from: ൕ, reason: contains not printable characters */
    private vs2 f71650;

    /* JADX INFO: renamed from: ൖ, reason: contains not printable characters */
    private n88 f71651;

    /* JADX INFO: renamed from: ൟ, reason: contains not printable characters */
    private long f71652;

    /* JADX INFO: renamed from: ຉ, reason: contains not printable characters */
    private vs2 f71654;

    /* JADX INFO: renamed from: ຎ, reason: contains not printable characters */
    private final String f71656;

    /* JADX INFO: renamed from: ຏ, reason: contains not printable characters */
    private boolean f71657;

    /* JADX INFO: renamed from: ࢹ, reason: contains not printable characters */
    private List<LocalDownloadInfo> f71625 = new ArrayList();

    /* JADX INFO: renamed from: ࢺ, reason: contains not printable characters */
    private List<LocalDownloadInfo> f71626 = new ArrayList();

    /* JADX INFO: renamed from: ࢻ, reason: contains not printable characters */
    private List<LocalDownloadInfo> f71627 = new ArrayList();

    /* JADX INFO: renamed from: ࢼ, reason: contains not printable characters */
    private List<w65> f71628 = new ArrayList();

    /* JADX INFO: renamed from: ࢽ, reason: contains not printable characters */
    private List<w65> f71629 = new ArrayList();

    /* JADX INFO: renamed from: ࣀ, reason: contains not printable characters */
    private List<CardDto> f71632 = new ArrayList();

    /* JADX INFO: renamed from: ࣁ, reason: contains not printable characters */
    private List<CardDto> f71633 = new ArrayList();

    /* JADX INFO: renamed from: ࣂ, reason: contains not printable characters */
    private CopyOnWriteArrayList<Object> f71634 = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: ࣃ, reason: contains not printable characters */
    private final cl7 f71635 = new cl7(this.f71632);

    /* JADX INFO: renamed from: ഺ, reason: contains not printable characters */
    private boolean f71647 = false;

    /* JADX INFO: renamed from: ൎ, reason: contains not printable characters */
    private long f71648 = 0;

    /* JADX INFO: renamed from: ຆ, reason: contains not printable characters */
    protected Map<String, Integer> f71653 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ຌ, reason: contains not printable characters */
    private Integer f71655 = null;

    /* JADX INFO: renamed from: ຐ, reason: contains not printable characters */
    z51.d f71658 = new f();

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        final /* synthetic */ List f71659;

        /* JADX INFO: renamed from: ࢧ, reason: contains not printable characters */
        final /* synthetic */ View f71660;

        /* JADX INFO: renamed from: ࢨ, reason: contains not printable characters */
        final /* synthetic */ LocalDownloadInfo f71661;

        a(final List val$itemViews, final View val$incItem, final LocalDownloadInfo val$localDownloadInfo) {
            this.f71659 = val$itemViews;
            this.f71660 = val$incItem;
            this.f71661 = val$localDownloadInfo;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            DownloadManagerAdapter.this.f71647 = false;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f71659);
            arrayList.add(this.f71660);
            if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                LogUtility.d(DownloadManagerAdapter.f71608, "doAnimal，pkg = " + this.f71661.m77554());
            }
            DownloadManagerAdapter.this.m79936(this.f71661);
            DownloadManagerAdapter.this.m79937(arrayList);
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        final /* synthetic */ List f71663;

        /* JADX INFO: renamed from: ࢧ, reason: contains not printable characters */
        final /* synthetic */ List f71664;

        b(final List val$downloadList, final List val$installedCacheList) {
            this.f71663 = val$downloadList;
            this.f71664 = val$installedCacheList;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Integer value;
            super.onAnimationEnd(animation);
            DownloadManagerAdapter.this.m79934(this.f71663, this.f71664);
            Iterator<Map.Entry<String, Integer>> it = DownloadManagerAdapter.this.f72890.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Integer> next = it.next();
                if (DownloadManagerAdapter.this.m79912(this.f71663, next.getKey()) && (value = next.getValue()) != null) {
                    View childAt = ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildAt((value.intValue() + ggi.m17896(((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889)) - Math.max(0, ggi.m17894(((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889)));
                    if (childAt != null) {
                        childAt.setAlpha(1.0f);
                    }
                    it.remove();
                }
            }
            ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.setInteruptForAnim(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            super.onAnimationStart(animation);
            ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.setInteruptForAnim(true);
        }
    }

    class c implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        final /* synthetic */ Handler f71666;

        c(final Handler val$handler) {
            this.f71666 = val$handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ԩ, reason: contains not printable characters */
        public /* synthetic */ void m79969(ViewTreeObserver.OnDrawListener onDrawListener, Handler handler) {
            final View viewFindViewById;
            ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getViewTreeObserver().removeOnDrawListener(onDrawListener);
            RecyclerView.LayoutManager layoutManager = ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                for (int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                    if (viewFindViewByPosition != null && DownloadManagerAdapter.this.f71656.equals(String.valueOf(viewFindViewByPosition.getTag(R.id.tag_convert_app_id))) && (viewFindViewById = viewFindViewByPosition.findViewById(R.id.list_press_feedback)) != null) {
                        viewFindViewById.setPressed(true);
                        handler.postDelayed(new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                viewFindViewById.setPressed(false);
                            }
                        }, 500L);
                        DownloadManagerAdapter.this.f71657 = true;
                    }
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            final Handler handler = this.f71666;
            handler.post(new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71682.m79969(this, handler);
                }
            });
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ࢦ, reason: contains not printable characters */
        final /* synthetic */ List f71668;

        /* JADX INFO: renamed from: ࢧ, reason: contains not printable characters */
        final /* synthetic */ List f71669;

        d(final List val$downloadList, final List val$installedList) {
            this.f71668 = val$downloadList;
            this.f71669 = val$installedList;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Integer value;
            super.onAnimationEnd(animation);
            DownloadManagerAdapter.this.m79933(this.f71668, this.f71669);
            Iterator<Map.Entry<String, Integer>> it = DownloadManagerAdapter.this.f72890.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Integer> next = it.next();
                if (DownloadManagerAdapter.this.m79912(this.f71668, next.getKey()) && (value = next.getValue()) != null) {
                    View childAt = ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildAt((value.intValue() + ggi.m17896(((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889)) - Math.max(0, ggi.m17894(((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889)));
                    if (childAt != null) {
                        childAt.setAlpha(1.0f);
                    }
                    it.remove();
                }
            }
            ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.setInteruptForAnim(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            super.onAnimationStart(animation);
            ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.setInteruptForAnim(true);
        }
    }

    class e extends naa<String, t9h, String> {

        /* JADX INFO: renamed from: Ԫ, reason: contains not printable characters */
        final /* synthetic */ LocalDownloadInfo f71671;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String key, String bindTag, final LocalDownloadInfo val$incDownloadInfo) {
            super(key, bindTag);
            this.f71671 = val$incDownloadInfo;
        }

        @Override // a.a.a.w18
        /* JADX INFO: renamed from: ԫ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo406(String pkgName, t9h value) {
            e75 e75Var;
            LocalDownloadInfo localDownloadInfoMo14290 = qz4.m45830().mo14290(pkgName);
            if (localDownloadInfoMo14290 == null || TextUtils.isEmpty(localDownloadInfoMo14290.m77554()) || localDownloadInfoMo14290.m77488() == null || localDownloadInfoMo14290.m77488().m46468() == null || !localDownloadInfoMo14290.m77616() || DownloadManagerAdapter.this.f71625.isEmpty() || localDownloadInfoMo14290.m77493() != DownloadStatus.INSTALLED || localDownloadInfoMo14290.m77488().m46468().m28522() != IncrementalStatus.INC_STARTED) {
                return;
            }
            boolean z = false;
            LocalDownloadInfo localDownloadInfo = (LocalDownloadInfo) DownloadManagerAdapter.this.f71625.get(0);
            if (localDownloadInfo == null) {
                return;
            }
            boolean zM11136 = false;
            for (int i = 0; i < ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildCount(); i++) {
                View childAt = ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildAt(i);
                if (childAt.getTag() instanceof e75) {
                    e75 e75Var2 = (e75) childAt.getTag();
                    if (e75Var2.m11139().m77554().equals(pkgName)) {
                        zM11136 = e75Var2.m11136();
                    }
                }
            }
            if (zM11136) {
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManagerAdapter.f71608, "animation doing");
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            View view = null;
            View view2 = null;
            boolean z2 = true;
            for (int i2 = 0; i2 < ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildCount(); i2++) {
                View childAt2 = ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildAt(i2);
                if ((childAt2.getTag() instanceof e75) && (e75Var = (e75) childAt2.getTag()) != null && e75Var.m11139() != null && !TextUtils.isEmpty(e75Var.m11139().m77554())) {
                    if (e75Var.m11139().m77554().equals(localDownloadInfo.m77554())) {
                        view = childAt2;
                    }
                    if (e75Var.m11139().m77554().equals(this.f71671.m77554())) {
                        z2 = false;
                    }
                    if (!z2) {
                        if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                            LogUtility.d(DownloadManagerAdapter.f71608, "set " + pkgName + " is animal end");
                        }
                        LocalDownloadInfo localDownloadInfoM11139 = e75Var.m11139();
                        e75Var.m11141(true);
                        if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                            LogUtility.d(DownloadManagerAdapter.f71608, "incItem pkg is " + localDownloadInfoM11139.m77554());
                        }
                        if (localDownloadInfoM11139.m77554().equals(localDownloadInfo.m77554())) {
                            DownloadManagerAdapter.this.notifyDataSetChanged();
                            return;
                        } else {
                            DownloadManagerAdapter.this.m79913(arrayList, childAt2, localDownloadInfoM11139);
                            return;
                        }
                    }
                    arrayList.add(childAt2);
                    view2 = childAt2;
                }
            }
            if (pkgName.equals(localDownloadInfo.m77488().mo37263())) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            LocalDownloadInfo localDownloadInfo2 = null;
            int i3 = 0;
            for (int i4 = 0; i4 < DownloadManagerAdapter.this.f71634.size(); i4++) {
                Object obj = DownloadManagerAdapter.this.f71634.get(i4);
                if (obj instanceof LocalDownloadInfo) {
                    LocalDownloadInfo localDownloadInfo3 = (LocalDownloadInfo) obj;
                    if (((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildCount() > i4 && (((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildAt(i4).getTag() instanceof e75) && ((e75) ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildAt(i4).getTag()).m11139().m77551() < 100.0f) {
                        arrayList2.add(((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getChildAt(i4));
                    }
                    if (pkgName.equals(localDownloadInfo3.m77554())) {
                        i3 = i4;
                        localDownloadInfo2 = localDownloadInfo3;
                    }
                }
            }
            if (view != null && ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getScrollY() > view.getX() + view.getWidth()) {
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManagerAdapter.f71608, "listview scroll " + ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.getScrollY() + ",no animal and refresh data");
                }
                DownloadManagerAdapter.this.m79936(localDownloadInfo2);
                return;
            }
            String strMo37263 = localDownloadInfo2 == null ? null : localDownloadInfo2.m77488().mo37263();
            if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                LogUtility.d(DownloadManagerAdapter.f71608, "take incfsDownloadInfo ->" + strMo37263 + ",position ->" + i3);
            }
            e75 e75Var3 = view2 != null ? (e75) view2.getTag() : null;
            if (e75Var3 != null) {
                if (localDownloadInfo2 != null && localDownloadInfo2.m77476() == 1) {
                    z = true;
                }
                e75Var3.m11143(z);
                e75Var3.m11144(localDownloadInfo2, DownloadManagerAdapter.this.f71613, i3);
            }
            arrayList2.remove(view2);
            DownloadManagerAdapter.this.m79913(arrayList2, view2, localDownloadInfo2);
        }
    }

    class f implements z51.d {
        f() {
        }

        /* JADX INFO: renamed from: ނ, reason: contains not printable characters */
        private void m79979(LocalDownloadInfo localDownloadInfo) {
            HashMap map = new HashMap();
            map.put("biz_type", "16");
            m79981(localDownloadInfo, map);
            pzf.m43065().m43076("10005", e0g.f.f9182, map);
        }

        /* JADX INFO: renamed from: ރ, reason: contains not printable characters */
        private void m79980(LocalDownloadInfo localDownloadInfo) {
            HashMap map = new HashMap();
            map.put("biz_type", "16");
            m79981(localDownloadInfo, map);
            pzf.m43065().m43076("10005", e0g.f.f9181, map);
        }

        /* JADX INFO: renamed from: ބ, reason: contains not printable characters */
        private void m79981(LocalDownloadInfo localDownloadInfo, Map<String, String> map) {
            if (localDownloadInfo == null || map == null) {
                return;
            }
            try {
                map.putAll(((IDownloadStatManagerCreator) fy2.m16208(IDownloadStatManagerCreator.class)).create().getDownloadStatMap(localDownloadInfo.m77554()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ޅ, reason: contains not printable characters */
        public /* synthetic */ boolean m79982(LocalDownloadInfo localDownloadInfo, ResourceDto resourceDto, Map map) {
            jm9.m26560(map, localDownloadInfo);
            if (!y15.isNewSortEnabled()) {
                qz4.m45833().openApp(resourceDto, (Map<String, String>) map, DownloadManagerAdapter.this.f71636);
                return true;
            }
            ll9.m31592(localDownloadInfo, ll9.f28703);
            ik9.m23498(DownloadManagerAdapter.this.f71636, localDownloadInfo, resourceDto, map);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ކ, reason: contains not printable characters */
        public /* synthetic */ void m79983(LocalDownloadInfo localDownloadInfo, AdapterView adapterView, View view, int i, long j) {
            if (DownloadManagerAdapter.this.f71643 != null) {
                DownloadManagerAdapter.this.f71643.dismiss();
                DownloadManagerAdapter.this.f71643 = null;
            }
            m79979(localDownloadInfo);
            eh5.m12197(localDownloadInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: އ, reason: contains not printable characters */
        public /* synthetic */ void m79984(String str) {
            DownloadManagerAdapter.this.m79945(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ވ, reason: contains not printable characters */
        public /* synthetic */ void m79985(w65 w65Var) {
            final String strM58952 = w65Var.m58952();
            wk9.m60109(DownloadManagerAdapter.this.f71636.getApplicationContext()).m60112(strM58952);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71698.m79984(strM58952);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: މ, reason: contains not printable characters */
        public /* synthetic */ void m79986(final w65 w65Var) {
            t0h.m51434(new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71691.m79985(w65Var);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ފ, reason: contains not printable characters */
        public /* synthetic */ void m79987(LocalDownloadInfo localDownloadInfo, ts4.b bVar, ChannelType channelType) {
            int i = g.f71674[channelType.ordinal()];
            if (i == 1) {
                if (localDownloadInfo.m77488().m46507()) {
                    m79990(localDownloadInfo, bVar);
                    return;
                }
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManagerAdapter.f71608, "dual cell and dual wifi supported");
                }
                xkd.m62358(DownloadManagerAdapter.this.f71636, localDownloadInfo, 1016, DownloadManagerAdapter.this.f71637, ExpectNetworkType.DUAL_CELL_DUAL_WIFI, bVar);
                return;
            }
            if (i == 2) {
                if (localDownloadInfo.m77488().m46511() || localDownloadInfo.m77488().m46507()) {
                    m79990(localDownloadInfo, bVar);
                    return;
                }
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManagerAdapter.f71608, "single cell and dual wifi supported");
                }
                xkd.m62358(DownloadManagerAdapter.this.f71636, localDownloadInfo, 1016, DownloadManagerAdapter.this.f71637, ExpectNetworkType.TREBLE_NET, bVar);
                return;
            }
            if (i == 3) {
                if (localDownloadInfo.m77488().m46508() || localDownloadInfo.m77488().m46510() || localDownloadInfo.m77488().m46511() || localDownloadInfo.m77488().m46507()) {
                    m79990(localDownloadInfo, bVar);
                    return;
                }
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManagerAdapter.f71608, "dual cell and single wifi supported");
                }
                xkd.m62358(DownloadManagerAdapter.this.f71636, localDownloadInfo, 1016, DownloadManagerAdapter.this.f71637, ExpectNetworkType.DUAL_CELL_WIFI, bVar);
                return;
            }
            if (i != 4) {
                m79990(localDownloadInfo, bVar);
                return;
            }
            if (localDownloadInfo.m77488().m46509() || localDownloadInfo.m77488().m46508() || localDownloadInfo.m77488().m46510() || localDownloadInfo.m77488().m46511() || localDownloadInfo.m77488().m46507()) {
                m79990(localDownloadInfo, bVar);
                return;
            }
            if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                LogUtility.d(DownloadManagerAdapter.f71608, "single cell and single wifi supported");
            }
            xkd.m62358(DownloadManagerAdapter.this.f71636, localDownloadInfo, 1016, DownloadManagerAdapter.this.f71637, ExpectNetworkType.DUAL_NET, bVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ދ, reason: contains not printable characters */
        public /* synthetic */ void m79988(final LocalDownloadInfo localDownloadInfo, final ts4.b bVar) {
            LogUtility.w(DownloadManagerAdapter.f71608, "isWifiAvailible=" + DualNetworkManager.m94139().m94165() + ",isSubWifiAvailible=" + DualNetworkManager.m94139().m94163() + ",isCellularSwitchOn=" + DualNetworkManager.m94139().m94160());
            qz4.m45833().selectCellWithWifiChannel(false, new qm5() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.f
                @Override // a.a.a.qm5
                /* JADX INFO: renamed from: Ϳ */
                public final void mo6424(ChannelType channelType) {
                    this.f71688.m79987(localDownloadInfo, bVar, channelType);
                }
            });
        }

        /* JADX INFO: renamed from: ތ, reason: contains not printable characters */
        private void m79989(final LocalDownloadInfo data, final ts4.b listener) {
            if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                LogUtility.d(DownloadManagerAdapter.f71608, "showMultiChannelDownloadDialog original expectNetworkType=" + data.m77488().m46464());
            }
            t0h.m51434(new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71693.m79988(data, listener);
                }
            });
        }

        /* JADX INFO: renamed from: ލ, reason: contains not printable characters */
        private void m79990(LocalDownloadInfo data, ts4.b listener) {
            ru3 ru3Var = (ru3) fy2.m16212(ru3.class, AppUtil.getAppContext());
            if (data.m77623() || DownloadStatus.RESERVED == data.m77493() || ru3Var == null || !ru3Var.isMobileNetwork(ru3Var.getNetworkInfoFromCache())) {
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManagerAdapter.f71608, "show normal mobile net dialog");
                }
                xkd.m62353(DownloadManagerAdapter.this.f71636, data, 1013, DownloadManagerAdapter.this.f71637, null, listener);
            } else {
                if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                    LogUtility.d(DownloadManagerAdapter.f71608, "show cancel mobile net dialog");
                }
                xkd.m62353(DownloadManagerAdapter.this.f71636, data, 1017, DownloadManagerAdapter.this.f71637, null, listener);
            }
        }

        @Override // a.a.a.z51.d
        public void getExposureInfo(List<ma6> exposureInfoList) {
        }

        @Override // a.a.a.jv9
        /* JADX INFO: renamed from: Ϳ */
        public void mo27088(final View view, final Object data, int itemType, int position, int x, int y) {
            final LocalDownloadInfo localDownloadInfo;
            if ((DownloadManagerAdapter.this.f71643 == null || !DownloadManagerAdapter.this.f71643.isShowing()) && (data instanceof LocalDownloadInfo) && (localDownloadInfo = (LocalDownloadInfo) data) != null && DownloadStatus.PREPARE == localDownloadInfo.m77493()) {
                view.setBackgroundColor(DownloadManagerAdapter.this.f71636.getResources().getColor(com.nearme.uikit.R.color.NXtheme1_list_seletor_color_pressed));
                DownloadManagerAdapter.this.f71643 = new COUIPopupListWindow(DownloadManagerAdapter.this.f71636);
                DownloadManagerAdapter.this.f71643.setUseBackgroundBlur(true);
                DownloadManagerAdapter.this.f71642 = localDownloadInfo;
                ArrayList arrayList = new ArrayList();
                arrayList.add(new PopupListItem(DownloadManagerAdapter.this.f71636.getString(com.heytap.market.string.common.R.string.main_priority_download), true));
                DownloadManagerAdapter.this.f71643.setItemList(arrayList);
                DownloadManagerAdapter.this.f71643.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.d
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        view.setBackgroundResource(com.support.preference.R.drawable.coui_preference_bg_selector);
                    }
                });
                DownloadManagerAdapter.this.f71643.setDismissTouchOutside(true);
                DownloadManagerAdapter.this.f71643.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.e
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                        this.f71686.m79983(localDownloadInfo, adapterView, view2, i, j);
                    }
                });
                DownloadManagerAdapter.this.f71643.show(view, x, y);
                m79980(localDownloadInfo);
            }
        }

        @Override // a.a.a.z51.d
        /* JADX INFO: renamed from: Ԩ */
        public void mo62156(Object data, int position) {
        }

        @Override // a.a.a.z51.d
        /* JADX INFO: renamed from: ԩ */
        public void mo62157(Object data, int position) {
        }

        @Override // a.a.a.z51.d
        /* JADX INFO: renamed from: Ԫ */
        public void mo62158(Object item, int itemType, int position, View anchorView) {
            g85 g85Var = null;
            if (item instanceof w65) {
                final w65 w65Var = (w65) item;
                if (w65Var == null || TextUtils.isEmpty(w65Var.m58952())) {
                    return;
                }
                xkd.m62357(DownloadManagerAdapter.this.f71636, DownloadManagerAdapter.this.f71637, anchorView, new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f71696.m79986(w65Var);
                    }
                }, null);
                return;
            }
            LogUtility.i(DownloadManagerAdapter.f71608, "onPrepareCancel: position = " + position + "; itemType = " + itemType);
            LocalDownloadInfo localDownloadInfo = (LocalDownloadInfo) item;
            if (!DownloadManagerAdapter.this.m79924(itemType)) {
                xkd.m62354(DownloadManagerAdapter.this.f71636, localDownloadInfo, DownloadManagerAdapter.this.f71637, null);
                return;
            }
            if (localDownloadInfo != null && !TextUtils.isEmpty(localDownloadInfo.m77554()) && position >= 0) {
                DownloadManagerAdapter.this.m81766(localDownloadInfo.m77554(), Integer.valueOf(position));
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = ((AbstractRecyclerViewBaseAdapter) DownloadManagerAdapter.this).f72889.findViewHolderForLayoutPosition(position);
            if (viewHolderFindViewHolderForLayoutPosition instanceof RecyclerViewViewHolder) {
                Object objM81717 = ((RecyclerViewViewHolder) viewHolderFindViewHolderForLayoutPosition).m81717();
                if (objM81717 instanceof z51) {
                    g85Var = new g85((z51) objM81717);
                }
            }
            g85 g85Var2 = g85Var;
            if (localDownloadInfo.m77616() && localDownloadInfo.m77493() == DownloadStatus.INSTALLED && (localDownloadInfo.m77488().m46468().m28522() == IncrementalStatus.INC_STARTED || localDownloadInfo.m77488().m46468().m28522() == IncrementalStatus.INC_PAUSED || localDownloadInfo.m77488().m46468().m28522() == IncrementalStatus.INC_FAILED || localDownloadInfo.m77488().m46468().m28522() == IncrementalStatus.INC_FINISHED)) {
                xkd.m62353(DownloadManagerAdapter.this.f71636, localDownloadInfo, 1015, DownloadManagerAdapter.this.f71637, null, g85Var2);
                return;
            }
            if (DownloadManagerAdapter.this.m79922(localDownloadInfo)) {
                xkd.m62353(DownloadManagerAdapter.this.f71636, localDownloadInfo, 1013, DownloadManagerAdapter.this.f71637, null, g85Var2);
            } else if (DownloadStatus.PREPARE == localDownloadInfo.m77493()) {
                xkd.m62353(DownloadManagerAdapter.this.f71636, localDownloadInfo, 1018, DownloadManagerAdapter.this.f71637, null, g85Var2);
            } else {
                m79989(localDownloadInfo, g85Var2);
            }
        }

        @Override // a.a.a.z51.d
        /* JADX INFO: renamed from: ԫ */
        public void mo62159(Object data, int position, boolean isExpand) {
        }

        @Override // a.a.a.jv9
        /* JADX INFO: renamed from: Ԭ */
        public void mo27089(Object item, int itemType, int position, View anchorView) {
            if (item instanceof w65) {
                w65 w65Var = (w65) item;
                if (w65Var == null || TextUtils.isEmpty(w65Var.m58952())) {
                    return;
                }
                qz4.m45833().openApp(DownloadManagerAdapter.this.f71636, w65Var.m58952(), (Map<String, String>) null);
                return;
            }
            final LocalDownloadInfo localDownloadInfo = (LocalDownloadInfo) item;
            ResourceDto resourceDtoM79919 = (!y15.isNewSortEnabled() || DownloadManagerAdapter.this.m79924(itemType)) ? DownloadManagerAdapter.m79919(localDownloadInfo) : InstalledAppDataUtil.m80393(localDownloadInfo);
            DownloadStatus downloadStatusMo14320 = qz4.m45830().mo14320(resourceDtoM79919.getPkgName());
            int iIndexOf = (DownloadManagerAdapter.this.m79924(itemType) ? DownloadManagerAdapter.this.f71625 : DownloadManagerAdapter.this.f71626).indexOf(localDownloadInfo);
            HashMap map = new HashMap();
            map.put("pos", String.valueOf(iIndexOf));
            Map<String, String> mapM35062 = n0g.m35062(DownloadManagerAdapter.this.f71637, ube.m54246(map).m54248(resourceDtoM79919).m54264());
            if (!downloadStatusMo14320.equals(DownloadStatus.UPDATE)) {
                DownloadManagerAdapter.this.f71638.mo15084(new ka8.a() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.k
                    @Override // a.a.a.ka8.a
                    /* JADX INFO: renamed from: Ϳ */
                    public final boolean mo28161(ResourceDto resourceDto, Map map2) {
                        return this.f71700.m79982(localDownloadInfo, resourceDto, map2);
                    }
                });
                DownloadManagerAdapter.this.f71638.mo15085(resourceDtoM79919, mapM35062);
                return;
            }
            DownloadManagerAdapter.this.f71638.mo15084(null);
            jm9.m26560(mapM35062, localDownloadInfo);
            if (!y15.isNewSortEnabled()) {
                qz4.m45833().openApp(resourceDtoM79919, mapM35062, DownloadManagerAdapter.this.f71636);
            } else {
                ll9.m31592(localDownloadInfo, ll9.f28703);
                ik9.m23498(DownloadManagerAdapter.this.f71636, localDownloadInfo, resourceDtoM79919, mapM35062);
            }
        }

        @Override // a.a.a.z51.d
        /* JADX INFO: renamed from: ԭ */
        public void mo62160(View v, Object... params) {
        }

        @Override // a.a.a.jv9
        /* JADX INFO: renamed from: Ԯ */
        public void mo27090(Object item, int itemType, int position) {
            if (item instanceof w65) {
                w65 w65Var = (w65) item;
                ResourceDto resourceDtoM79920 = DownloadManagerAdapter.m79920(w65Var);
                Map<String, Object> mapM25080 = y15.isNewSortEnabled() ? j30.m25080(resourceDtoM79920, false) : j1a.m24946(resourceDtoM79920);
                il9.m23583(mapM25080, w65Var.m58945());
                if (aid.m1231().mo1233()) {
                    mapM25080.put(k56.f25884, k56.m27733(resourceDtoM79920));
                }
                int iIndexOf = DownloadManagerAdapter.this.f71628.indexOf(w65Var);
                HashMap map = new HashMap();
                map.put("pos", String.valueOf(iIndexOf));
                cqh.m7379(DownloadManagerAdapter.this.f71636, x11.f54542).m7418(DownloadManagerAdapter.this.f71637).m7387(ube.m54246(map).m54248(resourceDtoM79920).m54264()).m7385(mapM25080).m7422();
                return;
            }
            LocalDownloadInfo localDownloadInfo = (LocalDownloadInfo) item;
            boolean zM79924 = DownloadManagerAdapter.this.m79924(itemType);
            boolean z = y15.isNewSortEnabled() && !zM79924;
            ResourceDto resourceDtoM80393 = z ? InstalledAppDataUtil.m80393(localDownloadInfo) : DownloadManagerAdapter.m79919(localDownloadInfo);
            Map<String, Object> mapM25081 = z ? j30.m25080(resourceDtoM80393, false) : j1a.m24946(resourceDtoM80393);
            il9.m23584(mapM25081, localDownloadInfo);
            if (aid.m1231().mo1233()) {
                mapM25081.put(k56.f25884, k56.m27733(resourceDtoM80393));
            }
            int iIndexOf2 = (zM79924 ? DownloadManagerAdapter.this.f71625 : DownloadManagerAdapter.this.f71626).indexOf(localDownloadInfo);
            HashMap map2 = new HashMap();
            map2.put("pos", String.valueOf(iIndexOf2));
            cqh.m7379(DownloadManagerAdapter.this.f71636, x11.f54542).m7418(DownloadManagerAdapter.this.f71637).m7387(ube.m54246(map2).m54248(resourceDtoM80393).m54264()).m7385(mapM25081).m7422();
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
        static final /* synthetic */ int[] f71674;

        static {
            int[] iArr = new int[ChannelType.values().length];
            f71674 = iArr;
            try {
                iArr[ChannelType.DUAL_CELL_DUAL_WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71674[ChannelType.SINGLE_CELL_DUAL_WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71674[ChannelType.DUAL_CELL_SINGLE_WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71674[ChannelType.SINGLE_CELL_SINGLE_WIFI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class h extends r15 {
        /* JADX INFO: renamed from: Ԩ, reason: contains not printable characters */
        private void m79992(LocalDownloadInfo localDownloadInfo) {
            if (DownloadManagerAdapter.this.f71642 == null || DownloadManagerAdapter.this.f71643 == null || !DownloadManagerAdapter.this.f71643.isShowing() || !DownloadManagerAdapter.this.f71642.m77554().equals(localDownloadInfo.m77554())) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.heytap.market.appmanage.core.download.downloadmgr.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f71702.m79993();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ԩ, reason: contains not printable characters */
        public /* synthetic */ void m79993() {
            if (DownloadManagerAdapter.this.f71643 != null) {
                DownloadManagerAdapter.this.f71643.dismiss();
                DownloadManagerAdapter.this.f71643 = null;
            }
        }

        @Override // a.a.a.r15
        public void onDownloadCanceled(LocalDownloadInfo info) {
            super.onDownloadCanceled(info);
            m79992(info);
        }

        @Override // a.a.a.r15
        public void onDownloadFailed(String id, LocalDownloadInfo info, String realUrl, id6 failInfo) {
            super.onDownloadFailed(id, info, realUrl, failInfo);
            m79992(info);
        }

        @Override // a.a.a.r15
        public void onDownloadPause(LocalDownloadInfo info) {
            super.onDownloadPause(info);
            m79992(info);
        }

        @Override // a.a.a.r15
        public void onDownloadStart(LocalDownloadInfo info) {
            super.onDownloadStart(info);
            m79992(info);
        }

        @Override // a.a.a.r15
        public boolean onDownloadSuccess(String id, long fileSize, String filePath, String realUrl, LocalDownloadInfo info) {
            m79992(info);
            return super.onDownloadSuccess(id, fileSize, filePath, realUrl, info);
        }

        private h() {
        }
    }

    public interface i {
        /* JADX INFO: renamed from: Ϳ */
        void mo43809(String hiddenPackageName);
    }

    private class j {

        /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
        private int f71676;

        /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
        public int m79994() {
            return this.f71676;
        }

        /* JADX INFO: renamed from: Ԩ, reason: contains not printable characters */
        public void m79995(int viewType) {
            this.f71676 = viewType;
        }

        private j() {
        }
    }

    public DownloadManagerAdapter(Context mContext, String statPageKey, String recommendDownloadStatPageKey, String recommendHotStatPageKey, CdoRecyclerView recyclerView, gac recommendDownloadEventHandler, gac recommendHotEventHandler, int pageId, vs2 cardPageInfo, int maxInstalledShowSize) {
        int cardViewTypeCount = qr2.m45179().getCardViewTypeCount();
        this.f71611 = cardViewTypeCount;
        this.f71612 = cardViewTypeCount + 1;
        this.f71613 = cardViewTypeCount + 2;
        this.f71614 = cardViewTypeCount + 3;
        this.f71615 = cardViewTypeCount + 4;
        this.f71616 = cardViewTypeCount + 5;
        this.f71617 = cardViewTypeCount + 6;
        this.f71618 = cardViewTypeCount + 7;
        this.f71636 = mContext;
        this.f71637 = statPageKey;
        this.f72889 = recyclerView;
        this.f71640 = false;
        this.f71619 = Math.max(1, maxInstalledShowSize);
        this.f71620 = pageId;
        this.f71621 = new jm9(statPageKey, pageId);
        this.f71645 = new dzd(this.f72889);
        this.f71654 = cardPageInfo;
        this.f71638 = qz4.m45830().mo14315(mContext);
        this.f71639 = qz4.m45830().mo14324(mContext);
        HashMap map = new HashMap();
        map.put("stat_page_key", recommendHotStatPageKey);
        vs2 vs2Var = new vs2(mContext, this.f72889, recommendHotStatPageKey, map, recommendHotEventHandler);
        this.f71649 = vs2Var;
        vs2Var.m58041(this);
        vs2 vs2Var2 = this.f71649;
        CardApiConstants.ExtPageType extPageType = CardApiConstants.ExtPageType.DOWNLOAD_MANAGER;
        vs2Var2.m58034(extPageType);
        this.f71649.m58027("recommend_card_page_key", this.f71637);
        HashMap map2 = new HashMap();
        map2.put("stat_page_key", recommendDownloadStatPageKey);
        vs2 vs2Var3 = new vs2(mContext, this.f72889, recommendDownloadStatPageKey, map2, recommendDownloadEventHandler);
        this.f71650 = vs2Var3;
        vs2Var3.m58041(this);
        this.f71650.m58034(extPageType);
        this.f71650.m58027("recommend_card_page_key", this.f71637);
        this.f71644 = new h();
        qz4.m45830().mo14295(this.f71644);
        this.f71656 = n0g.m35056(this.f71637).get(ezf.f0.f13405);
        m79921();
    }

    /* JADX INFO: renamed from: ԯ, reason: contains not printable characters */
    public static /* synthetic */ void m79857(View view, float f2) {
        view.setTranslationY(f2);
        if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
            LogUtility.d(f71608, "doAnimal, itemViews translationY is -> " + f2);
        }
    }

    /* JADX INFO: renamed from: ࢳ, reason: contains not printable characters */
    private void m79911(RecyclerViewViewHolder holder) {
        this.f71623 = (TextView) holder.itemView.findViewById(R.id.show_more_text);
        this.f71624 = (COUIRotateView) holder.itemView.findViewById(R.id.show_more_arrow);
        m79942();
        COUIRotateView cOUIRotateView = this.f71624;
        if (cOUIRotateView != null) {
            cOUIRotateView.setExpanded(this.f71622.isExpanded());
        }
        View viewFindViewById = holder.itemView.findViewById(R.id.content_area);
        if (viewFindViewById != null) {
            cy2.m7932(viewFindViewById);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: a.a.a.d85
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f7355.m79925(view);
                }
            });
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (zhd.f60245.mo1232() && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ebh.m11644(this.f71636, 8.0f);
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ࢴ, reason: contains not printable characters */
    public boolean m79912(List<LocalDownloadInfo> list, String pkgName) {
        Iterator<LocalDownloadInfo> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().m77554(), pkgName)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ࢷ, reason: contains not printable characters */
    public void m79913(final List<View> itemViews, final View incItem, final LocalDownloadInfo localDownloadInfo) {
        if (itemViews == null || itemViews.isEmpty() || incItem == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: a.a.a.x75
            @Override // java.lang.Runnable
            public final void run() {
                this.f54841.m79926(incItem, itemViews, localDownloadInfo);
            }
        });
    }

    /* JADX INFO: renamed from: ࢹ, reason: contains not printable characters */
    private List<ma6> m79914(List<CardDto> cardDtoList) {
        List<ma6> exposureInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            RecyclerView.LayoutManager layoutManager = this.f72889.getLayoutManager();
            if (layoutManager != null) {
                int iMax = Math.max(0, ggi.m17898(this.f72889));
                int iM17896 = ggi.m17896(this.f72889);
                for (int iMax2 = Math.max(0, ggi.m17894(this.f72889)); iMax2 <= iMax; iMax2++) {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(iMax2);
                    int i2 = cardDtoList.contains(getItem(iMax2)) ? iMax2 - iM17896 : -1;
                    if (i2 >= 0 && (exposureInfo = qr2.m45181().getExposureInfo(viewFindViewByPosition, i2)) != null && !exposureInfo.isEmpty()) {
                        arrayList.addAll(exposureInfo);
                    }
                }
                if (cp2.f5721) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    boolean z = Looper.myLooper() != Looper.getMainLooper();
                    if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                        LogUtility.d("nearme.cards", "ExposureUtil::getExposureInfo isInMainThread = " + z + " time cost = " + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                    }
                }
            }
        } catch (Exception e2) {
            if (cp2.f5721) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ࢻ, reason: contains not printable characters */
    private CardDto m79915(int position) {
        Object item = getItem(position);
        if (item instanceof CardDto) {
            return (CardDto) item;
        }
        return null;
    }

    /* JADX INFO: renamed from: ࢿ, reason: contains not printable characters */
    public static Map<ResourceDto, Map<String, String>> m79916(List<LocalDownloadInfo> downloadInfoList, String statPageKey) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!ListUtils.isNullOrEmpty(downloadInfoList)) {
            for (int i2 = 0; i2 < downloadInfoList.size(); i2++) {
                ResourceDto resourceDtoM79919 = m79919(downloadInfoList.get(i2));
                HashMap map = new HashMap();
                map.put("pos", String.valueOf(i2));
                linkedHashMap.put(resourceDtoM79919, n0g.m35062(statPageKey, ube.m54246(map).m54248(resourceDtoM79919).m54264()));
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: ࣃ, reason: contains not printable characters */
    private String m79917() {
        List<LocalDownloadInfo> listFilterBlackAppLocalDownloadInfo = ((e28) fy2.m16208(e28.class)).filterBlackAppLocalDownloadInfo(eh5.m12184(new s45()));
        boolean z = false;
        if (!ListUtils.isNullOrEmpty(listFilterBlackAppLocalDownloadInfo)) {
            Iterator<LocalDownloadInfo> it = listFilterBlackAppLocalDownloadInfo.iterator();
            boolean z2 = false;
            while (true) {
                if (!it.hasNext()) {
                    z = z2;
                    break;
                }
                LocalDownloadInfo next = it.next();
                if (!next.m77615()) {
                    if (!DownloadStatus.STARTED.equals(next.m77493()) && !DownloadStatus.PREPARE.equals(next.m77493()) && !DownloadStatus.INSTALLING.equals(next.m77493())) {
                        break;
                    }
                    z2 = true;
                }
            }
        }
        return this.f71636.getString(z ? com.heytap.market.string.common.R.string.all_download_pause : com.heytap.market.string.common.R.string.all_download_continue);
    }

    /* JADX INFO: renamed from: ࣆ, reason: contains not printable characters */
    private y97 m79918() {
        if (this.f71610 == null) {
            this.f71610 = new y97(this.f71636.getResources().getDimensionPixelSize(com.heytap.card.api.R.dimen.app_180px_icon_size));
        }
        return this.f71610;
    }

    /* JADX INFO: renamed from: ೲ, reason: contains not printable characters */
    public static ResourceDto m79919(LocalDownloadInfo info) {
        return z25.m66057(info);
    }

    /* JADX INFO: renamed from: ഄ, reason: contains not printable characters */
    public static ResourceDto m79920(w65 info) {
        ResourceDto resourceDto = new ResourceDto();
        if (info != null) {
            String strM58952 = info.m58952();
            resourceDto.setPkgName(strM58952);
            resourceDto.setVerCode(!TextUtils.isEmpty(strM58952) ? AppUtil.getAppVersionCode(AppUtil.getAppContext(), strM58952) : 0);
            if (!TextUtils.isEmpty(info.m58946())) {
                strM58952 = info.m58946();
            }
            resourceDto.setAppName(strM58952);
            resourceDto.setIconUrl("");
            resourceDto.setGifIconUrl("");
        }
        return resourceDto;
    }

    /* JADX INFO: renamed from: ഩ, reason: contains not printable characters */
    private void m79921() {
        x45 x45Var = new x45(i85.isFoldEnabled(), this.f71620);
        this.f71622 = x45Var;
        x45Var.mo26123(new jh8.a() { // from class: a.a.a.e85
            @Override // a.a.a.jh8.a
            /* JADX INFO: renamed from: Ϳ, reason: contains not printable characters */
            public final void mo11248(boolean z, int i2, int i3) {
                this.f10439.m79927(z, i2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ഺ, reason: contains not printable characters */
    public boolean m79922(LocalDownloadInfo localDownloadInfo) {
        if (localDownloadInfo == null) {
            return false;
        }
        return localDownloadInfo.m77493() == DownloadStatus.FINISHED || localDownloadInfo.m77493() == DownloadStatus.INSTALLING || localDownloadInfo.m77551() > 99.0f;
    }

    /* JADX INFO: renamed from: ൎ, reason: contains not printable characters */
    private boolean m79923(LocalDownloadInfo info) {
        return this.f71625.contains(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ൕ, reason: contains not printable characters */
    public boolean m79924(int viewType) {
        return viewType == this.f71613;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ൖ, reason: contains not printable characters */
    public /* synthetic */ void m79925(View view) {
        m79931();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ൟ, reason: contains not printable characters */
    public /* synthetic */ void m79926(final View view, List list, LocalDownloadInfo localDownloadInfo) {
        float y;
        float y2;
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        arrayList.add(objectAnimatorOfFloat);
        if (list.size() > 1) {
            y = ((View) list.get(1)).getY();
            y2 = ((View) list.get(0)).getY();
        } else {
            y = view.getY();
            y2 = ((View) list.get(0)).getY();
        }
        float f2 = y - y2;
        Object tag = ((View) list.get(0)).getTag();
        if (tag instanceof e75) {
            e75 e75Var = (e75) tag;
            if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
                LogUtility.d(f71608, "doAnimal, first item is -> " + e75Var.m11139().m77554());
            }
        }
        final float y3 = (((View) list.get(0)).getY() - view.getY()) - 60.0f;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: a.a.a.c85
            @Override // java.lang.Runnable
            public final void run() {
                DownloadManagerAdapter.m79857(view, y3);
            }
        }, 100L);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((View) it.next(), "translationY", 0.0f, f2);
            objectAnimatorOfFloat2.setDuration(500L);
            objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
            arrayList.add(objectAnimatorOfFloat2);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "translationY", y3, y3 + 60.0f);
        objectAnimatorOfFloat4.setDuration(383L);
        objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        objectAnimatorOfFloat3.setDuration(217L);
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        animatorSet.play(objectAnimatorOfFloat4).after(133L);
        animatorSet.play(objectAnimatorOfFloat3).after(133L);
        animatorSet.addListener(new a(list, view, localDownloadInfo));
        this.f71647 = true;
        this.f71648 = System.currentTimeMillis();
        View viewFindViewById = view.findViewById(R.id.cancel);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ຆ, reason: contains not printable characters */
    public /* synthetic */ void m79927(boolean z, int i2, int i3) {
        int size = this.f71634.size();
        this.f71653.clear();
        m79941();
        int size2 = this.f71634.size();
        int iM6997 = this.f71635.m6997() + (!this.f71625.isEmpty() ? 1 : 0);
        int i4 = size2 - size;
        if (i4 > 0) {
            notifyItemRangeInserted(iM6997 + 2, i4);
        } else if (i4 < 0) {
            notifyItemRangeRemoved(iM6997 + 2, -i4);
        }
        notifyItemRangeChanged(iM6997, Math.min(size, size2) - iM6997);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ຉ, reason: contains not printable characters */
    public /* synthetic */ void m79928(View view) {
        hcd.m20293();
        m79941();
        notifyDataSetChanged();
        m79940();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ຌ, reason: contains not printable characters */
    public /* synthetic */ void m79929(View view) {
        m79939();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ຎ, reason: contains not printable characters */
    public /* synthetic */ void m79930(View view) {
        m79939();
    }

    /* JADX INFO: renamed from: ຑ, reason: contains not printable characters */
    private void m79931() {
        COUIRotateView cOUIRotateView;
        this.f71622.mo26126();
        TextView textView = this.f71623;
        if (textView == null || (cOUIRotateView = this.f71624) == null) {
            return;
        }
        igf.m23255(textView, cOUIRotateView, new Runnable() { // from class: a.a.a.y75
            @Override // java.lang.Runnable
            public final void run() {
                this.f57004.m79942();
            }
        });
    }

    /* JADX INFO: renamed from: ຒ, reason: contains not printable characters */
    private void m79932() {
        if (this.f71629.size() <= this.f71619) {
            this.f71640 = false;
        }
        this.f71628.clear();
        if (this.f71640) {
            this.f71628.addAll(this.f71629);
            return;
        }
        List<w65> list = this.f71628;
        List<w65> list2 = this.f71629;
        list.addAll(list2.subList(0, Math.min(list2.size(), this.f71619)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ຨ, reason: contains not printable characters */
    public void m79933(List<LocalDownloadInfo> downloadList, List<LocalDownloadInfo> installedList) {
        this.f71631 = false;
        this.f71629.clear();
        this.f71628.clear();
        if (downloadList != null) {
            this.f71625.clear();
            this.f71625.addAll(downloadList);
            this.f71622.mo26125(this.f71625);
        }
        if (installedList != null) {
            if (installedList.size() <= this.f71619) {
                this.f71640 = false;
            }
            this.f71627.clear();
            this.f71627.addAll(installedList);
            this.f71626.clear();
            if (this.f71640) {
                this.f71626.addAll(installedList);
            } else {
                this.f71626.addAll(installedList.subList(0, Math.min(installedList.size(), this.f71619)));
            }
        }
        this.f71653.clear();
        m79941();
        notifyDataSetChanged();
        m79938();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ຩ, reason: contains not printable characters */
    public void m79934(List<LocalDownloadInfo> downloadList, List<w65> installedCacheList) {
        if (downloadList != null) {
            this.f71625.clear();
            this.f71625.addAll(downloadList);
            this.f71622.mo26125(this.f71625);
        }
        if (installedCacheList != null) {
            if (installedCacheList.size() <= this.f71619) {
                this.f71640 = false;
            }
            this.f71629.clear();
            this.f71629.addAll(installedCacheList);
            m79932();
        }
        this.f71653.clear();
        m79941();
        notifyDataSetChanged();
        m79938();
    }

    /* JADX INFO: renamed from: ຬ, reason: contains not printable characters */
    private void m79935() {
        LocalDownloadInfo unfinishedIncfsTask = qz4.m45833().getUnfinishedIncfsTask();
        if (unfinishedIncfsTask == null || !unfinishedIncfsTask.m77616()) {
            return;
        }
        if (this.f71646 != null) {
            qz4.m45830().mo14330().mo47399(this.f71646);
        }
        this.f71646 = new e(unfinishedIncfsTask.m77554(), tg1.f46879, unfinishedIncfsTask);
        qz4.m45830().mo14330().mo47398(this.f71646);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ໞ, reason: contains not printable characters */
    public void m79936(LocalDownloadInfo localDownloadInfo) {
        if (localDownloadInfo == null || this.f71625.get(0) == localDownloadInfo || TextUtils.isEmpty(localDownloadInfo.m77554())) {
            return;
        }
        if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
            LogUtility.d(f71608, "take " + localDownloadInfo.m77554() + " LocalDownloadInfo, reset Data and refresh List");
        }
        this.f71625.remove(localDownloadInfo);
        this.f71625.add(0, localDownloadInfo);
        this.f71622.mo26125(this.f71625);
        m79941();
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ໟ, reason: contains not printable characters */
    public void m79937(List<View> itemViews) {
        Iterator<View> it = itemViews.iterator();
        while (it.hasNext()) {
            it.next().setTranslationY(0.0f);
        }
    }

    /* JADX INFO: renamed from: ྉ, reason: contains not printable characters */
    private void m79938() {
        if (TextUtils.isEmpty(this.f71656) || this.f71657) {
            return;
        }
        this.f72889.getViewTreeObserver().addOnDrawListener(new c(new Handler(Looper.getMainLooper())));
    }

    /* JADX INFO: renamed from: ྌ, reason: contains not printable characters */
    private void m79939() {
        c2g.m5754(e0g.f.f9285);
        this.f71640 = true;
        if (this.f71631) {
            this.f71628.clear();
            this.f71628.addAll(this.f71629);
        } else {
            this.f71626.clear();
            this.f71626.addAll(this.f71627);
        }
        m79941();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ဢ, reason: contains not printable characters */
    private void m79940() {
        Map<String, String> map = new HashMap<>();
        map.put("opt_obj", ezf.g0.f13703);
        if (!TextUtils.isEmpty(this.f71637)) {
            map = n0g.m35062(this.f71637, map);
        }
        pzf.m43065().m43076("10005", "5197", map);
    }

    /* JADX INFO: renamed from: ဨ, reason: contains not printable characters */
    private void m79941() {
        this.f71634.clear();
        int size = this.f71625.size();
        int size2 = (this.f71631 ? this.f71628 : this.f71626).size();
        boolean z = size > 0 || size2 > 0;
        if (aid.m1231().mo1233() && z && hcd.m20311()) {
            j jVar = new j();
            jVar.m79995(this.f71611);
            this.f71634.add(jVar);
        }
        if (size > 0) {
            j jVar2 = new j();
            jVar2.m79995(this.f71612);
            this.f71634.add(jVar2);
        }
        this.f71634.addAll(this.f71622.mo26124());
        if (this.f71622.mo26122()) {
            j jVar3 = new j();
            jVar3.m79995(this.f71618);
            this.f71634.add(jVar3);
        }
        if (size2 > 0) {
            j jVar4 = new j();
            jVar4.m79995(this.f71614);
            this.f71634.add(jVar4);
        }
        if (this.f71631) {
            this.f71634.addAll(this.f71628);
        } else {
            this.f71634.addAll(this.f71626);
        }
        this.f71634.addAll(this.f71632);
        this.f71634.addAll(this.f71633);
        m79935();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ၡ, reason: contains not printable characters */
    public void m79942() {
        if (this.f71623 == null) {
            return;
        }
        if (this.f71622.isExpanded()) {
            this.f71623.setText(this.f71636.getString(com.heytap.market.string.common.R.string.show_more_unexpand));
        } else {
            this.f71623.setText(this.f71636.getString(com.heytap.market.string.common.R.string.main_update_more_all, Integer.valueOf(this.f71622.mo26121())));
        }
    }

    /* JADX INFO: renamed from: ၦ, reason: contains not printable characters */
    private void m79943(BaseDetailDto baseDetailDto, LocalDownloadInfo localDownloadInfo) {
        localDownloadInfo.m77418(baseDetailDto.getDeepLinkInstallDesc());
        localDownloadInfo.m77414(baseDetailDto.getDeepLinkOpenDesc());
        localDownloadInfo.m77392(baseDetailDto.getDeepLinkOap());
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.adapter.AbstractRecyclerViewBaseAdapter
    public void addDataAndNotifyChanged(List<CardDto> cardDtoList) {
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.adapter.AbstractRecyclerViewBaseAdapter, a.a.a.gj8
    public void addHeaderView(@Nullable View header) {
        if (header != null && !this.f71635.m7003(header)) {
            this.f71635.m6990(header);
            notifyItemInserted(this.f71635.m6997() - 1);
            return;
        }
        LogUtility.w(f71608, "repeat add header, pageId:" + n0g.m35053(this.f71654.m58023()) + ", context:" + this.f71636 + ", view:" + header + wag.f52993 + Log.getStackTraceString(new Throwable()));
    }

    protected List<CardDto> exeCardDtoRules(List<CardDto> partCardDtos) {
        if (this.f71655 == null) {
            for (CardDto cardDto : partCardDtos) {
                if (cardDto.getCardStyle().equals(CardStyleEnum.V1_CARD_STYLE.getCode()) || cardDto.getCardStyle().equals(CardStyleEnum.V2_CARD_STYLE.getCode())) {
                    Integer cardStyle = cardDto.getCardStyle();
                    this.f71655 = cardStyle;
                    this.f71654.m58028(cardStyle.intValue());
                    break;
                }
            }
        }
        return partCardDtos;
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.adapter.AbstractRecyclerViewBaseAdapter, a.a.a.gj8
    public View getHeaderView() {
        return this.f71635.m6998();
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.adapter.AbstractRecyclerViewBaseAdapter, a.a.a.gj8
    public List<View> getHeaderViewList() {
        return this.f71635.m6999();
    }

    public Object getItem(int position) {
        if (!this.f71635.m7006(position) && position < getItemCount()) {
            return this.f71634.get(position - this.f71635.m6997());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int iM6997 = this.f71635.m6997();
        CopyOnWriteArrayList<Object> copyOnWriteArrayList = this.f71634;
        return iM6997 + (copyOnWriteArrayList == null ? 0 : copyOnWriteArrayList.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int iM7000 = this.f71635.m7006(position) ? this.f71635.m7000(position) : 0;
        Object item = getItem(position);
        if (item instanceof LocalDownloadInfo) {
            return m79923((LocalDownloadInfo) item) ? this.f71613 : this.f71615;
        }
        if (item instanceof w65) {
            return this.f71616;
        }
        if (item instanceof j) {
            return ((j) item).m79994();
        }
        return item instanceof CardDto ? ((CardDto) item).getCode() : iM7000;
    }

    @Override // a.a.a.vs8
    public List<Long> getPageExposured() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f71632);
        arrayList.addAll(this.f71633);
        return this.f71645.m10689(arrayList);
    }

    public void onDestroy() {
        CdoRecyclerView cdoRecyclerView = this.f72889;
        if (cdoRecyclerView != null) {
            cdoRecyclerView.clearOnScrollListeners();
        }
        m81767();
        this.f71653.clear();
        y97 y97Var = this.f71610;
        if (y97Var != null) {
            y97Var.m63902();
        }
    }

    @Override // android.widget.AbsListView.RecyclerListener
    public void onMovedToScrapHeap(View view) {
        Object tag = view.getTag(com.heytap.card.api.R.id.tag_card);
        if (!(tag instanceof r38) || System.currentTimeMillis() - this.f71652 <= 800) {
            return;
        }
        ((r38) tag).onViewDetachedFromWindow(view);
    }

    public void onResume() {
        l48.f27723.m30356().pauseOrResumeVisibleCards((RecyclerView) this.f72889, true, -1);
        this.f71652 = System.currentTimeMillis();
    }

    @Override // com.heytap.market.appmanage.core.upgrade.upgrademgr.recyclerview.adapter.AbstractRecyclerViewBaseAdapter, a.a.a.gj8
    public void removeHeaderView(View v) {
        int iM7008 = this.f71635.m7008(v);
        if (iM7008 >= 0) {
            notifyItemRemoved(iM7008);
        }
    }

    @Override // a.a.a.ea8
    /* JADX INFO: renamed from: ԫ */
    public int mo11361() {
        return this.f71631 ? this.f71629.size() : this.f71630;
    }

    /* JADX INFO: renamed from: ࢱ, reason: contains not printable characters */
    public boolean m79944(String action, String packageName, @Nullable w65 prebuiltRow) {
        if (!this.f71631 || TextUtils.isEmpty(action) || TextUtils.isEmpty(packageName) || !d75.m8622(this.f71629, this.f71636, action, packageName, prebuiltRow)) {
            return false;
        }
        synchronized (this) {
            m79932();
            this.f71653.clear();
            m79941();
            notifyDataSetChanged();
            m79938();
        }
        return true;
    }

    @MainThread
    /* JADX INFO: renamed from: ࢲ, reason: contains not printable characters */
    public void m79945(String packageName) {
        if (!this.f71631 || TextUtils.isEmpty(packageName)) {
            return;
        }
        d75.m8630(this.f71629, packageName);
        m79932();
        this.f71653.clear();
        m79941();
        notifyDataSetChanged();
        m79938();
        i iVar = this.f71609;
        if (iVar != null) {
            iVar.mo43809(packageName);
        }
    }

    /* JADX INFO: renamed from: ࢶ, reason: contains not printable characters */
    protected z45 m79946() {
        return new z45(this.f71636, this.f71620, this.f71637);
    }

    /* JADX INFO: renamed from: ࢸ, reason: contains not printable characters */
    public List<LocalDownloadInfo> m79947() {
        ArrayList arrayList = new ArrayList();
        s45 s45Var = new s45();
        for (LocalDownloadInfo localDownloadInfo : this.f71625) {
            if (!localDownloadInfo.m77615() && s45Var.accept(localDownloadInfo)) {
                arrayList.add(localDownloadInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ࢼ, reason: contains not printable characters */
    public List<LocalDownloadInfo> m79948() {
        return this.f71625;
    }

    /* JADX INFO: renamed from: ࢾ, reason: contains not printable characters */
    public r15 m79949() {
        return this.f71644;
    }

    /* JADX INFO: renamed from: ࣀ, reason: contains not printable characters */
    public Map<ResourceDto, Map<String, String>> m79950() {
        List<LocalDownloadInfo> listM79947 = m79947();
        Collections.sort(listM79947, eh5.f11123);
        return m79916(listM79947, this.f71637);
    }

    /* JADX INFO: renamed from: ࣄ, reason: contains not printable characters */
    public List<ma6> m79951() {
        return m79914(this.f71632);
    }

    /* JADX INFO: renamed from: ࣅ, reason: contains not printable characters */
    public List<ma6> m79952() {
        return m79914(this.f71633);
    }

    /* JADX INFO: renamed from: ৼ, reason: contains not printable characters */
    public List<ma6> m79953() {
        LocalDownloadInfo localDownloadInfo;
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        if (!this.f71631 && !this.f71626.isEmpty()) {
            boolean zIsNewSortEnabled = y15.isNewSortEnabled();
            try {
                if (this.f72889.getLayoutManager() != null) {
                    int iMax = Math.max(0, ggi.m17898(this.f72889));
                    for (int iMax2 = Math.max(0, ggi.m17894(this.f72889)); iMax2 <= iMax; iMax2++) {
                        Object item = getItem(iMax2);
                        if ((item instanceof LocalDownloadInfo) && (iIndexOf = this.f71626.indexOf((localDownloadInfo = (LocalDownloadInfo) item))) >= 0) {
                            ResourceDto resourceDtoM80393 = zIsNewSortEnabled ? InstalledAppDataUtil.m80393(localDownloadInfo) : m79919(localDownloadInfo);
                            this.f71621.m26566(localDownloadInfo, resourceDtoM80393);
                            if (zIsNewSortEnabled) {
                                ma6 ma6Var = new ma6(0, 0, iIndexOf);
                                ma6Var.f30295 = Collections.singletonList(new ma6.a(resourceDtoM80393, 0));
                                arrayList.add(ma6Var);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                if (cp2.f5721) {
                    LogUtility.w(f71608, "getInstalledExposureInfos error: " + e2.getMessage());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ೱ, reason: contains not printable characters */
    public int m79954() {
        return (this.f71631 ? this.f71629 : this.f71627).size();
    }

    /* JADX INFO: renamed from: ൔ, reason: contains not printable characters */
    public boolean m79955() {
        return this.f71625.isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ຏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull RecyclerViewViewHolder holder, int position) {
        boolean z = false;
        int itemViewType = holder.getItemViewType();
        if (AppUtil.isDebuggable(AppUtil.getAppContext())) {
            LogUtility.d(f71608, "onBindViewHolder: position = " + position + ", viewType = " + itemViewType);
        }
        if (this.f71635.m7005(position)) {
            return;
        }
        if (itemViewType == this.f71611) {
            View viewFindViewById = holder.itemView.findViewById(R.id.exp_download_security_banner_close);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: a.a.a.z75
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f59855.m79928(view);
                    }
                });
                return;
            }
            return;
        }
        if (itemViewType == this.f71612 || itemViewType == this.f71614) {
            if (holder.m81717() instanceof z45) {
                boolean z2 = holder.getItemViewType() == this.f71612;
                String string = z2 ? this.f71636.getString(com.heytap.market.string.common.R.string.label_downloading_count, Integer.valueOf(this.f71625.size())) : this.f71636.getString(com.heytap.market.string.common.R.string.client_label_installed_count_text, Integer.valueOf(mo11361()));
                String string2 = z2 ? this.f71636.getString(com.heytap.market.string.common.R.string.all_download_pause) : null;
                z45 z45Var = (z45) holder.m81717();
                z45Var.m66232(string, string2, position > 0);
                z45Var.m66230(z2);
                if (!z2) {
                    z45Var.m66231(this.f71637);
                    return;
                }
                TextView textView = z45Var.f59562;
                this.f71641 = textView;
                textView.setText(m79917());
                return;
            }
            return;
        }
        if (m79924(itemViewType) || itemViewType == this.f71615) {
            if (holder.m81717() instanceof e75) {
                LocalDownloadInfo localDownloadInfo = (LocalDownloadInfo) getItem(position);
                if (m79924(itemViewType)) {
                    this.f71653.put(localDownloadInfo.m77554(), Integer.valueOf(position));
                }
                e75 e75Var = (e75) holder.m81717();
                if (m79924(itemViewType) && localDownloadInfo.m77476() == 1) {
                    z = true;
                }
                e75Var.m11143(z);
                e75Var.m11144(localDownloadInfo, itemViewType, position);
                return;
            }
            return;
        }
        if (itemViewType == this.f71616) {
            if (holder.m81717() instanceof b75) {
                ((b75) holder.m81717()).m3281((w65) getItem(position), itemViewType, position);
            }
        } else if (itemViewType == this.f71617) {
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: a.a.a.a85
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f395.m79929(view);
                }
            });
            holder.itemView.findViewById(R.id.content_area).setOnClickListener(new View.OnClickListener() { // from class: a.a.a.b85
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f2495.m79930(view);
                }
            });
        } else if (itemViewType == this.f71618) {
            m79911(holder);
        } else if (this.f71632.contains(m79915(position))) {
            qr2.m45185().bindData(holder.itemView, this.f71650, m79915(position), m79915(position - 1), m79915(position + 1), this.f71632.indexOf(m79915(position)), null);
        } else {
            qr2.m45185().bindData(holder.itemView, this.f71649, m79915(position), m79915(position - 1), m79915(position + 1), this.f71632.size() + this.f71633.indexOf(m79915(position)), null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: ຐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public RecyclerViewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View viewByViewType;
        View viewM7001 = this.f71635.m7001(viewType);
        if (viewM7001 != null) {
            return new RecyclerViewViewHolder(viewM7001, null);
        }
        if (viewType == this.f71611) {
            viewByViewType = LayoutInflater.from(this.f71636).inflate(R.layout.list_exp_download_security_banner, parent, false);
        } else {
            if (viewType == this.f71612 || viewType == this.f71614) {
                z45 z45VarM79946 = m79946();
                View viewM66229 = z45VarM79946.m66229(this.f71636);
                viewM66229.setTag(z45VarM79946);
                return new RecyclerViewViewHolder(viewM66229, null, z45VarM79946);
            }
            if (m79924(viewType) || viewType == this.f71615) {
                e75 e75Var = new e75(this.f71636, this.f71620);
                e75Var.m66295(this.f71658);
                View viewMo11134 = e75Var.mo11134();
                viewMo11134.setTag(e75Var);
                viewMo11134.setAlpha(1.0f);
                if (zhd.f60245.mo1232()) {
                    e75Var.m11142(ebh.m11644(this.f71636, 8.0f));
                }
                return new RecyclerViewViewHolder(viewMo11134, null, e75Var);
            }
            if (viewType == this.f71616) {
                b75 b75Var = new b75(this.f71636, this.f71620, m79918());
                b75Var.m3280(this.f71658);
                View viewM3278 = b75Var.m3278();
                viewM3278.setTag(b75Var);
                viewM3278.setAlpha(1.0f);
                return new RecyclerViewViewHolder(viewM3278, null, b75Var);
            }
            if (viewType == this.f71617) {
                viewByViewType = LayoutInflater.from(this.f71636).inflate(R.layout.list_show_more_footer, (ViewGroup) null);
            } else if (viewType == this.f71618) {
                viewByViewType = LayoutInflater.from(this.f71636).inflate(R.layout.update_manager_list_show_more_footer, parent, false);
                if (zhd.f60245.mo1232()) {
                    viewByViewType.setMinimumHeight(ebh.m11644(this.f71636, 40.0f));
                }
            } else {
                viewByViewType = qr2.m45185().getViewByViewType(this.f71636, viewType, this.f71654);
                if (viewByViewType != null) {
                    viewByViewType.setAlpha(1.0f);
                }
            }
        }
        return new RecyclerViewViewHolder(viewByViewType, null);
    }

    /* JADX INFO: renamed from: ຓ, reason: contains not printable characters */
    public void m79958() {
        m79941();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ຘ, reason: contains not printable characters */
    public void m79959(List<AppDetailDto> appDetailDtoList) {
        if (appDetailDtoList == null || appDetailDtoList.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < appDetailDtoList.size(); i2++) {
            if (appDetailDtoList.get(i2) != null || appDetailDtoList.get(i2).getBase() != null) {
                for (int i3 = 0; i3 < this.f71625.size(); i3++) {
                    if (this.f71625.get(i3).m77439() == appDetailDtoList.get(i2).getBase().getAppId()) {
                        m79943(appDetailDtoList.get(i2).getBase(), this.f71625.get(i3));
                        break;
                    }
                }
                if (!this.f71631) {
                    for (int i4 = 0; i4 < this.f71627.size(); i4++) {
                        if (this.f71627.get(i4).m77439() == appDetailDtoList.get(i2).getBase().getAppId()) {
                            m79943(appDetailDtoList.get(i2).getBase(), this.f71627.get(i4));
                            break;
                        }
                    }
                    for (int i5 = 0; i5 < this.f71626.size(); i5++) {
                        if (this.f71626.get(i5).m77439() == appDetailDtoList.get(i2).getBase().getAppId()) {
                            m79943(appDetailDtoList.get(i2).getBase(), this.f71626.get(i5));
                            break;
                        }
                    }
                }
            }
        }
        m79941();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ຠ, reason: contains not printable characters */
    public void m79960() {
        TextView textView = this.f71641;
        if (textView != null) {
            textView.setText(m79917());
        }
    }

    /* JADX INFO: renamed from: ྈ, reason: contains not printable characters */
    public void m79961(i listener) {
        this.f71609 = listener;
    }

    /* JADX INFO: renamed from: ၚ, reason: contains not printable characters */
    public void m79962(List<LocalDownloadInfo> downloadList, List<LocalDownloadInfo> installedList) {
        m79963(downloadList, installedList, installedList == null ? 0 : installedList.size());
    }

    /* JADX INFO: renamed from: ၛ, reason: contains not printable characters */
    public void m79963(List<LocalDownloadInfo> downloadList, List<LocalDownloadInfo> installedList, int installedSectionItemTotalCount) {
        Integer num;
        View childAt;
        this.f71630 = Math.max(0, installedSectionItemTotalCount);
        if (downloadList.isEmpty()) {
            m81767();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        for (String str : this.f72890.keySet()) {
            if (m79912(downloadList, str) && (num = this.f72890.get(str)) != null) {
                int iIntValue = num.intValue() + ggi.m17896(this.f72889);
                int iMax = Math.max(0, ggi.m17894(this.f72889));
                int iMax2 = Math.max(0, ggi.m17898(this.f72889));
                if (iIntValue >= iMax && iIntValue <= iMax2 && (childAt = this.f72889.getChildAt(iIntValue - iMax)) != null) {
                    RecyclerView.ViewHolder childViewHolder = this.f72889.getChildViewHolder(childAt);
                    if (childViewHolder != null) {
                        childViewHolder.setIsRecyclable(false);
                    }
                    animatorSet.playTogether(bw.m5270(childAt), bw.m5274(childAt));
                }
            }
        }
        animatorSet.addListener(new d(downloadList, installedList));
        animatorSet.start();
    }

    /* JADX INFO: renamed from: ၜ, reason: contains not printable characters */
    public void m79964(List<LocalDownloadInfo> downloadList, List<w65> installedCacheList) {
        Integer num;
        View childAt;
        if (downloadList.isEmpty()) {
            m81767();
        }
        this.f71631 = true;
        this.f71627.clear();
        this.f71626.clear();
        AnimatorSet animatorSet = new AnimatorSet();
        for (String str : this.f72890.keySet()) {
            if (m79912(downloadList, str) && (num = this.f72890.get(str)) != null) {
                int iIntValue = num.intValue() + ggi.m17896(this.f72889);
                int iMax = Math.max(0, ggi.m17894(this.f72889));
                int iMax2 = Math.max(0, ggi.m17898(this.f72889));
                if (iIntValue >= iMax && iIntValue <= iMax2 && (childAt = this.f72889.getChildAt(iIntValue - iMax)) != null) {
                    RecyclerView.ViewHolder childViewHolder = this.f72889.getChildViewHolder(childAt);
                    if (childViewHolder != null) {
                        childViewHolder.setIsRecyclable(false);
                    }
                    animatorSet.playTogether(bw.m5270(childAt), bw.m5274(childAt));
                }
            }
        }
        animatorSet.addListener(new b(downloadList, installedCacheList));
        animatorSet.start();
    }

    /* JADX INFO: renamed from: ၝ, reason: contains not printable characters */
    public void m79965(List<CardDto> result) {
        List<CardDto> listProcessData = qr2.m45180().processData(result, 0, this.f71650, this.f71636);
        this.f71632.clear();
        if (listProcessData != null) {
            this.f71632.addAll(exeCardDtoRules(listProcessData));
        }
        m79941();
        notifyDataSetChanged();
        if (this.f71651 == null) {
            this.f71651 = lv8.f29283.m32368().createDetailBackRecommendDataManager(this.f71637);
        }
        this.f71651.mo35580();
        this.f71651.mo35579(exeCardDtoRules(listProcessData));
    }

    /* JADX INFO: renamed from: ၥ, reason: contains not printable characters */
    public void m79966(List<CardDto> result) {
        List<CardDto> listProcessData = qr2.m45180().processData(result, 0, this.f71649, this.f71636);
        this.f71633.clear();
        if (listProcessData != null) {
            this.f71633.addAll(exeCardDtoRules(listProcessData));
        }
        m79941();
        notifyDataSetChanged();
    }
}
