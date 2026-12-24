package com.tencent.mobileqq.emosm;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.tencent.biz.qui.quicheckbox.QUICheckBox;
import com.tencent.common.app.business.BaseQQAppInterface;
import com.tencent.common.config.AppSetting;
import com.tencent.image.URLDrawable;
import com.tencent.image.URLImageView;
import com.tencent.mobileqq.EmotionUtils;
import com.tencent.mobileqq.R;
import com.tencent.mobileqq.activity.api.IUnitedConfig;
import com.tencent.mobileqq.app.FavEmoRoamingHandler;
import com.tencent.mobileqq.app.QIphoneTitleBarActivity;
import com.tencent.mobileqq.data.CustomEmotionData;
import com.tencent.mobileqq.emosm.api.IFavroamingDBManagerService;
import com.tencent.mobileqq.emosm.api.IFavroamingManagerService;
import com.tencent.mobileqq.emosm.cameraemotionroaming.CameraEmoAllSend;
import com.tencent.mobileqq.emosm.favroaming.FavEmoConstant;
import com.tencent.mobileqq.emoticonview.EmoticonInfo;
import com.tencent.mobileqq.emoticonview.FavoriteEmoticonInfo;
import com.tencent.mobileqq.emoticonview.IFavoriteEmoticonInfo;
import com.tencent.mobileqq.emoticonview.PicEmoticonInfo;
import com.tencent.mobileqq.emoticonview.api.IEmosmService;
import com.tencent.mobileqq.emoticonview.report.EmotionFavoritePageReportUtil;
import com.tencent.mobileqq.qqpermission.QQPermission;
import com.tencent.mobileqq.qqpermission.QQPermissionConstants;
import com.tencent.mobileqq.qqpermission.QQPermissionFactory;
import com.tencent.mobileqq.qqpermission.business.BusinessConfig;
import com.tencent.mobileqq.qroute.QRoute;
import com.tencent.mobileqq.statistics.ReportController;
import com.tencent.mobileqq.utils.NetworkUtil;
import com.tencent.mobileqq.utils.ViewUtils;
import com.tencent.mobileqq.vas.VasH5PayUtil;
import com.tencent.mobileqq.vas.theme.api.ThemeUtil;
import com.tencent.mobileqq.vas.util.VasUtil;
import com.tencent.mobileqq.webview.swift.injector.IReport;
import com.tencent.mobileqq.widget.QQToast;
import com.tencent.qphone.base.util.BaseApplication;
import com.tencent.qphone.base.util.QLog;
import com.tencent.qqlive.module.videoreport.collect.EventCollector;
import com.tencent.util.QQToastUtil;
import com.tencent.util.WeakReferenceHandler;
import com.tencent.widget.AbsListView;
import com.tencent.widget.ActionSheet;
import com.tencent.widget.ActionSheetHelper;
import com.tencent.widget.AdapterView;
import com.tencent.widget.GestureSelectGridView;
import com.tencent.widget.GridView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes33.dex */
public class o extends BaseAdapter implements View.OnClickListener, AdapterView.OnItemClickListener, GestureSelectGridView.OnSelectListener, Handler.Callback {
    LayoutInflater A;
    float B;
    TextView C;
    TextView D;
    TextView E;
    TextView F;
    QIphoneTitleBarActivity G;
    private BaseQQAppInterface H;
    protected BaseEmosmStrategy I;
    protected boolean K;
    private int L;
    private final e P;
    private final e Q;
    private EmotionFavoritePageReportUtil R;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f232314d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    LinearLayout f232319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Button f232320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f232321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    GestureSelectGridView f232322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f232323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ImageView f232324r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ImageView f232325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f232326t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    RelativeLayout f232327u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    RelativeLayout f232328v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f232329w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f232330x;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f232315e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f232316f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f232317h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f232318i = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    List<EmoticonInfo> f232331y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    List<EmoticonInfo> f232332z = null;
    private volatile int M = 0;
    private volatile d N = null;
    private Handler J = new WeakReferenceHandler(Looper.getMainLooper(), this);

    /* JADX INFO: compiled from: P */
    class a implements z.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.tencent.mobileqq.multimsg.save.a f232333a;

        a(com.tencent.mobileqq.multimsg.save.a aVar) {
            this.f232333a = aVar;
        }
    }

    /* JADX INFO: compiled from: P */
    class b implements CustomEmotionRoamingDBManagerBase.a {
        b() {
        }

        @Override // com.tencent.mobileqq.emosm.CustomEmotionRoamingDBManagerBase.a
        public void callbackInMainThread(List<EmoticonInfo> list) {
            if (list == null) {
                list = new ArrayList<>();
            }
            o oVar = o.this;
            if (oVar.J != null) {
                oVar.J.obtainMessage(206, list).sendToTarget();
            }
        }
    }

    /* JADX INFO: compiled from: P */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public URLImageView f232336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public QUICheckBox f232337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public View f232338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f232339d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f232340e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ImageView f232341f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public FrameLayout f232342g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView f232343h;
    }

    /* JADX INFO: compiled from: P */
    public interface d {
        void onEditModeChanged(boolean z16);
    }

    /* JADX INFO: compiled from: P */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final Activity f232344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private final String[] f232345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private QQPermission f232346c;

        /* JADX INFO: compiled from: P */
        class a extends QQPermission.BasePermissionsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f232347a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f232348b;

            a(e eVar, Runnable runnable, Runnable runnable2) {
                this.f232347a = runnable;
                this.f232348b = runnable2;
            }

            @Override // com.tencent.mobileqq.qqpermission.QQPermission.BasePermissionsListener
            public void onAllGranted() {
                super.onAllGranted();
                Runnable runnable = this.f232347a;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // com.tencent.mobileqq.qqpermission.QQPermission.BasePermissionsListener
            public void onDenied(List<String> list, List<Integer> list2) {
                super.onDenied(list, list2);
                Runnable runnable = this.f232348b;
                if (runnable != null) {
                    runnable.run();
                }
            }

            @Override // com.tencent.mobileqq.qqpermission.QQPermission.BasePermissionsListener
            public void onPartialMediaPermissionGranted(List<String> list, List<Integer> list2) {
                super.onPartialMediaPermissionGranted(list, list2);
                Runnable runnable = this.f232347a;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }

        public e(@NonNull Activity activity, @NonNull String[] strArr) {
            this.f232344a = activity;
            this.f232345b = strArr;
        }

        @Nullable
        public QQPermission a() {
            if (this.f232346c == null) {
                this.f232346c = QQPermissionFactory.getQQPermission(this.f232344a, new BusinessConfig(QQPermissionConstants.Business.ID.QQ_EMOTICON, QQPermissionConstants.Business.SCENE.EMOTICON_FAV_COLLECTION));
            }
            return this.f232346c;
        }

        public boolean b() {
            QQPermission qQPermissionA = a();
            if (qQPermissionA == null) {
                QLog.w("FavEmosmViewPage", 1, "hasGranted, permission is null");
                return true;
            }
            for (String str : this.f232345b) {
                if (qQPermissionA.hasPermission(str) != 0) {
                    return false;
                }
            }
            return true;
        }

        public void c(Runnable runnable, Runnable runnable2) {
            QQPermission qQPermissionA = a();
            if (qQPermissionA != null) {
                qQPermissionA.requestPermissions(this.f232345b, 2, new a(this, runnable, runnable2));
            } else {
                QLog.w("FavEmosmViewPage", 1, "requestPermission, permission is null");
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    public o(BaseQQAppInterface baseQQAppInterface, QIphoneTitleBarActivity qIphoneTitleBarActivity) {
        this.H = baseQQAppInterface;
        this.G = qIphoneTitleBarActivity;
        this.A = qIphoneTitleBarActivity.getLayoutInflater();
        this.B = qIphoneTitleBarActivity.getApplicationContext().getResources().getDisplayMetrics().density;
        this.L = EmotionUtils.a(88.0f, qIphoneTitleBarActivity.getResources());
        this.P = new e(qIphoneTitleBarActivity, new String[]{QQPermissionConstants.Permission.WRITE_EXTERNAL_STORAGE});
        this.Q = new e(qIphoneTitleBarActivity, new String[]{QQPermissionConstants.Permission.READ_EXTERNAL_STORAGE, QQPermissionConstants.Permission.WRITE_EXTERNAL_STORAGE});
        this.R = new EmotionFavoritePageReportUtil(this.G);
    }

    private void A(int i16) {
        if (this.M != 0) {
            if (this.M == 1) {
                this.G.setTitle(String.format(this.G.getString(R.string.awq), Integer.valueOf(i16)));
                return;
            }
            return;
        }
        int i17 = VasUtil.getSignedService(this.H).getVipStatus().isSVip() ? 1000 : 500;
        int count = getCount() - 1;
        String str = "我收藏的表情 (" + count + "/" + i17 + ")";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (count > i17) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), str.indexOf(String.valueOf(count)), str.indexOf(String.valueOf(count)) + String.valueOf(count).length(), 33);
        }
        this.G.setTitle(spannableStringBuilder);
        if (((IUnitedConfig) QRoute.api(IUnitedConfig.class)).isSwitchOn("emotion_fav_adjust_title_layout_8983_113692994", Boolean.TRUE).booleanValue()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.G.centerView.getLayoutParams();
            marginLayoutParams.leftMargin = ViewUtils.dip2px(80.0f);
            marginLayoutParams.rightMargin = ViewUtils.dip2px(80.0f);
            this.G.centerView.setLayoutParams(marginLayoutParams);
        }
    }

    public static void a(o oVar) {
        oVar.getClass();
        ((IEmosmService) QRoute.api(IEmosmService.class)).enterNewPhotoList(oVar.G);
        ReportController.j(oVar.H, "CliOper", "", "", "0X800A6D6", "0X800A6D6", 0, 0, "", "", "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        List<EmoticonInfo> list = this.f232332z;
        if (list == null) {
            return;
        }
        Iterator<EmoticonInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().isChecked = false;
        }
        notifyDataSetChanged();
        x();
        B();
    }

    private List<EmoticonInfo> g(List<EmoticonInfo> list) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<EmoticonInfo> list2 = this.f232332z;
        if (list2 != null) {
            for (EmoticonInfo emoticonInfo : list2) {
                if (emoticonInfo.isChecked) {
                    concurrentHashMap.put(Integer.valueOf(emoticonInfo.emoId), Boolean.TRUE);
                }
            }
        }
        if (list != null && list.size() > 0 && concurrentHashMap.size() > 0) {
            for (EmoticonInfo emoticonInfo2 : list) {
                if (concurrentHashMap.containsKey(Integer.valueOf(emoticonInfo2.emoId))) {
                    emoticonInfo2.isChecked = true;
                }
            }
        }
        return list;
    }

    private int k() {
        List<EmoticonInfo> list = this.f232332z;
        int i16 = 0;
        if (list == null) {
            return 0;
        }
        Iterator<EmoticonInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isChecked) {
                i16++;
            }
        }
        return i16;
    }

    private boolean m(EmoticonInfo emoticonInfo) {
        if (emoticonInfo instanceof FavoriteEmoticonInfo) {
            FavoriteEmoticonInfo favoriteEmoticonInfo = (FavoriteEmoticonInfo) emoticonInfo;
            return !TextUtils.isEmpty(favoriteEmoticonInfo.roamingType) && favoriteEmoticonInfo.roamingType.equals("failed");
        }
        if (!(emoticonInfo instanceof PicEmoticonInfo)) {
            return false;
        }
        PicEmoticonInfo picEmoticonInfo = (PicEmoticonInfo) emoticonInfo;
        return !TextUtils.isEmpty(picEmoticonInfo.roamingType) && picEmoticonInfo.roamingType.equals("failed");
    }

    private void u(c cVar) {
        cVar.f232338c.setVisibility(8);
        cVar.f232339d.setVisibility(0);
        cVar.f232340e.setVisibility(0);
        cVar.f232341f.setVisibility(8);
        cVar.f232336a.setVisibility(0);
        if (this.M == 1) {
            cVar.f232337b.setVisibility(0);
        } else {
            cVar.f232337b.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(c cVar) {
        cVar.f232338c.setVisibility(8);
        cVar.f232339d.setVisibility(0);
        cVar.f232340e.setVisibility(8);
        cVar.f232336a.setVisibility(0);
        Animatable animatable = (Animatable) BaseApplication.getContext().getResources().getDrawable(R.drawable.f176709jt);
        cVar.f232341f.setImageDrawable((Drawable) animatable);
        animatable.start();
        cVar.f232341f.setVisibility(0);
        if (this.M == 1) {
            cVar.f232337b.setVisibility(0);
        } else {
            cVar.f232337b.setVisibility(8);
        }
    }

    private void w(c cVar) {
        URLImageView uRLImageView = cVar.f232336a;
        if (uRLImageView != null) {
            Object tag = uRLImageView.getTag(R.id.kxb);
            if (tag instanceof IFavoriteEmoticonInfo) {
                if (((IFavoriteEmoticonInfo) tag).isChecked()) {
                    cVar.f232338c.setVisibility(0);
                } else {
                    cVar.f232338c.setVisibility(8);
                }
            }
        }
        cVar.f232339d.setVisibility(8);
        cVar.f232340e.setVisibility(8);
        cVar.f232341f.setVisibility(8);
        cVar.f232336a.setVisibility(0);
        if (this.M == 1) {
            cVar.f232337b.setVisibility(0);
        } else {
            cVar.f232337b.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(URLImageView uRLImageView, c cVar) {
        if (uRLImageView.getDrawable() instanceof URLDrawable) {
            URLDrawable uRLDrawable = (URLDrawable) uRLImageView.getDrawable();
            if (uRLDrawable.getStatus() == 0) {
                v(cVar);
            } else if (uRLDrawable.getStatus() == 2 || uRLDrawable.getStatus() == 3) {
                u(cVar);
            } else {
                w(cVar);
            }
        }
    }

    protected void B() {
        int count = getCount();
        BaseEmosmStrategy baseEmosmStrategy = this.I;
        baseEmosmStrategy.getClass();
        if (!(!((baseEmosmStrategy instanceof FavRoamingStrategy) ^ true) && !VasUtil.getSignedService(this.H).getVipStatus().isSVip() && count <= FavEmoConstant.FAV_LOCAL_MAX_COUNT_SVIP && count >= FavEmoConstant.FAV_LOCAL_COUNT_SHOW_SVIP && this.M == 0)) {
            this.f232327u.setVisibility(8);
            return;
        }
        int count2 = getCount() - 1;
        String string = this.G.getString(count2 > 500 ? R.string.y4j : R.string.y4i);
        this.E.setText(this.G.getString(count2 > 500 ? R.string.y4k : R.string.m7s));
        this.F.setText(string);
        this.f232327u.setVisibility(0);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<EmoticonInfo> list = this.f232332z;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f232332z.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        c cVar;
        if (view == null) {
            view = this.A.inflate(R.layout.g6s, (ViewGroup) null);
            view.setLayoutParams(new AbsListView.LayoutParams(this.f232329w, this.f232330x));
            cVar = new c();
            cVar.f232336a = (URLImageView) view.findViewById(R.id.buq);
            ImageView imageView = (ImageView) view.findViewById(R.id.f180657q54);
            cVar.f232343h = imageView;
            imageView.setColorFilter(view.getContext().getColor(R.color.qui_common_icon_secondary));
            cVar.f232337b = (QUICheckBox) view.findViewById(R.id.bur);
            cVar.f232338c = view.findViewById(R.id.bup);
            cVar.f232339d = view.findViewById(R.id.f180658lg1);
            cVar.f232340e = view.findViewById(R.id.f180659lg2);
            cVar.f232341f = (ImageView) view.findViewById(R.id.f180660lg3);
            cVar.f232342g = (FrameLayout) view.findViewById(R.id.q55);
            view.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
        }
        EmoticonInfo emoticonInfo = this.f232332z.get(i16);
        if (emoticonInfo != cVar.f232336a.getTag(R.id.kxb)) {
            if (emoticonInfo.operateType == 1) {
                cVar.f232343h.setVisibility(0);
                cVar.f232336a.setVisibility(8);
                cVar.f232336a.setImageResource(R.drawable.f176828hn1);
                if (AppSetting.f106225w) {
                    cVar.f232336a.setContentDescription(this.G.getString(R.string.in5));
                }
            } else {
                cVar.f232343h.setVisibility(8);
                cVar.f232336a.setVisibility(0);
                URLImageView uRLImageView = cVar.f232336a;
                Context applicationContext = this.G.getApplicationContext();
                float f16 = this.B;
                int i17 = this.L;
                uRLImageView.setImageDrawable(emoticonInfo.getZoomDrawable(applicationContext, f16, i17, i17));
                cVar.f232336a.setTag(R.id.xws, Long.valueOf(i16));
            }
            cVar.f232336a.setTag(R.id.kxb, emoticonInfo);
        }
        if (emoticonInfo instanceof IFavoriteEmoticonInfo) {
            IFavoriteEmoticonInfo iFavoriteEmoticonInfo = (IFavoriteEmoticonInfo) emoticonInfo;
            String roamingType = iFavoriteEmoticonInfo.getRoamingType();
            if (!TextUtils.isEmpty(roamingType)) {
                cVar.f232336a.setURLDrawableDownListener(null);
                if (roamingType.equals("needUpload")) {
                    v(cVar);
                } else if (roamingType.equals("failed")) {
                    u(cVar);
                } else {
                    w(cVar);
                    Context baseContext = this.G.getBaseContext();
                    int i18 = this.L;
                    if (emoticonInfo.getZoomDrawable(baseContext, 0.0f, i18, i18) instanceof URLDrawable) {
                        cVar.f232336a.setURLDrawableDownListener(new p(this, emoticonInfo, cVar));
                        y(cVar.f232336a, cVar);
                    }
                }
            } else if (QLog.isColorLevel()) {
                QLog.d("FavEmosmViewPage", 2, "updateViewStatus holder is null");
            }
            if (iFavoriteEmoticonInfo.isChecked()) {
                cVar.f232338c.setVisibility(0);
                cVar.f232337b.setChecked(true);
            } else {
                cVar.f232338c.setVisibility(8);
                cVar.f232337b.setChecked(false);
            }
            if (this.M == 1) {
                cVar.f232337b.setVisibility(0);
            } else {
                cVar.f232337b.setVisibility(8);
            }
            if (emoticonInfo.operateType != 1) {
                String strF = this.I.f(emoticonInfo);
                if (AppSetting.f106225w && !TextUtils.isEmpty(strF) && cVar.f232337b.getVisibility() == 0) {
                    if (iFavoriteEmoticonInfo.isChecked()) {
                        if (AppSetting.f106225w && !TextUtils.isEmpty(strF)) {
                            strF = strF + "," + this.H.getApp().getString(R.string._52n_res_0x7f124983);
                        }
                    } else if (AppSetting.f106225w && !TextUtils.isEmpty(strF)) {
                        strF = strF + "," + this.H.getApp().getString(R.string._548_res_0x7f1249bd);
                    }
                }
                cVar.f232336a.setContentDescription(strF);
            }
        }
        if (emoticonInfo.operateType == 1) {
            cVar.f232338c.setVisibility(8);
            cVar.f232337b.setVisibility(8);
            cVar.f232339d.setVisibility(8);
            cVar.f232340e.setVisibility(8);
            cVar.f232341f.setVisibility(8);
        }
        int iA = EmotionUtils.a(1.0f, this.G.getResources());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) cVar.f232342g.getLayoutParams();
        if (i16 % 4 == 3) {
            layoutParams.rightMargin = 0;
        } else {
            layoutParams.rightMargin = iA;
        }
        if (i16 < 4) {
            layoutParams.topMargin = iA;
        } else {
            layoutParams.topMargin = 0;
        }
        cVar.f232342g.setLayoutParams(layoutParams);
        this.I.getClass();
        EventCollector.getInstance().onListGetView(i16, view, viewGroup, 0L);
        return view;
    }

    protected void h() {
        if (this.M != 1) {
            if (this.M == 0) {
                this.M = 1;
                this.f232322p.setSelectMode(true);
                this.I.f231962c.set(false);
                this.f232319m.setVisibility(0);
                A(0);
                this.D.setText(R.string.m75);
                this.D.setContentDescription(this.G.getString(R.string.in6));
                this.f232327u.setVisibility(8);
                BaseEmosmStrategy baseEmosmStrategy = this.I;
                o oVar = baseEmosmStrategy.f231961b;
                if (oVar != null) {
                    List<EmoticonInfo> listE = baseEmosmStrategy.e(oVar.f232331y);
                    if (listE == null) {
                        listE = new ArrayList<>();
                    }
                    if (listE.size() > 0 && listE.get(0).operateType == 1) {
                        listE.remove(0);
                    }
                    o oVar2 = baseEmosmStrategy.f231961b;
                    oVar2.f232332z = listE;
                    oVar2.notifyDataSetChanged();
                }
                this.I.l();
                if (this.N != null) {
                    this.N.onEditModeChanged(true);
                }
                ReportController.j(this.H, IReport.TAG_898, "", "", "0X800B8BB", "0X800B8BB", 0, 0, "", "", "", "");
                ReportController.j(this.H, "CliOper", "", "", "ep_mall", "0X80057D3", 0, 0, "", "", "", "");
                this.R.reportEmojiManageClick();
                return;
            }
            return;
        }
        this.M = 0;
        this.I.f231962c.set(true);
        this.f232319m.setVisibility(8);
        this.f232328v.setVisibility(8);
        this.D.setText(R.string.inh);
        this.D.setContentDescription(this.G.getString(R.string.ini));
        Iterator<EmoticonInfo> it = this.f232332z.iterator();
        while (it.hasNext()) {
            it.next().isChecked = false;
        }
        BaseEmosmStrategy baseEmosmStrategy2 = this.I;
        o oVar3 = baseEmosmStrategy2.f231961b;
        if (oVar3 != null) {
            List<EmoticonInfo> arrayList = oVar3.f232331y;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (baseEmosmStrategy2 instanceof FavRoamingStrategy) {
                if (arrayList.size() <= 0) {
                    EmoticonInfo emoticonInfo = new EmoticonInfo();
                    emoticonInfo.operateType = 1;
                    arrayList.add(0, emoticonInfo);
                } else if (arrayList.get(0).operateType != 1) {
                    EmoticonInfo emoticonInfo2 = new EmoticonInfo();
                    emoticonInfo2.operateType = 1;
                    arrayList.add(0, emoticonInfo2);
                }
            }
            o oVar4 = baseEmosmStrategy2.f231961b;
            oVar4.f232332z = arrayList;
            oVar4.notifyDataSetChanged();
        }
        x();
        B();
        if (this.f232318i) {
            if (this.f232318i) {
                this.f232318i = false;
                ((FavEmoRoamingHandler) this.H.getBusinessHandler(FavEmoRoamingHandler.f221129e)).notifyUI(2, true, null);
            }
            r();
        }
        if (this.N != null) {
            this.N.onEditModeChanged(false);
        }
        ReportController.j(this.H, "CliOper", "", "", "ep_mall", "0X80057D5", 0, 0, "", "", "", "");
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Integer num;
        int iIntValue;
        EmoticonInfo emoticonInfo;
        int i16 = message.what;
        if (i16 == 207) {
            int iIntValue2 = ((Integer) message.obj).intValue();
            List<EmoticonInfo> list = this.f232332z;
            if (list == null || iIntValue2 >= list.size()) {
                emoticonInfo = null;
            } else {
                emoticonInfo = this.f232332z.get(iIntValue2);
                this.f232332z.remove(iIntValue2);
            }
            List<EmoticonInfo> list2 = this.f232331y;
            if (list2 != null && emoticonInfo != null) {
                list2.remove(emoticonInfo);
                ((IFavroamingManagerService) this.H.getRuntimeService(IFavroamingManagerService.class)).removeCacheAccessibilityEmotionData(Integer.valueOf(emoticonInfo.emoId));
            }
            notifyDataSetChanged();
            x();
            BaseEmosmStrategy baseEmosmStrategy = this.I;
            if (baseEmosmStrategy != null) {
                baseEmosmStrategy.b();
            }
            B();
        } else if (i16 == 206) {
            s((List) message.obj);
        } else if (i16 == 208) {
            Object obj = message.obj;
            if ((obj instanceof Integer) && ((iIntValue = (num = (Integer) obj).intValue()) == 7 || iIntValue == 8)) {
                QLog.e("FavEmosmViewPage", 1, "update ui, over limit flag:", Boolean.valueOf(CameraEmoAllSend.A), " ret:", num, " onResumed:", Boolean.valueOf(this.K));
                if (!this.K) {
                    return false;
                }
                CameraEmoAllSend.A = true;
                com.tencent.mobileqq.emosm.favroaming.b.b(this.H, this.G, num.intValue() != 7 ? 2 : 1);
            }
        }
        return false;
    }

    void i() {
        if (this.f232332z == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (EmoticonInfo emoticonInfo : this.f232332z) {
            if (emoticonInfo.isChecked) {
                arrayList.add(emoticonInfo);
            }
        }
        ReportController.j(this.H, IReport.TAG_898, "", "", "0X800B8BD", "0X800B8BD", arrayList.size(), 0, "", "", "", "");
        if (arrayList.isEmpty()) {
            ((IEmosmService) QRoute.api(IEmosmService.class)).toastFMDefault(R.string.b8i);
            return;
        }
        this.I.f231966g.h(new a(new com.tencent.mobileqq.multimsg.save.a(this.G)));
        this.I.f231966g.g(arrayList);
    }

    public Handler j() {
        return this.J;
    }

    public void l(BaseEmosmStrategy baseEmosmStrategy) {
        this.I = baseEmosmStrategy;
        Resources resources = this.G.getResources();
        int i16 = resources.getDisplayMetrics().widthPixels;
        int iA = EmotionUtils.a(0.0f, resources);
        int iA2 = EmotionUtils.a(0.0f, resources);
        int iA3 = EmotionUtils.a(0.0f, resources);
        int i17 = ((i16 - (iA * 2)) - (iA2 * 3)) / 4;
        this.f232329w = i17;
        this.f232330x = i17;
        QIphoneTitleBarActivity qIphoneTitleBarActivity = this.G;
        this.D = qIphoneTitleBarActivity.rightViewText;
        TextView textView = qIphoneTitleBarActivity.leftView;
        this.C = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.D.setVisibility(0);
        this.D.setText(R.string.inh);
        this.D.setBackground(null);
        this.D.setContentDescription(this.G.getString(R.string.ini));
        this.D.setOnClickListener(this);
        this.f232326t = this.G.findViewById(R.id.root);
        this.f232319m = (LinearLayout) this.G.findViewById(R.id.bum);
        this.f232320n = (Button) this.G.findViewById(R.id.buo);
        ImageView imageView = (ImageView) this.G.findViewById(R.id.bun);
        this.f232321o = imageView;
        imageView.setContentDescription(this.G.getString(R.string.y47));
        this.f232321o.setColorFilter(this.G.getResources().getColor(R.color.qui_common_icon_primary));
        ImageView imageView2 = (ImageView) this.G.findViewById(R.id.f180661lg4);
        this.f232323q = imageView2;
        imageView2.setContentDescription(this.G.getString(R.string.ina));
        this.f232323q.setColorFilter(this.G.getResources().getColor(R.color.qui_common_icon_primary));
        if (((IUnitedConfig) QRoute.api(IUnitedConfig.class)).isSwitchOn("emotion_download_disable_8980_887036489", Boolean.TRUE).booleanValue()) {
            this.f232323q.setVisibility(8);
        }
        ImageView imageView3 = (ImageView) this.G.findViewById(R.id.f180656q53);
        this.f232325s = imageView3;
        imageView3.setContentDescription(this.G.getString(R.string.y4h));
        this.f232325s.setColorFilter(this.G.getResources().getColor(R.color.qui_common_icon_primary));
        ImageView imageView4 = (ImageView) this.G.findViewById(R.id.f180655q52);
        this.f232324r = imageView4;
        imageView4.setContentDescription(this.G.getString(R.string.y49));
        this.f232324r.setColorFilter(this.G.getResources().getColor(R.color.qui_common_icon_primary));
        GestureSelectGridView gestureSelectGridView = (GestureSelectGridView) this.G.findViewById(R.id.bus);
        this.f232322p = gestureSelectGridView;
        gestureSelectGridView.setSelectMode(false);
        RelativeLayout relativeLayout = (RelativeLayout) this.G.findViewById(R.id.but);
        this.f232327u = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.f232327u.setBackground(URLDrawable.getDrawable("https://tianquan.gtimg.cn/shoal/vaclient/cc746e41-d390-408c-aa6b-419e38a4432f.png"));
        this.f232328v = (RelativeLayout) this.G.findViewById(R.id.btd);
        this.f232320n.setOnClickListener(this);
        this.f232321o.setOnClickListener(this);
        this.f232323q.setOnClickListener(this);
        this.f232325s.setOnClickListener(this);
        this.f232324r.setOnClickListener(this);
        this.f232322p.setScrollBarStyle(0);
        this.f232322p.setNumColumns(4);
        this.f232322p.setColumnWidth(this.f232329w);
        this.f232322p.setHorizontalSpacing(iA2);
        this.f232322p.setVerticalSpacing(iA3);
        GestureSelectGridView gestureSelectGridView2 = this.f232322p;
        gestureSelectGridView2.setPadding(iA, gestureSelectGridView2.getPaddingTop(), iA, this.f232322p.getPaddingBottom());
        this.f232322p.setOnItemClickListener(this);
        this.f232322p.setOnIndexChangedListener(this);
        this.f232322p.setMaximumVelocity((int) (this.G.getResources().getDisplayMetrics().density * 2500.0f));
        if (baseEmosmStrategy.g(this.G) && baseEmosmStrategy.f231964e) {
            this.D.setText(R.string._52o_res_0x7f124984);
            TextView textView2 = this.C;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            this.f232320n.setVisibility(8);
        }
        this.E = (TextView) this.G.findViewById(R.id.f180053ah1);
        this.F = (TextView) this.G.findViewById(R.id.npk);
        B();
        if (ThemeUtil.isInNightMode(this.H)) {
            this.f232327u.setBackgroundColor(-16777216);
            this.E.setBackgroundColor(-16777216);
            this.F.setBackgroundColor(-16777216);
            this.F.setTextColor(-1);
        }
    }

    public void n(List<EmoticonInfo> list) {
        if (list == null) {
            QLog.e("FavEmosmViewPage", 1, "[loadFavEmotionFinished] error, data is null!");
            return;
        }
        if (QLog.isColorLevel()) {
            QLog.d("FavEmosmViewPage", 2, "[loadFavEmotionFinished] data.size=", Integer.valueOf(list.size()));
        }
        List<FavoriteEmoticonInfo> list2 = this.I.f231963d;
        if (list2 != null && !((ArrayList) list2).isEmpty()) {
            list.addAll(this.I.f231963d);
        }
        BaseEmosmStrategy baseEmosmStrategy = this.I;
        baseEmosmStrategy.getClass();
        if ((baseEmosmStrategy instanceof FavRoamingStrategy) && this.M == 0) {
            if (list.size() == 0) {
                EmoticonInfo emoticonInfo = new EmoticonInfo();
                emoticonInfo.operateType = 1;
                list.add(0, emoticonInfo);
            } else if (list.get(0).operateType != 1) {
                EmoticonInfo emoticonInfo2 = new EmoticonInfo();
                emoticonInfo2.operateType = 1;
                list.add(0, emoticonInfo2);
            }
        }
        ((IFavroamingManagerService) this.H.getRuntimeService(IFavroamingManagerService.class)).cacheAccessibilityEmotionData();
        if (this.M == 1) {
            g(list);
        }
        this.f232331y = list;
        this.f232332z = list;
        this.f232322p.setAdapter((ListAdapter) this);
        x();
        B();
    }

    public void o() {
        if (this.f232318i) {
            this.f232318i = false;
            ((FavEmoRoamingHandler) this.H.getBusinessHandler(FavEmoRoamingHandler.f221129e)).notifyUI(2, true, null);
        }
        this.N = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        EventCollector.getInstance().onViewClickedBefore(view);
        int id5 = view.getId();
        if (id5 == R.id.ivTitleBtnLeft) {
            ReportController.j(this.H, IReport.TAG_898, "", "", "0X800B8BA", "0X800B8BA", 0, 0, "", "", "", "");
            this.G.finish();
        } else if (id5 != R.id.ivTitleBtnRightText) {
            boolean z17 = true;
            if (id5 == R.id.buo) {
                List<EmoticonInfo> list = this.f232332z;
                if (list != null) {
                    for (EmoticonInfo emoticonInfo : list) {
                        if (emoticonInfo instanceof IFavoriteEmoticonInfo) {
                            emoticonInfo.isChecked = true;
                        }
                    }
                    notifyDataSetChanged();
                    x();
                    B();
                    ReportController.j(this.H, "CliOper", "", "", "ep_mall", "0X80057D6", 0, 0, "", "", "", "");
                }
            } else {
                boolean z18 = false;
                if (id5 == R.id.bun) {
                    if (k() == 0) {
                        QQToast.makeText(this.G.getApplicationContext(), this.G.getString(R.string.y4a), 0).show();
                    } else {
                        ActionSheet actionSheet = (ActionSheet) ActionSheetHelper.createDialog(this.G, null);
                        actionSheet.setMainTitle(R.string.in7);
                        actionSheet.addButton(this.G.getString(R.string.b5u), 3);
                        actionSheet.addCancelButton(R.string.cancel);
                        actionSheet.setOnButtonClickListener(new m(this, actionSheet));
                        actionSheet.show();
                        if (this.f232332z != null) {
                            ReportController.j(this.H, IReport.TAG_898, "", "", "0X800B8BF", "0X800B8BF", k(), 0, "", "", "", "");
                        }
                    }
                } else if (id5 == R.id.but) {
                    QIphoneTitleBarActivity qIphoneTitleBarActivity = this.G;
                    VasH5PayUtil.openClubPay(qIphoneTitleBarActivity, "mvip.n.a.bqsc_edit", 3, "1450000516", "CJCLUBT", qIphoneTitleBarActivity.getString(R.string.f189344hu3), "");
                } else if (id5 == R.id.f180661lg4) {
                    if (k() == 0) {
                        QQToast.makeText(this.G.getApplicationContext(), this.G.getString(R.string.y4b), 0).show();
                    } else if (this.P.b()) {
                        i();
                        this.I.m();
                    } else {
                        this.P.c(new Runnable() { // from class: com.tencent.mobileqq.emosm.k
                            @Override // java.lang.Runnable
                            public final void run() {
                                o oVar = this.f232309d;
                                oVar.i();
                                oVar.I.m();
                            }
                        }, null);
                    }
                } else if (id5 == R.id.f180656q53) {
                    if (k() == 0) {
                        QQToast.makeText(this.G.getApplicationContext(), this.G.getString(R.string.y4d), 0).show();
                    } else if (NetworkUtil.isNetSupport(BaseApplication.getContext())) {
                        ArrayList arrayList = new ArrayList();
                        for (EmoticonInfo emoticonInfo2 : this.f232332z) {
                            if (emoticonInfo2.isChecked) {
                                arrayList.add(emoticonInfo2);
                            }
                        }
                        ReportController.j(this.H, IReport.TAG_898, "", "", "0X800B8BE", "0X800B8BE", arrayList.size(), 0, "", "", "", "");
                        if (arrayList.isEmpty()) {
                            ((IEmosmService) QRoute.api(IEmosmService.class)).toastFMDefault(R.string.b8i);
                        } else {
                            ((IEmosmService) QRoute.api(IEmosmService.class)).launchFriendPicker(this.G, arrayList, new Runnable() { // from class: com.tencent.mobileqq.emosm.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f232310d.h();
                                }
                            });
                        }
                        f();
                    } else {
                        QQToast.makeText(this.G, R.string.cjm, 1).show(this.G.getResources().getDimensionPixelSize(R.dimen.title_bar_height));
                    }
                } else if (id5 == R.id.f180655q52) {
                    if (k() == 0) {
                        QQToast.makeText(this.G.getApplicationContext(), this.G.getString(R.string.y4c), 0).show();
                    } else {
                        if (this.f232332z != null) {
                            this.f232318i = true;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            List<CustomEmotionData> emoticonDataList = ((IFavroamingDBManagerService) this.H.getRuntimeService(IFavroamingDBManagerService.class)).getEmoticonDataList();
                            for (EmoticonInfo emoticonInfo3 : this.f232332z) {
                                if (emoticonInfo3.isChecked) {
                                    emoticonInfo3.isChecked = z18;
                                    if (m(emoticonInfo3)) {
                                        arrayList4.add(emoticonInfo3);
                                        z16 = z17;
                                    } else {
                                        arrayList6.add(emoticonInfo3);
                                        z16 = z18;
                                    }
                                    if (emoticonDataList != null) {
                                        for (CustomEmotionData customEmotionData : emoticonDataList) {
                                            if (customEmotionData.emoId == emoticonInfo3.emoId) {
                                                if (!z16 && !TextUtils.isEmpty(customEmotionData.resid)) {
                                                    arrayList2.add(customEmotionData.resid);
                                                }
                                                arrayList3.add(customEmotionData);
                                                break;
                                            }
                                        }
                                    }
                                } else if (m(emoticonInfo3)) {
                                    arrayList5.add(emoticonInfo3);
                                } else {
                                    arrayList7.add(emoticonInfo3);
                                }
                                z18 = false;
                                z17 = true;
                            }
                            if (arrayList6.size() != 0 || arrayList4.size() != 0) {
                                FavEmoRoamingHandler favEmoRoamingHandler = (FavEmoRoamingHandler) this.H.getBusinessHandler(FavEmoRoamingHandler.f221129e);
                                if (favEmoRoamingHandler != null) {
                                    favEmoRoamingHandler.X2(arrayList2);
                                }
                                ArrayList arrayList8 = new ArrayList();
                                if (arrayList4.size() > 0) {
                                    arrayList8.addAll(arrayList4);
                                }
                                if (arrayList5.size() > 0) {
                                    arrayList8.addAll(arrayList5);
                                }
                                if (arrayList6.size() > 0) {
                                    arrayList8.addAll(arrayList6);
                                }
                                if (arrayList7.size() > 0) {
                                    arrayList8.addAll(arrayList7);
                                }
                                this.f232332z = arrayList8;
                                notifyDataSetChanged();
                                IFavroamingDBManagerService iFavroamingDBManagerService = (IFavroamingDBManagerService) this.H.getRuntimeService(IFavroamingDBManagerService.class);
                                int size = arrayList3.size();
                                Iterator<CustomEmotionData> it = emoticonDataList.iterator();
                                int i16 = 1;
                                while (it.hasNext()) {
                                    int i17 = it.next().emoId;
                                    if (i16 < i17) {
                                        i16 = i17;
                                    }
                                }
                                if (size > 0) {
                                    for (int i18 = size - 1; i18 >= 0; i18--) {
                                        CustomEmotionData customEmotionData2 = (CustomEmotionData) arrayList3.get(i18);
                                        iFavroamingDBManagerService.deleteCustomEmotion(customEmotionData2);
                                        CustomEmotionData customEmotionDataCloneEmotionData = customEmotionData2.cloneEmotionData(customEmotionData2);
                                        i16++;
                                        customEmotionDataCloneEmotionData.emoId = i16;
                                        iFavroamingDBManagerService.insertCustomEmotion(customEmotionDataCloneEmotionData);
                                    }
                                    iFavroamingDBManagerService.trimCache();
                                }
                                int size2 = arrayList6.size() + arrayList4.size();
                                ReportController.j(this.H, IReport.TAG_898, "", "", "0X800B8BC", "0X800B8BC", size2, 0, String.valueOf(size2), "", "", "");
                            } else if (QLog.isColorLevel()) {
                                QLog.d("FavEmosmViewPage", 2, "handleEmotionMove selectedList is empty!");
                            }
                        }
                        x();
                        B();
                        QQToastUtil.showQQToastInUiThread(2, this.G.getString(R.string.in_));
                    }
                }
            }
        } else if (this.I.f231965f) {
            ReportController.j(this.H, "CliOper", "", "", "0X8005C7A", "0X8005C7A", 0, 0, "", "", "", "");
            this.G.finish();
        } else {
            h();
        }
        EventCollector.getInstance().onViewClicked(view);
    }

    @Override // com.tencent.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i16, long j16) {
        List<EmoticonInfo> list;
        this.I.getClass();
        if (this.M != 0) {
            Object item = getItem(i16);
            if (item instanceof EmoticonInfo) {
                EmoticonInfo emoticonInfo = (EmoticonInfo) item;
                emoticonInfo.isChecked = true ^ emoticonInfo.isChecked;
            }
            z(this.f232322p, i16);
            x();
            B();
            return;
        }
        BaseEmosmStrategy baseEmosmStrategy = this.I;
        baseEmosmStrategy.getClass();
        if ((baseEmosmStrategy instanceof FavRoamingStrategy) && i16 == 0 && (list = this.f232332z) != null && list.size() > 0 && list.get(0).operateType == 1) {
            if (!this.Q.b()) {
                if (!(Build.VERSION.SDK_INT >= 34 && this.Q.a().hasPermission(QQPermissionConstants.Permission.READ_MEDIA_USER_SELECTED) == 0)) {
                    this.Q.c(new Runnable() { // from class: com.tencent.mobileqq.emosm.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            o.a(this.f232308d);
                        }
                    }, null);
                    return;
                }
            }
            ((IEmosmService) QRoute.api(IEmosmService.class)).enterNewPhotoList(this.G);
            ReportController.j(this.H, "CliOper", "", "", "0X800A6D6", "0X800A6D6", 0, 0, "", "", "", "");
            this.R.reportEmojiAddedClick();
            return;
        }
        Object item2 = getItem(i16);
        if (item2 instanceof IFavoriteEmoticonInfo) {
            IFavoriteEmoticonInfo iFavoriteEmoticonInfo = (IFavoriteEmoticonInfo) item2;
            String roamingType = iFavoriteEmoticonInfo.getRoamingType();
            if (QLog.isColorLevel()) {
                QLog.d("FavEmosmViewPage", 2, "onItemClick roamingType = " + roamingType);
            }
            if (TextUtils.isEmpty(roamingType) || !roamingType.equals("needUpload")) {
                if (!TextUtils.isEmpty(roamingType) && roamingType.equals("failed")) {
                    if (QLog.isColorLevel()) {
                        QLog.d("FavEmosmViewPage", 2, "onItemClick ROAMING_TYPE_FAILED");
                    }
                    this.I.n(this.f232322p, i16, iFavoriteEmoticonInfo);
                } else if (TextUtils.isEmpty(roamingType) || !roamingType.equals(FavEmoConstant.ROAMING_TYPE_PANEL)) {
                    c cVar = (c) view.getTag();
                    ((IEmosmService) QRoute.api(IEmosmService.class)).enterEmotionPreview(this.G, (EmoticonInfo) getItem(i16), cVar.f232336a, ((IEmosmService) QRoute.api(IEmosmService.class)).getViewRect(cVar.f232336a));
                } else {
                    if (QLog.isColorLevel()) {
                        QLog.d("FavEmosmViewPage", 2, "onItemClick ROAMING_TYPE_PANEL");
                    }
                    c cVar2 = (c) view.getTag();
                    Drawable drawable = cVar2.f232336a.getDrawable();
                    if (drawable instanceof URLDrawable) {
                        URLDrawable uRLDrawable = (URLDrawable) drawable;
                        if (uRLDrawable.getStatus() == 3 || uRLDrawable.getStatus() == 2) {
                            if (QLog.isColorLevel()) {
                                QLog.d("FavEmosmViewPage", 2, "onItemClick restartDownload status = " + uRLDrawable.getStatus());
                            }
                            uRLDrawable.restartDownload();
                        } else if (uRLDrawable.getStatus() == 1) {
                            ((IEmosmService) QRoute.api(IEmosmService.class)).enterEmotionPreview(this.G, (EmoticonInfo) getItem(i16), cVar2.f232336a, ((IEmosmService) QRoute.api(IEmosmService.class)).getViewRect(cVar2.f232336a));
                        }
                    }
                }
            } else if (QLog.isColorLevel()) {
                QLog.d("FavEmosmViewPage", 2, "onItemClick ROAMING_TYPE_NEED_UPLOAD");
            }
            this.R.reportEmojiClick(iFavoriteEmoticonInfo.getEid());
        }
    }

    @Override // com.tencent.widget.GestureSelectGridView.OnSelectListener
    public void onSelectBegin(int i16) {
        if (this.M != 0 && getCount() > i16) {
            Object item = getItem(i16);
            if (IFavoriteEmoticonInfo.class.isInstance(item)) {
                IFavoriteEmoticonInfo iFavoriteEmoticonInfo = (IFavoriteEmoticonInfo) item;
                boolean zIsChecked = iFavoriteEmoticonInfo.isChecked();
                this.f232315e = zIsChecked;
                iFavoriteEmoticonInfo.setIsChecked(!zIsChecked);
                this.f232322p.invalidateViews();
                this.f232314d = true;
                if (QLog.isColorLevel()) {
                    QLog.d("FavEmosmViewPage", 2, "onSelectBegin");
                }
            }
        }
    }

    @Override // com.tencent.widget.GestureSelectGridView.OnSelectListener
    public void onSelectChanged(int i16, int i17) {
        if (this.M != 0 && this.f232314d) {
            if (QLog.isColorLevel()) {
                QLog.d("FavEmosmViewPage", 2, "onSelectBegin beginIndex:", Integer.valueOf(i16), "  selectIndex:", Integer.valueOf(i17));
            }
            if (i17 < i16) {
                if (this.f232317h > i17) {
                    this.f232317h = i17;
                }
                i17 = i16;
                i16 = i17;
            } else if (this.f232316f < i17) {
                this.f232316f = i17;
            }
            for (int i18 = i16; i18 <= i17; i18++) {
                Object item = getItem(i18);
                if (IFavoriteEmoticonInfo.class.isInstance(item)) {
                    ((IFavoriteEmoticonInfo) item).setIsChecked(!this.f232315e);
                }
            }
            for (int i19 = i17 + 1; i19 <= this.f232316f; i19++) {
                Object item2 = getItem(i19);
                if (IFavoriteEmoticonInfo.class.isInstance(item2)) {
                    ((IFavoriteEmoticonInfo) item2).setIsChecked(this.f232315e);
                }
            }
            for (int i26 = this.f232317h; i26 < i16; i26++) {
                Object item3 = getItem(i26);
                if (IFavoriteEmoticonInfo.class.isInstance(item3)) {
                    ((IFavoriteEmoticonInfo) item3).setIsChecked(this.f232315e);
                }
            }
            this.f232322p.invalidateViews();
            x();
            B();
        }
    }

    @Override // com.tencent.widget.GestureSelectGridView.OnSelectListener
    public void onSelectEnd() {
        if (this.M != 0 && this.f232314d) {
            this.f232314d = false;
            this.f232315e = false;
            this.f232316f = Integer.MIN_VALUE;
            this.f232317h = Integer.MAX_VALUE;
            if (QLog.isColorLevel()) {
                QLog.d("FavEmosmViewPage", 2, "onSelectEnd");
            }
            x();
            B();
        }
    }

    public void p() {
        this.K = false;
        this.R.reportPageExit();
    }

    public void q() {
        this.K = true;
        if (QLog.isColorLevel()) {
            QLog.d("FavEmosmViewPage", 2, "onResume update svip tips");
        }
        x();
        B();
        this.R.reportPageExpose();
    }

    public void r() {
        this.I.c(new b());
    }

    public void s(List<EmoticonInfo> list) {
        BaseEmosmStrategy baseEmosmStrategy = this.I;
        baseEmosmStrategy.getClass();
        if ((baseEmosmStrategy instanceof FavRoamingStrategy) || list != null) {
            if (list == null) {
                list = new ArrayList<>();
            }
            ((IFavroamingManagerService) this.H.getRuntimeService(IFavroamingManagerService.class)).cacheAccessibilityEmotionData();
            if (this.M == 0) {
                BaseEmosmStrategy baseEmosmStrategy2 = this.I;
                baseEmosmStrategy2.getClass();
                if (baseEmosmStrategy2 instanceof FavRoamingStrategy) {
                    if (list.size() == 0) {
                        EmoticonInfo emoticonInfo = new EmoticonInfo();
                        emoticonInfo.operateType = 1;
                        list.add(0, emoticonInfo);
                    } else if (list.get(0).operateType != 1) {
                        EmoticonInfo emoticonInfo2 = new EmoticonInfo();
                        emoticonInfo2.operateType = 1;
                        list.add(0, emoticonInfo2);
                    }
                }
                this.f232331y = list;
                this.f232332z = list;
                notifyDataSetChanged();
            } else {
                if (this.M == 1) {
                    g(list);
                }
                this.f232331y = list;
                List<EmoticonInfo> listE = this.I.e(list);
                if (listE != null) {
                    this.f232332z = listE;
                    notifyDataSetChanged();
                } else if (QLog.isColorLevel()) {
                    QLog.d("FavEmosmViewPage", 2, "reloadFavEmotionFinished favEmoList is null");
                }
            }
            x();
            B();
        }
    }

    public void t(d dVar) {
        this.N = dVar;
    }

    void x() {
        if (this.f232332z == null) {
            return;
        }
        if (getCount() > 0) {
            this.f232320n.setEnabled(true);
            this.f232320n.setTextColor(Color.parseColor("#00a5e0"));
        } else {
            this.f232320n.setEnabled(false);
            this.f232320n.setTextColor(Color.parseColor("#cccccc"));
        }
        int iK = k();
        if (this.I.f231964e) {
            if (iK >= 0) {
                this.f232321o.setEnabled(true);
                return;
            } else {
                this.f232321o.setEnabled(false);
                return;
            }
        }
        this.f232321o.setEnabled(true);
        this.f232323q.setEnabled(true);
        this.f232325s.setEnabled(true);
        this.f232324r.setEnabled(true);
        this.f232321o.setAlpha(1.0f);
        this.f232323q.setAlpha(1.0f);
        this.f232325s.setAlpha(1.0f);
        this.f232324r.setAlpha(1.0f);
        A(iK);
    }

    public void z(GridView gridView, int i16) {
        if (gridView == null || i16 < 0) {
            return;
        }
        int firstVisiblePosition = gridView.getFirstVisiblePosition();
        int lastVisiblePosition = gridView.getLastVisiblePosition();
        if (i16 < firstVisiblePosition || i16 > lastVisiblePosition) {
            return;
        }
        getView(i16, gridView.getChildAt(i16 - firstVisiblePosition), gridView);
    }
}
