package com.android.packageinstaller.oplus;

import android.R;
import android.app.AppOpsManager;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.OplusWhiteListManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.PackageParser;
import android.content.pm.pkg.FrameworkPackageUserState;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.SystemClock;
import android.os.UserManager;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.packageinstaller.PackageInstallerApp;
import com.android.packageinstaller.oplus.common.ApkInfo;
import com.android.packageinstaller.oplus.common.BaseActivity;
import com.android.packageinstaller.oplus.common.SourceInfo;
import com.android.packageinstaller.oplus.receiver.OppoPackageInstallerReceiver;
import com.android.packageinstaller.oplus.view.ApkInfoView;
import com.android.packageinstaller.oplus.view.ConfusedButton;
import com.android.packageinstaller.oplus.view.ConfusedTextView;
import com.android.packageinstaller.oplus.view.RiskDetailView;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.os.OplusBuild;
import defpackage.ae0;
import defpackage.bg0;
import defpackage.bo0;
import defpackage.ck0;
import defpackage.di0;
import defpackage.ej0;
import defpackage.f2;
import defpackage.g6;
import defpackage.gn;
import defpackage.ia0;
import defpackage.j50;
import defpackage.j6;
import defpackage.ja0;
import defpackage.jc0;
import defpackage.k2;
import defpackage.ka0;
import defpackage.l;
import defpackage.la0;
import defpackage.lc0;
import defpackage.lj0;
import defpackage.lk;
import defpackage.m20;
import defpackage.ma0;
import defpackage.na0;
import defpackage.nc0;
import defpackage.oa0;
import defpackage.oj;
import defpackage.pa0;
import defpackage.q70;
import defpackage.qa0;
import defpackage.qk;
import defpackage.ra0;
import defpackage.s0;
import defpackage.sa0;
import defpackage.sg0;
import defpackage.si;
import defpackage.ta0;
import defpackage.th0;
import defpackage.tk0;
import defpackage.u0;
import defpackage.u30;
import defpackage.u41;
import defpackage.vl;
import defpackage.vs;
import defpackage.wa0;
import defpackage.wq;
import defpackage.x20;
import defpackage.x5;
import defpackage.y9;
import defpackage.zb0;
import defpackage.zc0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class OPlusPackageInstallerActivity extends BaseActivity implements DialogInterface.OnCancelListener, View.OnClickListener {
    public static final List C2 = Arrays.asList("com.oplus.member", "com.heytap.member", "com.oneplus.member");
    public ConfusedButton A0;
    public boolean A1;
    public final la0 A2;
    public TextView B0;
    public j50 B1;
    public final la0 B2;
    public boolean C0;
    public boolean C1;
    public View D0;
    public boolean D1;
    public ApkInfoView E0;
    public boolean E1;
    public View F0;
    public OPlusPackageInstallerActivity F1;
    public View G0;
    public String G1;
    public EffectiveAnimationView H0;
    public String H1;
    public ImageView I0;
    public String I1;
    public TextView J0;
    public boolean J1;
    public TextView K0;
    public lk K1;
    public View L0;
    public View L1;
    public TextView M0;
    public Button M1;
    public TextView N0;
    public Button N1;
    public RiskDetailView O0;
    public int O1;
    public final ArrayList P;
    public TextView P0;
    public Bundle P1;
    public View Q;
    public View Q0;
    public LinearLayout Q1;
    public boolean R;
    public ConfusedTextView R0;
    public Button R1;
    public int S;
    public Button S0;
    public ConfusedTextView S1;
    public boolean T;
    public View T0;
    public boolean T1;
    public boolean U;
    public Button U0;
    public boolean U1;
    public boolean V;
    public Button V0;
    public String V1;
    public String W;
    public TextView W0;
    public int W1;
    public String X;
    public TextView X0;
    public int X1;
    public SharedPreferences Y;
    public Button Y0;
    public View Y1;
    public boolean Z;
    public TextView Z0;
    public EffectiveAnimationView Z1;
    public boolean a0;
    public View a1;
    public boolean a2;
    public boolean b0;
    public LinearLayout b1;
    public IBinder b2;
    public boolean c0;
    public LinearLayout c1;
    public sa0 c2;
    public long d0;
    public LinearLayout d1;
    public Intent d2;
    public boolean e0;
    public LinearLayout e1;
    public boolean e2;
    public boolean f0;
    public LinearLayout f1;
    public boolean f2;
    public int g0;
    public Button g1;
    public String g2;
    public int h0;
    public Button h1;
    public String h2;
    public boolean i0;
    public Button i1;
    public String i2;
    public int j0;
    public Button j1;
    public Messenger j2;
    public Uri k0;
    public ApkInfo k1;
    public final int k2;
    public Uri l0;
    public SourceInfo l1;
    public final la0 l2;
    public Uri m0;
    public int m1;
    public long m2;
    public int n0;
    public boolean n1;
    public long n2;
    public String o0;
    public boolean o1;
    public long o2;
    public String p0;
    public boolean p1;
    public boolean p2;
    public AppOpsManager q0;
    public boolean q1;
    public boolean q2;
    public String r0;
    public boolean r1;
    public final oa0 r2;
    public String s0;
    public long s1;
    public Messenger s2;
    public boolean t0;
    public long t1;
    public Boolean t2;
    public Set u0;
    public long u1;
    public final Messenger u2;
    public Set v0;
    public String[] v1;
    public int v2;
    public ApplicationInfo w0;
    public boolean w1;
    public int w2;
    public InstallFlowAnalytics x0;
    public boolean x1;
    public String x2;
    public boolean y0;
    public boolean y1;
    public String y2;
    public final ArrayList z0;
    public final byte[] z1;
    public final Messenger z2;
    public k2 K = null;
    public PackageManager L = null;
    public PackageInstaller M = null;
    public PackageInfo N = null;
    public String O = null;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScanResult {
        public static final ScanResult f;
        public static final ScanResult g;
        public static final /* synthetic */ ScanResult[] h;

        static {
            ScanResult scanResult = new ScanResult("SAFE", 0);
            f = scanResult;
            ScanResult scanResult2 = new ScanResult("RISK", 1);
            g = scanResult2;
            h = new ScanResult[]{scanResult, scanResult2};
        }

        public static ScanResult valueOf(String str) {
            return (ScanResult) Enum.valueOf(ScanResult.class, str);
        }

        public static ScanResult[] values() {
            return (ScanResult[]) h.clone();
        }
    }

    public OPlusPackageInstallerActivity() {
        new ArrayList();
        this.P = new ArrayList();
        this.Q = null;
        int i = 0;
        this.R = false;
        this.S = -1;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = false;
        int i2 = 1;
        this.a0 = true;
        this.b0 = true;
        this.c0 = false;
        this.d0 = 0L;
        this.e0 = false;
        this.f0 = false;
        this.g0 = Integer.MIN_VALUE;
        this.h0 = -1;
        this.i0 = false;
        this.j0 = -1;
        this.n0 = -1;
        this.w0 = null;
        this.y0 = false;
        this.z0 = new ArrayList();
        this.C0 = false;
        this.m1 = 0;
        this.n1 = true;
        this.o1 = false;
        this.p1 = false;
        this.q1 = false;
        this.r1 = true;
        this.x1 = false;
        this.z1 = new byte[0];
        this.A1 = false;
        this.D1 = true;
        this.E1 = true;
        this.G1 = "";
        this.I1 = "";
        this.J1 = false;
        this.K1 = null;
        this.O1 = 0;
        this.P1 = null;
        this.T1 = false;
        this.U1 = false;
        this.V1 = null;
        this.W1 = 0;
        this.X1 = 0;
        this.d2 = null;
        this.e2 = true;
        this.f2 = false;
        this.g2 = "";
        this.h2 = "";
        this.i2 = "";
        this.k2 = 1;
        la0 la0Var = new la0(i);
        la0Var.b = this;
        VarHandle.storeStoreFence();
        this.l2 = la0Var;
        this.m2 = System.currentTimeMillis();
        this.n2 = 0L;
        this.o2 = System.currentTimeMillis();
        this.p2 = false;
        this.q2 = false;
        oa0 oa0Var = new oa0(this, i);
        this.r2 = oa0Var;
        this.t2 = Boolean.FALSE;
        this.u2 = new Messenger(oa0Var);
        this.v2 = -99;
        this.w2 = -99;
        this.x2 = "";
        this.y2 = "";
        this.z2 = new Messenger(new oa0(this, i2));
        la0 la0Var2 = new la0(2);
        la0Var2.b = this;
        VarHandle.storeStoreFence();
        this.A2 = la0Var2;
        la0 la0Var3 = new la0(i2);
        la0Var3.b = this;
        VarHandle.storeStoreFence();
        this.B2 = la0Var3;
    }

    public final String A(String str) {
        return getString(ck0.scanning_virus_and_ads) + str;
    }

    public final void B() {
        String str;
        if (this.N == null) {
            v();
            return;
        }
        s0.b().d(3);
        String str2 = this.N.packageName;
        String[] strArrCanonicalToCurrentPackageNames = this.L.canonicalToCurrentPackageNames(new String[]{str2});
        if (strArrCanonicalToCurrentPackageNames != null && strArrCanonicalToCurrentPackageNames.length > 0 && (str = strArrCanonicalToCurrentPackageNames[0]) != null) {
            PackageInfo packageInfo = this.N;
            packageInfo.packageName = str;
            packageInfo.applicationInfo.packageName = str;
            str2 = str;
        }
        try {
            ApplicationInfo applicationInfo = this.L.getApplicationInfo(str2, 8192);
            this.w0 = applicationInfo;
            if ((applicationInfo.flags & 8388608) == 0) {
                this.w0 = null;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            this.w0 = null;
        }
        this.x0.n(32, this.w0 != null);
        InstallFlowAnalytics installFlowAnalytics = this.x0;
        ApplicationInfo applicationInfo2 = this.w0;
        installFlowAnalytics.n(64, (applicationInfo2 == null || (applicationInfo2.flags & 1) == 0) ? false : true);
        if (this.c0) {
            this.C0 = true;
            this.A0.setEnabled(true);
            U();
            return;
        }
        this.Q.setVisibility(0);
        ((TextView) findViewById(ej0.permission_list_title)).setText(ck0.install_confirm_all_permission);
        ListSelectedItemLayout listSelectedItemLayout = (ListSelectedItemLayout) findViewById(ej0.permission_panel);
        u0 u0Var = new u0(5);
        u0Var.g = this;
        VarHandle.storeStoreFence();
        listSelectedItemLayout.setOnClickListener(u0Var);
        this.C0 = true;
        this.A0.setEnabled(true);
        this.z0.add(this.A0);
    }

    public final boolean C() {
        if (this.k0 == null) {
            return false;
        }
        return new File(this.k0.getPath()).exists();
    }

    public final boolean D(Intent intent) {
        String str = this.x2;
        if (str == null || !intent.getBooleanExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", false)) {
            return true;
        }
        try {
            ApplicationInfo applicationInfo = this.L.getApplicationInfo(str, 0);
            return applicationInfo == null || (applicationInfo.flags & 8) == 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public final void E() {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = this.F1.getPackageManager().getApplicationInfo("com.oplus.apprecover", 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo == null || !applicationInfo.enabled) {
            return;
        }
        Intent intent = new Intent("com.oplus.apprecover.APPRECOVER_DISPLAY_LIST");
        intent.putExtra("fromPkg", this.F1.getPackageName());
        this.F1.startActivity(intent);
    }

    public final /* synthetic */ void F() {
        this.q0.setMode(66, this.n0, this.p0, 0);
        k2 k2Var = this.K;
        if (k2Var != null && k2Var.isShowing()) {
            this.K.dismiss();
        }
        K(this.k0);
        HashMap map = new HashMap();
        map.put("unknown_source_info_click", "always");
        P(map);
    }

    /* JADX WARN: Code duplicated, block: B:184:0x045d  */
    public final void G(ScanResult scanResult, ArrayList arrayList) {
        lk lkVar;
        this.n2 = System.currentTimeMillis() - this.m2;
        b bVar = new b();
        bVar.f = this;
        VarHandle.storeStoreFence();
        q70.a(bVar);
        int iOrdinal = scanResult.ordinal();
        char c = 2;
        if (iOrdinal == 0) {
            PackageInfo packageInfo = this.N;
            j50 j50Var = new j50(false, "", packageInfo != null ? packageInfo.versionCode : 0);
            this.B1 = j50Var;
            if (this.q2) {
                j50Var.a = false;
            }
            synchronized (this.z1) {
                try {
                    if (this.x1) {
                        jc0.b("PackageInstaller", "ScanResult.SAFE, scan finished");
                        return;
                    }
                    this.x1 = true;
                    this.r2.removeMessages(100);
                    this.r2.removeMessages(101);
                    this.R0.setEnabled(true);
                    this.H0.setVisibility(8);
                    W();
                    String string = getString(ck0.no_virus_and_ads_found);
                    boolean z = !ae0.b(this.F1, this.x2) || (this.J1 && this.F1.getSharedPreferences("rom_update", 0).getInt("personally_test_switch", 0) == 1);
                    if (!TextUtils.isEmpty(this.I1) && this.y1 && this.Q0.getVisibility() == 0) {
                        string = this.I1;
                    } else {
                        this.I0.setImageResource(di0.scan_safe);
                    }
                    this.I0.setVisibility(0);
                    getResources().getDimensionPixelSize(th0.scan_ok_icon_width);
                    R(string);
                    this.Q0.setVisibility(0);
                    j50 j50Var2 = this.B1;
                    if (j50Var2 != null) {
                        int iOrdinal2 = j50Var2.a().ordinal();
                        if (iOrdinal2 == 0) {
                            InstallFlowAnalytics installFlowAnalytics = this.x0;
                            installFlowAnalytics.o = "E4";
                            installFlowAnalytics.p = "E4";
                            this.K0.setVisibility(0);
                            HashMap map = new HashMap();
                            map.put("app_store_and_continue_install_button_time", "1");
                            O("app_store_and_continue_install_button_channel_pkg", "app_store_and_continue_install_button_channel_name", "app_store_and_continue_install_button_app_pkg", "app_store_and_continue_install_button_app_name", "app_store_and_continue_install_button_app_version", "PI_button_choose_info", map);
                        } else if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                InstallFlowAnalytics installFlowAnalytics2 = this.x0;
                                installFlowAnalytics2.o = "E1";
                                installFlowAnalytics2.p = "E1";
                                this.K0.setVisibility(8);
                                this.Q0.setVisibility(8);
                                oa0 oa0Var = this.r2;
                                c cVar = new c();
                                cVar.f = this;
                                VarHandle.storeStoreFence();
                                oa0Var.postDelayed(cVar, 500L);
                            } else if (iOrdinal2 == 3) {
                                InstallFlowAnalytics installFlowAnalytics3 = this.x0;
                                installFlowAnalytics3.o = "E2";
                                installFlowAnalytics3.p = "E2";
                                this.K0.setVisibility(8);
                                this.Q0.setVisibility(8);
                                oa0 oa0Var2 = this.r2;
                                d dVar = new d();
                                dVar.f = this;
                                VarHandle.storeStoreFence();
                                oa0Var2.postDelayed(dVar, 500L);
                            }
                        } else if (z) {
                            InstallFlowAnalytics installFlowAnalytics4 = this.x0;
                            installFlowAnalytics4.o = "E3";
                            installFlowAnalytics4.p = "E3";
                            this.K0.setVisibility(0);
                            HashMap map2 = new HashMap();
                            map2.put("app_store_and_continue_install_button_time", "1");
                            O("app_store_and_continue_install_button_channel_pkg", "app_store_and_continue_install_button_channel_name", "app_store_and_continue_install_button_app_pkg", "app_store_and_continue_install_button_app_name", "app_store_and_continue_install_button_app_version", "PI_button_choose_info", map2);
                        } else {
                            InstallFlowAnalytics installFlowAnalytics5 = this.x0;
                            installFlowAnalytics5.o = "E1";
                            installFlowAnalytics5.p = "E1";
                            this.K0.setVisibility(8);
                            this.Q0.setVisibility(8);
                            oa0 oa0Var3 = this.r2;
                            c cVar2 = new c();
                            cVar2.f = this;
                            VarHandle.storeStoreFence();
                            oa0Var3.postDelayed(cVar2, 500L);
                        }
                    } else {
                        this.K0.setVisibility(8);
                        T(3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iOrdinal == 1) {
            synchronized (this.z1) {
                try {
                    if (this.x1) {
                        jc0.b("PackageInstaller", "ScanResult.RISK, scan finished");
                        return;
                    }
                    this.x1 = true;
                    this.r2.removeMessages(100);
                    this.r2.removeMessages(101);
                    this.F0.setVisibility(4);
                    this.Q0.setVisibility(8);
                    this.L0.setVisibility(0);
                    this.O0.a(arrayList);
                    StringBuffer stringBuffer = new StringBuffer();
                    int[] iArr = {0, 0, 0, 0};
                    int size = arrayList.size();
                    boolean z2 = false;
                    boolean z3 = false;
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        com.android.packageinstaller.oplus.view.a aVar = (com.android.packageinstaller.oplus.view.a) obj;
                        RiskDetailView.RiskId riskId = aVar.a;
                        char c2 = c;
                        if (riskId == RiskDetailView.RiskId.f) {
                            if (!TextUtils.isEmpty(stringBuffer)) {
                                stringBuffer.append(",");
                            }
                            iArr[0] = 1;
                            bo0 bo0Var = (bo0) aVar.b;
                            stringBuffer.append(bo0Var.b);
                            int i2 = bo0Var.a;
                            if (i2 == 3) {
                                this.N0.setText(this.F1.getString(ck0.virus_high_level_tips));
                                this.P0.setVisibility(8);
                            } else if (i2 == 4) {
                                this.N0.setText(this.F1.getString(ck0.default_forbidden_install_title));
                                this.P0.setVisibility(8);
                            }
                            z3 = true;
                        } else if (riskId == RiskDetailView.RiskId.h) {
                            iArr[1] = 1;
                        } else if (riskId == RiskDetailView.RiskId.g) {
                            iArr[c2] = 1;
                        } else if (riskId == RiskDetailView.RiskId.i) {
                            iArr[3] = 1;
                        } else if (riskId == RiskDetailView.RiskId.j) {
                            try {
                                if (nc0.f(this.F1, ((g6) aVar.b).a)) {
                                    this.N0.setText(this.F1.getString(ck0.default_forbidden_install_title));
                                    try {
                                        this.P0.setVisibility(8);
                                        z3 = true;
                                    } catch (Exception e) {
                                        e = e;
                                        z3 = true;
                                        e.printStackTrace();
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                            z2 = true;
                        }
                        c = c2;
                    }
                    char c3 = c;
                    if (!TextUtils.isEmpty(this.N0.getText())) {
                        N();
                    }
                    this.x0.r = String.valueOf((iArr[3] * 8) + (iArr[c3] * 4) + (iArr[1] * 2) + iArr[0]);
                    if (z2) {
                        this.x0.r = String.valueOf(16);
                    }
                    this.x0.s = stringBuffer.toString();
                    String string2 = getString(ck0.virus_and_ads_warning);
                    String string3 = getString(ck0.ignore_risk_install);
                    int iIndexOf = string2.indexOf(string3);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    int length = string3.length() + iIndexOf;
                    if (length > string2.length()) {
                        length = string2.length();
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) string2);
                    if (this.y0) {
                        TextView textView = this.P0;
                        e eVar = new e();
                        eVar.f = this;
                        VarHandle.storeStoreFence();
                        textView.setOnClickListener(eVar);
                        int iX = u41.x(this.F1, sg0.couiColorPrimary);
                        si siVar = new si();
                        siVar.f = -1;
                        if (iX != -1) {
                            siVar.f = iX;
                        }
                        siVar.g = null;
                        spannableStringBuilder.setSpan(siVar, iIndexOf, length, 33);
                    } else {
                        f fVar = new f();
                        fVar.a = this;
                        VarHandle.storeStoreFence();
                        int iX2 = u41.x(this.F1, sg0.couiColorPrimary);
                        si siVar2 = new si();
                        siVar2.f = -1;
                        if (iX2 != -1) {
                            siVar2.f = iX2;
                        }
                        siVar2.g = fVar;
                        spannableStringBuilder.setSpan(siVar2, iIndexOf, length, 33);
                    }
                    this.P0.setText(spannableStringBuilder);
                    this.P0.setFocusable(true);
                    this.P0.setMovementMethod(LinkMovementMethod.getInstance());
                    this.P0.setHighlightColor(this.F1.getColor(R.color.transparent));
                    j50 j50Var3 = this.B1;
                    if (j50Var3 == null) {
                        InstallFlowAnalytics installFlowAnalytics6 = this.x0;
                        installFlowAnalytics6.o = "F2";
                        installFlowAnalytics6.p = "F2";
                        T(4);
                        if (arrayList.size() == 1 && ((com.android.packageinstaller.oplus.view.a) arrayList.get(0)).a == RiskDetailView.RiskId.g) {
                            InstallFlowAnalytics installFlowAnalytics7 = this.x0;
                            installFlowAnalytics7.o = "F3";
                            installFlowAnalytics7.p = "F3";
                        }
                    } else if (j50Var3.a() == MarketVersionComparer$State.i || ((lkVar = this.K1) != null && lkVar.l())) {
                        InstallFlowAnalytics installFlowAnalytics8 = this.x0;
                        if (z3) {
                            installFlowAnalytics8.o = "F5";
                            installFlowAnalytics8.p = "F5";
                        } else {
                            installFlowAnalytics8.o = "F2";
                            installFlowAnalytics8.p = "F2";
                        }
                        if ((this.B1.a() == MarketVersionComparer$State.f || this.B1.a() == MarketVersionComparer$State.g) && !"com.heytap.market".equals(this.x2)) {
                            T(5);
                        } else {
                            T(4);
                        }
                        if (arrayList.size() == 1 && ((com.android.packageinstaller.oplus.view.a) arrayList.get(0)).a == RiskDetailView.RiskId.g) {
                            InstallFlowAnalytics installFlowAnalytics9 = this.x0;
                            installFlowAnalytics9.o = "F3";
                            installFlowAnalytics9.p = "F3";
                        }
                    } else {
                        InstallFlowAnalytics installFlowAnalytics10 = this.x0;
                        if (z3) {
                            installFlowAnalytics10.o = "F4";
                            installFlowAnalytics10.p = "F4";
                        } else {
                            installFlowAnalytics10.o = "F1";
                            installFlowAnalytics10.p = "F1";
                        }
                        if (this.B1.a() == MarketVersionComparer$State.g && "com.heytap.market".equals(this.x2)) {
                            T(4);
                        } else {
                            T(5);
                        }
                        oa0 oa0Var4 = this.r2;
                        g gVar = new g();
                        gVar.f = this;
                        VarHandle.storeStoreFence();
                        oa0Var4.post(gVar);
                    }
                    if (arrayList.size() == 1 && ((com.android.packageinstaller.oplus.view.a) arrayList.get(0)).a == RiskDetailView.RiskId.g) {
                        this.Q0.setVisibility(8);
                        this.L0.setVisibility(8);
                        this.a1.setVisibility(8);
                        this.P0.setVisibility(8);
                        this.E0.m.setVisibility(0);
                        this.T0.setVisibility(0);
                        this.z0.add(this.U0);
                        this.z0.add(this.V0);
                        if (this.B1 == null || oj.j.contains(this.x2)) {
                            this.X0.setVisibility(0);
                        } else if (this.B1.a() == MarketVersionComparer$State.f || this.B1.a() == MarketVersionComparer$State.g) {
                            this.U0.setVisibility(0);
                            this.V0.setVisibility(8);
                            this.W0.setVisibility(0);
                        } else {
                            this.X0.setVisibility(0);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.P0.getVisibility() == 8 && (this.i1.getVisibility() == 0 || this.g1.getVisibility() == 0 || this.j1.getVisibility() == 0)) {
            this.P0.setVisibility(4);
        }
        if (this.S0.getVisibility() == 0) {
            this.S0.requestFocus();
        }
        if (this.i1.getVisibility() == 0) {
            ViewTreeObserver viewTreeObserver = this.i1.getViewTreeObserver();
            h hVar = new h();
            hVar.f = this;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(hVar);
        }
    }

    public final void H(ScanResult scanResult, ArrayList arrayList) {
        this.n2 = System.currentTimeMillis() - this.m2;
        i iVar = new i();
        iVar.f = this;
        VarHandle.storeStoreFence();
        q70.a(iVar);
        synchronized (this.z1) {
            try {
                if (this.x1) {
                    jc0.b("PackageInstaller", "ScanResult.SAFE, scan finished");
                    return;
                }
                this.x1 = true;
                this.r2.removeMessages(100);
                this.r2.removeMessages(101);
                int iOrdinal = scanResult.ordinal();
                if (iOrdinal == 0) {
                    this.K0.setVisibility(8);
                    this.H0.setVisibility(8);
                    this.J0.setText(getString(ck0.no_virus_and_ads_found));
                    this.I0.setImageResource(di0.scan_safe);
                    this.I0.setVisibility(0);
                    InstallFlowAnalytics installFlowAnalytics = this.x0;
                    installFlowAnalytics.o = "E2";
                    installFlowAnalytics.p = "E2";
                    oa0 oa0Var = this.r2;
                    j jVar = new j();
                    jVar.f = this;
                    VarHandle.storeStoreFence();
                    oa0Var.postDelayed(jVar, 500L);
                    return;
                }
                if (iOrdinal != 1) {
                    return;
                }
                this.F0.setVisibility(4);
                this.L0.setVisibility(0);
                this.O0.a(arrayList);
                StringBuilder sb = new StringBuilder();
                int i = 2;
                int[] iArr = {0, 0, 0, 0};
                int size = arrayList.size();
                boolean z = false;
                boolean z2 = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    com.android.packageinstaller.oplus.view.a aVar = (com.android.packageinstaller.oplus.view.a) obj;
                    RiskDetailView.RiskId riskId = aVar.a;
                    int i3 = i;
                    if (riskId == RiskDetailView.RiskId.f) {
                        if (!TextUtils.isEmpty(sb)) {
                            sb.append(",");
                        }
                        iArr[0] = 1;
                        bo0 bo0Var = (bo0) aVar.b;
                        sb.append(bo0Var.b);
                        int i4 = bo0Var.a;
                        if (i4 == 3) {
                            this.N0.setText(this.F1.getString(ck0.virus_high_level_tips));
                            this.P0.setVisibility(8);
                        } else if (i4 == 4) {
                            this.N0.setText(this.F1.getString(ck0.default_forbidden_install_title));
                            this.P0.setVisibility(8);
                        }
                        z2 = true;
                    } else if (riskId == RiskDetailView.RiskId.h) {
                        iArr[1] = 1;
                    } else if (riskId == RiskDetailView.RiskId.g) {
                        iArr[i3] = 1;
                    } else if (riskId == RiskDetailView.RiskId.i) {
                        iArr[3] = 1;
                    } else if (riskId == RiskDetailView.RiskId.j) {
                        try {
                            if (nc0.f(this.F1, ((g6) aVar.b).a)) {
                                this.N0.setText(this.F1.getString(ck0.default_forbidden_install_title));
                                try {
                                    this.P0.setVisibility(8);
                                    z2 = true;
                                } catch (Exception e) {
                                    e = e;
                                    z2 = true;
                                    e.printStackTrace();
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                        z = true;
                    }
                    i = i3;
                }
                int i5 = i;
                if (!TextUtils.isEmpty(this.N0.getText())) {
                    N();
                }
                this.x0.r = String.valueOf((iArr[3] * 8) + (iArr[i5] * 4) + (iArr[1] * 2) + iArr[0]);
                if (z) {
                    this.x0.r = String.valueOf(16);
                }
                this.x0.s = sb.toString();
                InstallFlowAnalytics installFlowAnalytics2 = this.x0;
                if (z2) {
                    installFlowAnalytics2.o = "F5";
                    installFlowAnalytics2.p = "F5";
                    this.S1.setVisibility(8);
                } else {
                    installFlowAnalytics2.o = "F2";
                    installFlowAnalytics2.p = "F2";
                }
                if (arrayList.size() == 1 && ((com.android.packageinstaller.oplus.view.a) arrayList.get(0)).a == RiskDetailView.RiskId.g) {
                    InstallFlowAnalytics installFlowAnalytics3 = this.x0;
                    installFlowAnalytics3.o = "F3";
                    installFlowAnalytics3.p = "F3";
                    this.E0.m.setVisibility(0);
                    this.L0.setVisibility(8);
                }
                this.A0.setVisibility(8);
                B();
                this.Q1.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e1.getLayoutParams();
                layoutParams.removeRule(12);
                layoutParams.addRule(i5, ej0.new_risk_button_layout);
                OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
                List list = oj.a;
                layoutParams.setMargins(0, 0, 0, (int) ((10.0f * oPlusPackageInstallerActivity.getResources().getDisplayMetrics().density) + 0.5f));
                this.e1.setLayoutParams(layoutParams);
                this.z0.add(this.R1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    public final void I(boolean z, String str, String str2, String str3, boolean z2) {
        StringBuilder sb = new StringBuilder("isExist=");
        sb.append(z);
        sb.append(", packageName=");
        sb.append(str);
        sb.append(",versionName:");
        sb.append(str3);
        sb.append(", versionCode=");
        sb.append(str2);
        sb.append(", mPkgInfo.versionCode=");
        PackageInfo packageInfo = this.N;
        sb.append(packageInfo != null ? packageInfo.versionCode : 0);
        sb.append(", mPkgInfo.packageName=");
        PackageInfo packageInfo2 = this.N;
        sb.append(packageInfo2 != null ? packageInfo2.packageName : "");
        sb.append(", isManualTest=");
        sb.append(z2);
        jc0.b("PackageInstaller", sb.toString());
        this.G1 = str;
        this.H1 = str3;
        PackageInfo packageInfo3 = this.N;
        this.B1 = new j50(z, str2, packageInfo3 != null ? packageInfo3.versionCode : 0);
        if (str2.isEmpty() && str3.isEmpty()) {
            this.x0.q = "-1";
        }
        this.J1 = z2;
        int iOrdinal = this.B1.a().ordinal();
        int i = 2;
        if (iOrdinal == 0) {
            this.I0.setImageResource(di0.install_unkown);
            boolean z3 = this.J1;
            TextView textView = this.K0;
            ApkInfo apkInfo = this.k1;
            if (z3) {
                textView.setText(getString(ck0.app_store_new_manualtest_version, wa0.F(apkInfo.h), this.H1));
            } else {
                textView.setText(getString(ck0.app_store_new_version, wa0.F(apkInfo.h), this.H1));
            }
            ViewTreeObserver viewTreeObserver = this.K0.getViewTreeObserver();
            qk qkVar = new qk(i);
            qkVar.g = this;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnPreDrawListener(qkVar);
            this.K0.setVisibility(0);
            this.H0.setVisibility(8);
            String string = getString(ck0.new_vertion_found, str3);
            if (!TextUtils.isEmpty(this.I1)) {
                string = this.I1;
            }
            this.I0.setVisibility(0);
            getResources().getDimensionPixelSize(th0.scan_ok_icon_width);
            R(string);
            T(2);
            InstallFlowAnalytics installFlowAnalytics = this.x0;
            installFlowAnalytics.o = "C2";
            installFlowAnalytics.q = "3";
        } else if (iOrdinal == 1) {
            this.I0.setImageResource(di0.install_unkown);
            boolean z4 = this.J1;
            TextView textView2 = this.K0;
            if (z4) {
                textView2.setText(getString(ck0.app_store_same_manualtest_version));
            } else {
                textView2.setText(getString(ck0.app_store_same_version));
            }
            if (ae0.b(this.F1, this.x2)) {
                if (this.J1) {
                    OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
                    Uri uri = nc0.a;
                    if (oPlusPackageInstallerActivity.getSharedPreferences("rom_update", 0).getInt("personally_test_switch", 0) == 1) {
                        InstallFlowAnalytics installFlowAnalytics2 = this.x0;
                        installFlowAnalytics2.o = "D1";
                        installFlowAnalytics2.q = "2";
                        t();
                        if (this.y1) {
                            W();
                        }
                    }
                }
                InstallFlowAnalytics installFlowAnalytics3 = this.x0;
                installFlowAnalytics3.o = "D1";
                installFlowAnalytics3.q = "2";
                t();
                if (this.y1) {
                    this.K0.setVisibility(8);
                }
            } else {
                InstallFlowAnalytics installFlowAnalytics4 = this.x0;
                installFlowAnalytics4.o = "D1";
                installFlowAnalytics4.q = "2";
                t();
                if (this.y1) {
                    W();
                }
            }
        } else if (iOrdinal == 2) {
            InstallFlowAnalytics installFlowAnalytics5 = this.x0;
            installFlowAnalytics5.q = "1";
            installFlowAnalytics5.o = "D2";
            if (TextUtils.isEmpty("1")) {
                this.x0.q = "0";
            }
            if (!u30.F(this)) {
                this.x0.q = "-2";
            }
            t();
            if (this.y1) {
                this.K0.setVisibility(8);
            }
        } else if (iOrdinal == 3) {
            InstallFlowAnalytics installFlowAnalytics6 = this.x0;
            installFlowAnalytics6.o = "D2";
            if (TextUtils.isEmpty(installFlowAnalytics6.q)) {
                this.x0.q = "0";
            }
            if (!u30.F(this)) {
                this.x0.q = "-2";
            }
            t();
            if (this.y1) {
                this.K0.setVisibility(8);
            }
        }
        if (this.Y0.getVisibility() == 0) {
            this.Y0.requestFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x019a A[EDGE_INSN: B:59:0x019a->B:61:0x01af BREAK  A[LOOP:5: B:20:0x00ab->B:27:0x010d]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Set] */
    public final void J() {
        ta0 ta0VarA;
        int i;
        String str;
        int i2;
        int i3;
        zb0 zb0Var;
        boolean z;
        String str2;
        String str3;
        String str4 = this.x2;
        PackageInfo packageInfo = this.N;
        ta0 ta0Var = new ta0(0);
        ta0Var.c = -1;
        if (Settings.Global.getInt(getContentResolver(), "device_provisioned", 0) != 0) {
            if (packageInfo == null) {
                ta0VarA = ta0Var.a();
                break;
            }
            Uri uri = nc0.a;
            this.u0 = getSharedPreferences("rom_update", 0).getStringSet("caller_install", null);
            Set<String> stringSet = getSharedPreferences("rom_update", 0).getStringSet("bind_install", null);
            this.v0 = stringSet;
            Set set = this.u0;
            if (set == null || stringSet == null || !set.contains(str4) || !this.v0.contains(packageInfo.packageName)) {
                String str5 = packageInfo.packageName;
                int i4 = packageInfo.versionCode;
                HashSet hashSet = lc0.a;
                Set<String> stringSet2 = getSharedPreferences("rom_update", 0).getStringSet("install_notInstall", null);
                if (stringSet2 == null || stringSet2.isEmpty()) {
                    stringSet2 = lc0.a;
                }
                Iterator<String> it = stringSet2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String next = it.next();
                        if ("silent".equals(lc0.b(next)) && lc0.c(next, str4, str5, i4)) {
                            HashMap map = new HashMap();
                            map.put("caller_install", str4);
                            map.put("bind_install", str5);
                            map.put("reason", next);
                            u30.K(this, "PI_install_prevent_bindapp", map);
                            jc0.a("App was forbidden to install, rules:" + next + ",callerApp:" + str4 + ",installApp:" + str5);
                            jc0.f("OppoRomAppFilterRules checked failed");
                            ta0Var.b = true;
                            ta0Var.d = true;
                            ta0VarA = ta0Var.a();
                        }
                    } else {
                        Set<String> stringSet3 = getSharedPreferences("rom_update", 0).getStringSet("black", null);
                        Set<String> stringSet4 = getSharedPreferences("rom_update", 0).getStringSet("black_bind", null);
                        String str6 = packageInfo.packageName;
                        if ((str6 == null || stringSet3 == null || !stringSet3.contains(str6)) && (str4 == null || stringSet4 == null || !stringSet4.contains(str4))) {
                            if (!C2.contains(packageInfo.packageName)) {
                                ta0VarA = ta0Var.a();
                                break;
                            }
                            String str7 = Build.BRAND;
                            String str8 = "OPPO".equalsIgnoreCase(str7) ? "oplus" : "REALME".equalsIgnoreCase(str7) ? "heytap" : "oneplus";
                            String str9 = packageInfo.packageName;
                            if (str9 != null && !str9.contains(str8)) {
                                jc0.f("forbid install account applications of non-corresponding brands");
                                ta0Var.b = true;
                                ta0Var.c = 5;
                                ta0VarA = ta0Var.a();
                                break;
                            }
                            ta0VarA = ta0Var.a();
                            break;
                        }
                        jc0.a("blacklist app cannot install");
                        int i5 = (!this.r1 || "com.heytap.market".equals(this.x2)) ? 6 : 5;
                        ta0Var.b = true;
                        ta0Var.c = i5;
                        ta0VarA = ta0Var.a();
                    }
                }
            } else {
                jc0.b("PackageInstaller", "prevent bind app to install,details:packageInfo.packageName:" + packageInfo.packageName + ",callingPackage:" + str4);
                HashMap map2 = new HashMap();
                map2.put("caller_install", str4);
                map2.put("bind_install", packageInfo.packageName);
                u30.K(this, "PI_install_prevent_bindapp", map2);
                ta0Var.b = true;
                ta0Var.d = true;
                ta0VarA = ta0Var.a();
            }
            break;
        }
        jc0.f("prevent installation in boot wizard process");
        ta0Var.b = true;
        ta0Var.d = true;
        ta0VarA = ta0Var.a();
        jc0.a("got result " + ta0VarA);
        if (ta0VarA.b) {
            int i6 = ta0VarA.c;
            if (i6 != -1) {
                S(i6);
            }
            if (ta0VarA.d) {
                v();
                return;
            }
            return;
        }
        Bundle bundle = this.P1;
        String str10 = this.N.packageName;
        Context applicationContext = getApplicationContext();
        Uri uri2 = nc0.a;
        ?? stringSet5 = applicationContext.getSharedPreferences("rom_update", 0).getStringSet("apk_incompatible", null);
        if (stringSet5 == 0) {
            stringSet5 = new HashSet();
            Iterator it2 = oj.i.iterator();
            while (it2.hasNext()) {
                stringSet5.add((String) it2.next());
            }
        }
        HashSet<zb0> hashSet2 = new HashSet();
        Iterator it3 = stringSet5.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            String str11 = (String) it3.next();
            zb0 zb0Var2 = new zb0();
            String[] strArrSplit = str11.split("#");
            if (strArrSplit.length != 3 || (str2 = strArrSplit[0]) == null || (str3 = strArrSplit[1]) == null || strArrSplit[2] == null) {
                zb0Var2.a = null;
                zb0Var2.b = 0;
                zb0Var2.c = 0;
            } else {
                zb0Var2.a = str2;
                zb0Var2.b = Integer.parseInt(str3);
                zb0Var2.c = strArrSplit[2].equals("appstore") ? 1 : 2;
            }
            if (zb0Var2.a != null) {
                hashSet2.add(zb0Var2);
            }
        }
        HashSet<zb0> hashSet3 = new HashSet();
        for (zb0 zb0Var3 : hashSet2) {
            if (zb0Var3.b <= OplusBuild.getOplusOSVERSION()) {
                zb0Var = null;
                for (zb0 zb0Var4 : hashSet3) {
                    if (zb0Var3.a.equals(zb0Var4.a) && zb0Var3.b > zb0Var4.b) {
                        zb0Var = zb0Var4;
                    }
                }
                z = true;
            } else {
                zb0Var = null;
                z = false;
            }
            if (z && zb0Var != null) {
                hashSet3.remove(zb0Var);
                hashSet3.add(zb0Var3);
            } else if (z) {
                hashSet3.add(zb0Var3);
            }
        }
        Iterator it4 = hashSet3.iterator();
        while (true) {
            if (it4.hasNext()) {
                zb0 zb0Var5 = (zb0) it4.next();
                String str12 = zb0Var5.a;
                i = zb0Var5.c;
                if (str12.equals(str10)) {
                    if (bundle == null || !bundle.containsKey("OplusAppCompatibilityToken")) {
                        break;
                    }
                    String[] strArrSplit2 = bundle.get("OplusAppCompatibilityToken").toString().split(",");
                    if (strArrSplit2.length == 2 && (str = strArrSplit2[0]) != null && strArrSplit2[1] != null) {
                        try {
                            i2 = Integer.parseInt(str);
                            try {
                                i3 = Integer.parseInt(strArrSplit2[1]);
                            } catch (NumberFormatException e) {
                                e = e;
                                e.printStackTrace();
                                i3 = 0;
                            }
                        } catch (NumberFormatException e2) {
                            e = e2;
                            i2 = 0;
                        }
                        if (OplusBuild.getOplusOSVERSION() < i2 || i3 < zb0Var5.b) {
                            break;
                            break;
                        }
                        break;
                    }
                }
            }
            i = 0;
            break;
        }
        this.O1 = i;
        if (i != 0) {
            if (i == 1) {
                S(16);
                return;
            } else {
                if (i != 2) {
                    return;
                }
                S(17);
                return;
            }
        }
        OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
        String str13 = this.x2;
        String str14 = this.k1.j;
        int iA = x5.a(oPlusPackageInstallerActivity);
        if (iA == 0) {
            iA = "com.heytap.market".equals(str13) ? 5 : "com.oplus.appdetail".equals(str14) ? 6 : 0;
        }
        this.W1 = iA;
        if (iA == 0 && !this.f0) {
            this.U1 = true;
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity2 = this.F1;
            this.e0 = !(oPlusPackageInstallerActivity2.getSharedPreferences("rom_update", 0).getInt("appdetail_finish_page_switch", 1) == 1) ? false : !x5.e(oPlusPackageInstallerActivity2).isEmpty();
            this.V1 = this.k1.j + System.currentTimeMillis();
            this.q1 = (!this.U || this.V) && this.p1 && this.e0;
        }
        jc0.g("PackageInstaller", "startAppdetail: " + this.U1 + " reason: " + this.W1);
        if (!this.e0) {
            r();
        }
        if (!this.U1) {
            V();
            return;
        }
        try {
            startActivityForResult(x5.c(this.F1, this.k1, this.l1, this.x2, this.e2, this.k0, this.o0, this.o1, Boolean.valueOf(this.q1), this.g0, this.N.requestedPermissions, this.X, this.V1), 2);
        } catch (Exception e3) {
            jc0.d("PackageInstaller", "start AppDetail fail: " + e3.getMessage());
            V();
        }
    }

    public final void K(Uri uri) {
        PackageInfo packageInfo;
        this.k0 = uri;
        String scheme = uri.getScheme();
        scheme.getClass();
        int i = 3;
        if (scheme.equals("package")) {
            try {
                this.N = this.L.getPackageInfo(uri.getSchemeSpecificPart(), 12288);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (this.N == null) {
                jc0.i("PackageInstaller", "Requested package " + scheme + " not available. Discontinuing installation");
                S(1);
                Q(-2);
                InstallFlowAnalytics installFlowAnalytics = this.x0;
                installFlowAnalytics.n(128, true);
                installFlowAnalytics.j = SystemClock.elapsedRealtime();
                this.x0.o((byte) 3);
                M(1);
                return;
            }
        } else {
            if (!scheme.equals("file")) {
                jc0.i("PackageInstaller", "Unsupported scheme ".concat(scheme));
                Q(-3);
                this.x0.o((byte) 1);
                finish();
                return;
            }
            jc0.b("PackageInstaller", "mIsFile = " + this.T);
            if (this.T) {
                sa0 sa0Var = new sa0(this);
                this.c2 = sa0Var;
                sa0Var.execute(uri);
                return;
            }
            if (this.g0 == Integer.MIN_VALUE && !oj.j.contains(this.x2)) {
                new ra0(this).execute(uri);
                return;
            }
            this.x0.n(16, true);
            try {
                PackageParser.Package packageO = wa0.o(new File(uri.getPath()));
                if (packageO != null) {
                    PackageInfo packageInfoGeneratePackageInfo = PackageParser.generatePackageInfo(packageO, (int[]) null, 4096, 0L, 0L, (Set) null, FrameworkPackageUserState.DEFAULT);
                    this.N = packageInfoGeneratePackageInfo;
                    this.P1 = packageO.mAppMetaData;
                    if (packageInfoGeneratePackageInfo == null) {
                        jc0.i("PackageInstaller", "Parse error when generate packageInfo. Discontinuing installation");
                        S(1);
                        Q(-2);
                        return;
                    }
                }
            } catch (PackageParser.PackageParserException e) {
                String message = e.getMessage();
                jc0.i("PackageInstaller", "Parse error when parsing manifest. Discontinuing installation" + message);
                int i2 = (!this.r1 || "com.heytap.market".equals(this.x2)) ? 6 : 5;
                if (message.contains("Requires newer sdk")) {
                    i2 = 9;
                }
                S(i2);
                Q(-2);
                InstallFlowAnalytics installFlowAnalytics2 = this.x0;
                installFlowAnalytics2.n(128, true);
                installFlowAnalytics2.j = SystemClock.elapsedRealtime();
                this.x0.o((byte) 2);
                M(2);
                return;
            }
        }
        na0 na0Var = new na0(i);
        na0Var.g = this;
        VarHandle.storeStoreFence();
        q70.a(na0Var);
        ApkInfo apkInfoA = wa0.A(this, this.k0.getPath());
        this.k1 = apkInfoA;
        if (apkInfoA == null && (packageInfo = this.N) != null) {
            String str = packageInfo.packageName;
            ApkInfo apkInfo = new ApkInfo(R.drawable.sym_def_app_icon, "", str, packageInfo.versionName, packageInfo.versionCode, str, 1024L);
            this.k1 = apkInfo;
            apkInfoA = apkInfo;
        }
        if (apkInfoA == null) {
            Toast.makeText(this, "Parse apk file failed !", 0).show();
            finish();
            return;
        }
        apkInfoA.m = wa0.a(this.F1, apkInfoA.l);
        InstallFlowAnalytics installFlowAnalytics3 = this.x0;
        installFlowAnalytics3.n(128, true);
        installFlowAnalytics3.j = SystemClock.elapsedRealtime();
        PackageInfo packageInfo2 = this.N;
        if (packageInfo2 != null) {
            this.n1 = !wa0.v(this, packageInfo2.packageName);
            this.G1 = this.N.packageName;
        }
        boolean z = this.n1;
        this.m1 = !z ? 1 : 0;
        if (z) {
            J();
            return;
        }
        int iT = wa0.t(this.F1, this.k1.j);
        String strR = wa0.r(this.F1, this.k1.j);
        ApkInfo apkInfo2 = this.k1;
        int i3 = apkInfo2.k;
        String str2 = apkInfo2.i;
        jc0.a("currentVersionCode:" + iT + ",apkVersioncode:" + i3);
        if (i3 == iT && strR != null && strR.equals(str2)) {
            S(7);
        } else if (i3 < iT) {
            S(8);
        } else {
            J();
        }
    }

    public final void L() {
        if (this.N != null) {
            na0 na0Var = new na0(1);
            na0Var.g = this;
            VarHandle.storeStoreFence();
            new Thread(na0Var).start();
        }
        M(5);
        v();
    }

    public final void M(int i) {
        String[] strArrM = wa0.m();
        String strValueOf = this.o1 ? String.valueOf(1) : String.valueOf(0);
        HashMap map = new HashMap();
        ApkInfo apkInfo = this.k1;
        if (apkInfo != null) {
            map.put("app_name", new String(apkInfo.h.getBytes(Charset.forName("UTF-8")), Charset.forName("UTF-8")));
            map.put("app_pkg", this.k1.j);
        } else {
            map.put("app_name", "");
            map.put("app_pkg", "");
        }
        map.put("caller_name", this.l1.g);
        map.put("caller_pkg", this.l1.f);
        map.put("install_type", String.valueOf(this.m1));
        map.put("result", String.valueOf(i));
        map.put("date", strArrM[0]);
        map.put("time", strArrM[1]);
        map.put("auto_del_apk", strValueOf);
        map.put("channel_pkg", "");
        map.put("channel_name", "");
        map.put("channel_apk_del", String.valueOf(0));
        map.put("channel_uninstall", String.valueOf(0));
        if (i == 5) {
            map.put("toinstall", "+" + this.x0.o);
        } else if (i == 6) {
            map.put("toinstall", "");
        } else {
            map.put("toinstall", this.x0.o);
        }
        map.put("scan_result", this.x0.p);
        map.put("version", this.x0.q);
        map.put("risk", this.x0.r);
        map.put("virus", this.x0.s);
        map.put("login_windows", this.x0.t);
        map.put("select", this.x0.u);
        map.put("login_result", this.x0.v);
        map.put("vcode", String.valueOf(wa0.t(this.F1, "com.android.packageinstaller")));
        map.put("all_time", String.valueOf(System.currentTimeMillis() - this.o2));
        map.put("scan_time", String.valueOf(this.n2));
        if (!TextUtils.isEmpty(this.x0.w)) {
            map.put("market_app", this.x0.w);
        }
        if (!TextUtils.isEmpty(this.x0.x)) {
            map.put("market_app_select", this.x0.x);
        }
        map.put("stuck", this.x0.y);
        map.put("have_icon", "1");
        map.put("personally_test", this.J1 ? "1" : "0");
        map.put("oppo_authorized", "0");
        map.put("jump_appdetail", String.valueOf(this.W1));
        map.put("appdetail_result", String.valueOf(this.X1));
        map.put("go_old_process", String.valueOf(this.b0));
        u30.K(this, "PI_install_from", map);
    }

    public final void N() {
        if (this.k1 == null || this.x2 == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coloros.securityguard", "com.coloros.securityguard.communication.SecurityBroadcastReciever"));
        intent.setAction("com.coloros.security.BROADCAST_SECURITY");
        intent.putExtra("type", !this.w1 ? 1 : 0);
        boolean z = this.w1;
        ApkInfo apkInfo = this.k1;
        if (z) {
            intent.putExtra("identify", apkInfo.h);
            intent.putExtra("detail", this.N0.getText());
        } else {
            intent.putExtra("identify", apkInfo.h);
            intent.putExtra("detail", this.x2);
        }
        sendBroadcast(intent);
        jc0.a("sendRiskBroadcast mHasVirus:" + this.w1 + ",identify:" + this.k1.h + ",callingPkgName:" + this.x2);
    }

    public final void O(String str, String str2, String str3, String str4, String str5, String str6, HashMap map) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6) || map.size() == 0) {
            return;
        }
        SourceInfo sourceInfo = this.l1;
        map.put(str, sourceInfo != null ? sourceInfo.f : "");
        SourceInfo sourceInfo2 = this.l1;
        map.put(str2, sourceInfo2 != null ? sourceInfo2.g : "");
        PackageInfo packageInfo = this.N;
        map.put(str3, packageInfo != null ? packageInfo.packageName : "");
        map.put(str4, this.N != null ? new String(this.k1.h.getBytes(Charset.forName("UTF-8")), Charset.forName("UTF-8")) : "");
        PackageInfo packageInfo2 = this.N;
        map.put(str5, packageInfo2 != null ? packageInfo2.versionName : "");
        u30.K(this, str6, map);
    }

    public final void P(HashMap map) {
        if (TextUtils.isEmpty("unknown_source_info_channel_pkg") || TextUtils.isEmpty("unknown_source_info_channel_name") || TextUtils.isEmpty("PI_unknown_source_info") || map.size() == 0) {
            return;
        }
        SourceInfo sourceInfo = this.l1;
        map.put("unknown_source_info_channel_pkg", sourceInfo != null ? sourceInfo.f : "");
        SourceInfo sourceInfo2 = this.l1;
        map.put("unknown_source_info_channel_name", sourceInfo2 != null ? sourceInfo2.g : "");
        u30.K(this, "PI_unknown_source_info", map);
    }

    public final void Q(int i) {
        Intent intent = new Intent();
        intent.putExtra("android.intent.extra.INSTALL_RESULT", i);
        setResult(i == 1 ? -1 : 1, intent);
    }

    public final void R(String str) {
        this.J0.setText(str);
    }

    public final void S(int i) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        try {
            removeDialog(i);
            showDialog(i);
        } catch (Exception e) {
            jc0.c("showDialogInner error: " + e.getMessage());
        }
    }

    public final void T(int i) {
        this.Q0.setVisibility(8);
        ArrayList arrayList = this.z0;
        if (i == 0) {
            this.a1.setVisibility(8);
            this.b1.setVisibility(0);
            this.c1.setVisibility(8);
            this.d1.setVisibility(8);
            this.g1.setVisibility(8);
            this.i1.setVisibility(8);
            this.j1.setVisibility(8);
            arrayList.add(this.h1);
            return;
        }
        if (i == 1) {
            this.a1.setVisibility(8);
            this.b1.setVisibility(8);
            this.c1.setVisibility(0);
            this.d1.setVisibility(8);
            this.g1.setVisibility(8);
            this.i1.setVisibility(8);
            this.j1.setVisibility(8);
            return;
        }
        if (i == 2) {
            W();
            this.a1.setVisibility(8);
            this.b1.setVisibility(8);
            this.c1.setVisibility(8);
            this.d1.setVisibility(0);
            HashMap map = new HashMap();
            map.put("new_and_old_install_button_time", "1");
            O("new_and_old_install_button_channel_pkg", "new_and_old_install_button_channel_name", "new_and_old_install_button_app_pkg", "new_and_old_install_button_app_name", "new_and_old_install_button_app_version", "PI_button_choose_info", map);
            this.g1.setVisibility(8);
            this.i1.setVisibility(8);
            this.j1.setVisibility(8);
            arrayList.add(this.Y0);
            return;
        }
        if (i == 3) {
            this.a1.setVisibility(0);
            this.b1.setVisibility(8);
            this.c1.setVisibility(8);
            this.d1.setVisibility(8);
            this.g1.setVisibility(0);
            this.i1.setVisibility(8);
            this.j1.setVisibility(8);
            arrayList.add(this.g1);
            arrayList.add(this.i1);
            arrayList.add(this.j1);
            return;
        }
        if (i == 4) {
            this.a1.setVisibility(0);
            this.b1.setVisibility(8);
            this.c1.setVisibility(8);
            this.d1.setVisibility(8);
            this.g1.setVisibility(8);
            this.i1.setVisibility(0);
            this.j1.setVisibility(8);
            arrayList.add(this.g1);
            arrayList.add(this.i1);
            arrayList.add(this.j1);
            return;
        }
        if (i != 5) {
            return;
        }
        this.a1.setVisibility(0);
        this.b1.setVisibility(8);
        this.c1.setVisibility(8);
        this.d1.setVisibility(8);
        this.g1.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(0);
        arrayList.add(this.g1);
        arrayList.add(this.i1);
        arrayList.add(this.j1);
    }

    public final void U() {
        HashMap map = new HashMap();
        map.put("button_type", "install_button");
        O("button_choose_info_channel_pkg", "button_choose_info_channel_name", "button_choose_info_app_pkg", "button_choose_info_app_name", "button_choose_info_app_version", "PI_button_choose_info", map);
        if (!this.C0) {
            return;
        }
        InstallFlowAnalytics installFlowAnalytics = this.x0;
        installFlowAnalytics.n(256, true);
        installFlowAnalytics.k = SystemClock.elapsedRealtime();
        int i = this.j0;
        if (i != -1) {
            if (this.i0) {
                this.M.setPermissionsResult(i, true);
                this.A1 = true;
                finish();
                return;
            }
            jc0.g("PackageInstaller", "Disallow third app install by session, installer will perform this action");
        }
        jc0.f("start install process");
        this.o2 = System.currentTimeMillis();
        int intExtra = getIntent().getIntExtra("EXTRA_STAGED_SESSION_ID", 0);
        Intent intent = new Intent();
        intent.setData(this.k0);
        intent.setClassName("com.android.packageinstaller", "com.android.packageinstaller.oplus.InstallAppProgress");
        intent.putExtra("com.android.packageinstaller.extras.install_flow_analytics", this.x0);
        intent.putExtra("STAGING_ROUTE", this.U);
        intent.putExtra("isFileFromRealPath", this.V);
        intent.putExtra("delete_apk", this.o1);
        intent.putExtra("installFlags", this.S);
        intent.putExtra("oppo_authorized", false);
        intent.putExtra("shop_package", this.G1);
        int i2 = this.h0;
        if (i2 != -1) {
            intent.putExtra("pre_session", i2);
        }
        if (!TextUtils.isEmpty(this.i2)) {
            intent.putExtra("suggest", this.i2);
        }
        String[] strArr = ae0.a;
        Bundle bundle = new Bundle();
        List listAsList = Arrays.asList(ae0.a);
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i3 >= arrayList.size()) {
                bundle.putLong("accept", 0L);
                bundle.putLong("reject", 0L);
                bundle.putLong("prompt", 0L);
                PackageInfo packageInfo = this.N;
                if (packageInfo != null) {
                    OppoPackageInstallerReceiver.b.put(packageInfo.packageName, bundle);
                }
                Uri uri = this.l0;
                if (uri != null) {
                    intent.putExtra("android.intent.extra.ORIGINATING_URI", uri);
                }
                Uri uri2 = this.m0;
                if (uri2 != null) {
                    intent.putExtra("android.intent.extra.REFERRER", uri2);
                }
                int i4 = this.n0;
                if (i4 != -1) {
                    intent.putExtra("android.intent.extra.ORIGINATING_UID", i4);
                }
                if (this.d2.getBooleanExtra("android.intent.extra.RETURN_RESULT", false)) {
                    intent.putExtra("android.intent.extra.RETURN_RESULT", true);
                    intent.addFlags(33554432);
                }
                if ((this.d2.getFlags() & 33554432) != 0) {
                    intent.addFlags(33554432);
                }
                intent.putExtra("oplus_extra_pid", this.v2);
                intent.putExtra("oplus_extra_uid", this.w2);
                intent.putExtra("oplus_extra_pkg_name", this.x2);
                intent.putExtra("oplus_extra_debug_info", this.y2);
                intent.putExtra("source_info", this.l1);
                intent.putExtra("install_type", this.m1);
                intent.putExtra("fileFromRealPath", this.W);
                intent.putExtra("oppo_market", this.r1);
                intent.putExtra("channel_pkg", (String) null);
                intent.putExtra("hasVirus", this.w1);
                intent.putExtra("install_start_time", this.o2);
                intent.putExtra("install_scan_time", this.n2);
                intent.putExtra("install_click_button_time", System.currentTimeMillis());
                intent.putExtra("personally_test", this.J1);
                intent.putExtra("apk_info", this.k1);
                intent.putExtra("android.intent.extra.REPLACING", !this.n1);
                intent.putExtra("jump_appdetail", this.W1);
                intent.putExtra("appdetail_result", this.X1);
                intent.putExtra("go_old_process", this.b0);
                intent.putExtra("install_id", this.V1);
                if (intExtra > 0) {
                    intent.putExtra("EXTRA_STAGED_SESSION_ID", intExtra);
                }
                this.A0.getClass();
                this.S1.getClass();
                boolean z = this.p2;
                if (z) {
                    intent.putExtra("vpn_enabled", z);
                }
                intent.putExtra("android.content.pm.extra.SESSION_ID", this.j0);
                intent.putExtra("isBackupInstall", this.f0);
                startActivity(intent);
                this.A1 = true;
                finish();
                return;
            }
            if (listAsList.indexOf(arrayList.get(i3)) >= 0) {
                throw null;
            }
            i3++;
        }
    }

    public final void V() {
        String str;
        String str2;
        String string;
        String strB;
        this.E0.a(this.k1, this.l1, false, 0);
        PackageInfo packageInfo = this.N;
        if (packageInfo != null && (str = packageInfo.packageName) != null && (str2 = this.x2) != null) {
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
            int i = packageInfo.versionCode;
            HashSet hashSet = lc0.a;
            Uri uri = nc0.a;
            Set<String> stringSet = oPlusPackageInstallerActivity.getSharedPreferences("rom_update", 0).getStringSet("install_notInstall", null);
            if (stringSet == null || stringSet.isEmpty()) {
                stringSet = lc0.a;
            }
            Iterator<String> it = stringSet.iterator();
            while (true) {
                string = "";
                if (!it.hasNext()) {
                    strB = "";
                    break;
                }
                String next = it.next();
                strB = lc0.b(next);
                if (!"silent".equals(strB) && lc0.c(next, str2, str, i)) {
                    HashMap map = new HashMap();
                    map.put("caller_install", str2);
                    map.put("bind_install", str);
                    map.put("reason", next);
                    u30.K(oPlusPackageInstallerActivity, "PI_install_prevent_bindapp", map);
                    jc0.a("App was forbidden to install, rules:" + next + ",callerApp:" + str2 + ",installApp:" + str);
                    break;
                }
            }
            this.g2 = strB;
            this.f2 = !TextUtils.isEmpty(strB);
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity2 = this.F1;
            PackageInfo packageInfo2 = this.N;
            String str3 = packageInfo2.packageName;
            int i2 = packageInfo2.versionCode;
            Uri uri2 = nc0.a;
            Set<String> stringSet2 = oPlusPackageInstallerActivity2.getSharedPreferences("rom_update", 0).getStringSet("install_tips", null);
            if (stringSet2 != null && !stringSet2.isEmpty()) {
                Iterator<String> it2 = stringSet2.iterator();
                while (it2.hasNext()) {
                    String[] strArrSplit = it2.next().split("#");
                    if (strArrSplit.length >= 4 && strArrSplit[2].equals(str3)) {
                        String[] strArrSplit2 = strArrSplit[1].split(",");
                        if (strArrSplit2.length >= 2) {
                            int i3 = Integer.parseInt(strArrSplit2[0]);
                            int i4 = Integer.parseInt(strArrSplit2[1]);
                            if (i4 == -1) {
                                i4 = Integer.MAX_VALUE;
                            }
                            if (i2 >= i3 && i2 <= i4) {
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append(strArrSplit[0]);
                                stringBuffer.append("#");
                                stringBuffer.append(strArrSplit[3]);
                                string = stringBuffer.toString();
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            this.h2 = string;
        }
        if (u30.F(this)) {
            this.D1 = false;
            na0 na0Var = new na0(5);
            na0Var.g = this;
            VarHandle.storeStoreFence();
            new Thread(na0Var).start();
        }
        t();
    }

    public final void W() {
        String strE = nc0.e(this.F1, "type_install_tip");
        String strE2 = nc0.e(this.F1, "type_shop_button");
        String strE3 = nc0.e(this.F1, "type_continue_install");
        if (!TextUtils.isEmpty(strE)) {
            this.K0.setText(strE);
        }
        if (!TextUtils.isEmpty(strE2)) {
            this.Y0.setText(strE2);
            this.S0.setText(strE2);
        }
        if (TextUtils.isEmpty(strE3)) {
            return;
        }
        this.Z0.setText(strE3);
        this.R0.setText(strE3);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1 && i2 == -1) {
            this.t0 = true;
            this.q0.noteOpNoThrow(AppOpsManager.permissionToOpCode("android.permission.REQUEST_INSTALL_PACKAGES"), this.n0, this.p0, this.s0, "Successfully started package installation activity");
            DialogFragment dialogFragment = (DialogFragment) getFragmentManager().findFragmentByTag("dialog");
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
            K(this.k0);
            return;
        }
        if (i != 2) {
            finish();
            return;
        }
        jc0.b("PackageInstaller", "return from appdetail reason:" + i2);
        if (i2 == 0) {
            x5.g(this.F1, this.Y, this.Y.getInt("count_canceled_by_app_detail", 0) + 1, false);
            this.X1 = 3;
            V();
            return;
        }
        if (i2 != 100) {
            if (i2 == 200) {
                this.X1 = 2;
                onBackPressed();
                return;
            } else {
                this.X1 = 3;
                M(4);
                finish();
                return;
            }
        }
        this.Z = intent.getBooleanExtra("oplus_extra_select_market_install", false);
        this.a0 = intent.getBooleanExtra("oplus_extra_need_verification", true);
        this.b0 = intent.getBooleanExtra("oplus_extra_execute_old_process", true);
        jc0.b("PackageInstaller", "mInstalledByMarket: " + this.Z + "\tmInstallNeedVerification: " + this.a0 + "\tmGoOldProcess: " + this.b0);
        if (this.q1) {
            this.o1 = intent.getBooleanExtra("oplus_extra_delete_apk_switch", false);
            jc0.b("PackageInstaller", "mAutoDeleteApk: " + this.o1);
            boolean z = this.o1;
            SharedPreferences sharedPreferences = getSharedPreferences("user_autodelete", 0);
            boolean z2 = sharedPreferences.getBoolean("DONE", false);
            sharedPreferences.edit().putBoolean("AUTO_DELETE", z).apply();
            if (!z2) {
                sharedPreferences.edit().putBoolean("DONE", true).apply();
            }
        }
        if (this.Z) {
            this.X1 = 1;
            M(5);
            finish();
        } else {
            this.X1 = 0;
            if (this.d0 < 10004) {
                V();
            } else {
                this.c0 = true;
                B();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        try {
            int i = this.j0;
            if (i != -1) {
                this.M.setPermissionsResult(i, false);
            }
            this.x0.o((byte) 5);
            M(6);
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ej0.btn_still_install || id == ej0.ok_button) {
            U();
            return;
        }
        if (id == ej0.btn_allow_once) {
            this.D0.setVisibility(8);
            B();
            HashMap map = new HashMap();
            map.put("button_type", "continue_install_button");
            O("app_store_and_continue_install_button_channel_pkg", "app_store_and_continue_install_button_channel_name", "app_store_and_continue_install_button_app_pkg", "app_store_and_continue_install_button_app_name", "app_store_and_continue_install_button_app_version", "PI_button_choose_info", map);
            return;
        }
        int i = 0;
        if (id == ej0.btn_app_store_safe) {
            if (this.N != null) {
                na0 na0Var = new na0(i);
                na0Var.g = this;
                VarHandle.storeStoreFence();
                new Thread(na0Var).start();
            }
            HashMap map2 = new HashMap();
            map2.put("button_type", "app_store_install_button");
            O("app_store_and_continue_install_button_channel_pkg", "app_store_and_continue_install_button_channel_name", "app_store_and_continue_install_button_app_pkg", "app_store_and_continue_install_button_app_name", "app_store_and_continue_install_button_app_version", "PI_button_choose_info", map2);
            M(5);
            v();
            return;
        }
        if (id == ej0.btn_install_new_version) {
            if (this.N != null) {
                na0 na0Var2 = new na0(i);
                na0Var2.g = this;
                VarHandle.storeStoreFence();
                new Thread(na0Var2).start();
            }
            HashMap map3 = new HashMap();
            map3.put("button_type", "install_new_version_button");
            O("new_and_old_install_button_channel_pkg", "new_and_old_install_button_channel_name", "new_and_old_install_button_app_pkg", "new_and_old_install_button_app_name", "new_and_old_install_button_app_version", "PI_button_choose_info", map3);
            M(5);
            v();
            return;
        }
        if (id == ej0.btn_app_store_ad) {
            L();
            return;
        }
        if (id == ej0.appstore_bottom_button_jump) {
            InstallFlowAnalytics installFlowAnalytics = this.x0;
            installFlowAnalytics.x = "A2";
            String str = installFlowAnalytics.o;
            wq wqVar = m20.d;
            if (wqVar == null) {
                wqVar = new wq();
                wqVar.a = this;
                m20.d = wqVar;
            }
            wqVar.b(str);
            M(5);
            v();
            return;
        }
        if (id == ej0.safecenter_bottom_button_jump) {
            this.x0.x = "B2";
            startActivity(new Intent("oplus.intent.action.PHONE_MANAGER_MAIN_ACTIVITY"));
            M(7);
            finish();
            return;
        }
        if (id == ej0.btn_continue_install_old) {
            this.q2 = true;
            this.I0.setVisibility(8);
            this.d1.setVisibility(8);
            t();
            if (this.y1) {
                this.K0.setVisibility(8);
            }
            HashMap map4 = new HashMap();
            map4.put("button_type", "install_old_version_button");
            O("new_and_old_install_button_channel_pkg", "new_and_old_install_button_channel_name", "new_and_old_install_button_app_pkg", "new_and_old_install_button_app_name", "new_and_old_install_button_app_version", "PI_button_choose_info", map4);
            return;
        }
        if (id == ej0.btn_continue_install_ad || id == ej0.btn_continue_install_ad_white || id == ej0.btn_continue_install) {
            this.D0.setVisibility(8);
            B();
            return;
        }
        if (id == ej0.btn_exit_install || id == ej0.btn_exit_install_ad || id == ej0.btn_delete_apk) {
            M(6);
            if (!this.U || this.V) {
                S(15);
                return;
            } else {
                finish();
                return;
            }
        }
        if (id == ej0.btn_safe_install) {
            L();
            return;
        }
        if (id == ej0.appstore_bottom_button_continue || id == ej0.safecenter_bottom_button_continue) {
            this.M0.setVisibility(8);
            boolean zEquals = "A".equals(this.x0.w);
            InstallFlowAnalytics installFlowAnalytics2 = this.x0;
            if (zEquals) {
                installFlowAnalytics2.x = "A1";
            } else {
                installFlowAnalytics2.x = "B1";
            }
            this.K0.setGravity(17);
            this.K0.setVisibility(8);
            this.b1.setVisibility(8);
            this.c1.setVisibility(8);
            this.a1.setVisibility(8);
            s();
            return;
        }
        if (id == ej0.btn_incompatible_jump_to_appstore) {
            HashMap map5 = new HashMap();
            PackageInfo packageInfo = this.N;
            map5.put("incompatible_app_pkg", packageInfo != null ? packageInfo.packageName : "");
            map5.put("incompatible_app_name", this.N != null ? new String(this.k1.h.getBytes(Charset.forName("UTF-8")), Charset.forName("UTF-8")) : "");
            PackageInfo packageInfo2 = this.N;
            map5.put("incompatible_app_version", packageInfo2 != null ? packageInfo2.versionName : "");
            map5.put("incompatible_app_click", "appstore");
            u30.K(this, "PI_incompatible_info", map5);
            L();
            return;
        }
        if (id != ej0.btn_incompatible_jump_to_retrieve) {
            if (id == 0) {
                v();
                return;
            }
            return;
        }
        E();
        HashMap map6 = new HashMap();
        PackageInfo packageInfo3 = this.N;
        map6.put("incompatible_app_pkg", packageInfo3 != null ? packageInfo3.packageName : "");
        map6.put("incompatible_app_name", this.N != null ? new String(this.k1.h.getBytes(Charset.forName("UTF-8")), Charset.forName("UTF-8")) : "");
        PackageInfo packageInfo4 = this.N;
        map6.put("incompatible_app_version", packageInfo4 != null ? packageInfo4.versionName : "");
        map6.put("incompatible_app_click", "retrieve");
        u30.K(this, "PI_incompatible_info", map6);
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        x20.U(this, this.z0);
        x20.W(this, (ViewGroup) findViewById(ej0.install_start_layout));
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01f4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.util.HashSet] */
    @Override // com.android.packageinstaller.oplus.common.BaseActivity, com.android.packageinstaller.oplus.permission.ui.OverlayTouchActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String[] packagesForUid;
        boolean z;
        super.onCreate(bundle);
        this.F1 = this;
        this.Y = PreferenceManager.getDefaultSharedPreferences(this);
        PackageInstallerApp.h.addStageProtectInfo(PackageInstallerApp.i, "Protect the PackageInstaller", 60000L, new zc0());
        int i = 1;
        OplusTrack.getInstance("20092").init(this, true);
        if (jc0.a) {
            OplusTrack.setDebug(true);
        }
        PackageManager packageManager = getPackageManager();
        this.L = packageManager;
        this.M = packageManager.getPackageInstaller();
        this.q0 = (AppOpsManager) getSystemService("appops");
        this.n2 = 0L;
        Intent intent = getIntent();
        this.d2 = intent;
        if (intent != null) {
            this.v2 = intent.getIntExtra("oplus_extra_pid", -99);
            this.w2 = intent.getIntExtra("oplus_extra_uid", -99);
            this.x2 = intent.getStringExtra("oplus_extra_pkg_name");
            this.y2 = intent.getStringExtra("oplus_extra_debug_info");
            this.o0 = intent.getStringExtra("apk_signature");
            jc0.a("onCreate " + this.y2);
        }
        String str2 = "com.android.packageinstaller".equals(this.x2) ? "adb" : this.x2;
        boolean zEquals = "adb".equals(str2);
        Uri uri = nc0.a;
        int i2 = 0;
        ?? stringSet = getSharedPreferences("rom_update", 0).getStringSet("white_source", null);
        if (stringSet == 0) {
            stringSet = new HashSet();
            Iterator it = oj.a.iterator();
            while (it.hasNext()) {
                stringSet.add((String) it.next());
            }
        }
        this.l1 = new SourceInfo(str2, zEquals ? getString(ck0.source_adb) : wa0.p(this, str2), zEquals || !stringSet.contains(str2), 0);
        jc0.b("PackageInstaller", "mApkSource: " + this.l1.g);
        this.r1 = wa0.v(this, "com.heytap.market");
        Intent intent2 = this.d2;
        if (intent2 != null) {
            this.O = intent2.getStringExtra("apkPath");
            this.T = this.d2.getBooleanExtra("isFile", false);
            this.U = this.d2.getBooleanExtra("STAGING_ROUTE", false);
            this.V = this.d2.getBooleanExtra("isFileFromRealPath", false);
            this.W = this.d2.getStringExtra("fileFromRealPath");
            this.X = this.d2.getStringExtra("oplus_extra_original_package_uri");
            this.f0 = this.d2.getBooleanExtra("isBackupInstall", false);
            jc0.b("PackageInstaller", "mIsStaging = " + this.U);
        }
        if (this.O != null) {
            this.R = true;
            Intent intent3 = this.d2;
            if (intent3 != null) {
                int intExtra = intent3.getIntExtra("installFlags", -1);
                this.S = intExtra;
                if ((intExtra & 256) != 0) {
                    this.S = intExtra & (-257);
                }
            }
        }
        String string = Settings.Secure.getString(getContentResolver(), "enabled_accessibility_services");
        if (string != null) {
            boolean zContains = string.contains("TalkBackService");
            this.y0 = zContains;
            ConfusedButton.setTalkback(zContains);
            ConfusedTextView.setTalkback(this.y0);
        }
        Intent intent4 = this.d2;
        if (intent4 == null || !"android.content.pm.action.CONFIRM_INSTALL".equals(intent4.getAction())) {
            this.j0 = -1;
            Intent intent5 = this.d2;
            if (intent5 != null) {
                this.k0 = intent5.getData();
                this.l0 = (Uri) this.d2.getParcelableExtra("android.intent.extra.ORIGINATING_URI");
                this.m0 = (Uri) this.d2.getParcelableExtra("android.intent.extra.REFERRER");
            }
        } else {
            int intExtra2 = this.d2.getIntExtra("android.content.pm.extra.SESSION_ID", -1);
            PackageInstaller.SessionInfo sessionInfo = this.M.getSessionInfo(intExtra2);
            if (sessionInfo == null || !sessionInfo.sealed || sessionInfo.resolvedBaseCodePath == null) {
                jc0.i("PackageInstaller", "Session " + this.j0 + " in funky state; ignoring");
                finish();
                return;
            }
            File file = new File(sessionInfo.resolvedBaseCodePath);
            this.j0 = intExtra2;
            this.k0 = Uri.fromFile(file);
            this.l0 = null;
            this.m0 = null;
            this.T = true;
            File parentFile = file.getParentFile();
            File[] fileArrListFiles = parentFile.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length > 1) {
                int i3 = 0;
                for (File file2 : parentFile.listFiles()) {
                    if (!file2.getName().endsWith(".dm")) {
                        i3++;
                    }
                }
                if (i3 > 1) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.i0 = z;
        }
        Intent intent6 = this.d2;
        if (intent6 != null) {
            this.C1 = D(intent6);
        }
        InstallFlowAnalytics installFlowAnalytics = new InstallFlowAnalytics();
        installFlowAnalytics.g = (byte) -1;
        this.x0 = installFlowAnalytics;
        installFlowAnalytics.i = SystemClock.elapsedRealtime();
        InstallFlowAnalytics installFlowAnalytics2 = this.x0;
        Bundle userRestrictions = ((UserManager) getSystemService("user")).getUserRestrictions();
        if (userRestrictions != null) {
            userRestrictions.getBoolean("no_install_unknown_sources", false);
        }
        installFlowAnalytics2.n(1, Settings.Secure.getInt(getContentResolver(), "install_non_market_apps", 0) > 0);
        int i4 = 2;
        this.x0.n(2, this.C1);
        this.x0.n(4, ((UserManager) getSystemService("user")).hasUserRestriction("ensure_verify_apps") || Settings.Global.getInt(getContentResolver(), "package_verifier_enable", 1) > 0);
        InstallFlowAnalytics installFlowAnalytics3 = this.x0;
        PackageManager packageManager2 = getPackageManager();
        Intent intent7 = new Intent("android.intent.action.PACKAGE_NEEDS_VERIFICATION");
        intent7.setType("application/vnd.android.package-archive");
        intent7.addFlags(1);
        installFlowAnalytics3.n(8, packageManager2.queryBroadcastReceivers(intent7, 0).size() > 0);
        InstallFlowAnalytics installFlowAnalytics4 = this.x0;
        installFlowAnalytics4.q = "0";
        installFlowAnalytics4.y = "0";
        Uri uri2 = this.k0;
        if (uri2 == null) {
            jc0.h("Unspecified source");
            Q(-3);
            finish();
            return;
        }
        installFlowAnalytics4.m = uri2.toString();
        Intent intent8 = this.d2;
        if (intent8 != null) {
            this.r0 = intent8.getStringExtra("EXTRA_CALLING_PACKAGE");
            this.s0 = this.d2.getStringExtra("EXTRA_CALLING_ATTRIBUTION_TAG");
            this.n0 = this.d2.getIntExtra("android.intent.extra.ORIGINATING_UID", -1);
        }
        int i5 = this.n0;
        if (i5 == -1 || (packagesForUid = this.L.getPackagesForUid(i5)) == null) {
            str = null;
        } else if (packagesForUid.length <= 1) {
            str = packagesForUid[0];
        } else {
            if (this.r0 != null) {
                int length = packagesForUid.length;
                int i6 = 0;
                while (true) {
                    if (i6 < length) {
                        str = packagesForUid[i6];
                        if (!str.equals(this.r0)) {
                            i6++;
                        }
                    }
                }
            }
            Log.i("PackageInstaller", "Multiple packages found for source uid " + i5);
            str = packagesForUid[0];
        }
        this.p0 = str;
        if (str == null) {
            String str3 = TextUtils.isEmpty(this.r0) ? !TextUtils.isEmpty(this.x2) ? this.x2 : null : this.r0;
            if (!TextUtils.isEmpty(str3)) {
                try {
                    ApplicationInfo applicationInfo = this.L.getApplicationInfo(str3, 0);
                    this.p0 = str3;
                    this.n0 = applicationInfo.uid;
                    jc0.b("PackageInstaller", "resolve originating from caller: " + str3 + ", uid=" + this.n0);
                } catch (PackageManager.NameNotFoundException unused) {
                    jc0.i("PackageInstaller", "fallback package not found: " + str3);
                }
            }
        }
        if (wa0.v(this.F1, "com.oplus.appdetail") && !this.f0) {
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
            jc0.b("AppDetailRedirectionUtils", "bind RemoteAppdetailService!");
            Intent intent9 = new Intent();
            intent9.setAction("com.oplus.appdetail.action.START_GUIDE");
            intent9.setPackage("com.oplus.appdetail");
            oPlusPackageInstallerActivity.bindService(intent9, this.l2, 1);
            this.d0 = wa0.t(this.F1, "com.oplus.appdetail");
        }
        setContentView(lj0.install_start);
        this.I1 = nc0.e(this.F1, "type_scan_tip");
        m().S();
        View viewFindViewById = findViewById(ej0.install_confirm_panel);
        this.Q = viewFindViewById;
        viewFindViewById.setVisibility(4);
        TextView textView = (TextView) findViewById(ej0.cancel_button);
        this.B0 = textView;
        textView.setVisibility(4);
        TextView textView2 = this.B0;
        ma0 ma0Var = new ma0();
        ma0Var.f = this;
        VarHandle.storeStoreFence();
        textView2.setOnClickListener(ma0Var);
        this.D0 = findViewById(ej0.virus_scan_panel);
        this.E0 = (ApkInfoView) findViewById(ej0.apk_info_view);
        this.Y1 = findViewById(ej0.staging_panel);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById(ej0.install_stage_loading);
        this.Z1 = effectiveAnimationView;
        wa0.u(effectiveAnimationView, this.F1);
        this.i1 = (Button) findViewById(ej0.btn_delete_apk);
        this.v1 = getResources().getStringArray(bg0.risk_items);
        this.F0 = findViewById(ej0.scan_area);
        this.G0 = findViewById(ej0.scan_title);
        EffectiveAnimationView effectiveAnimationView2 = (EffectiveAnimationView) findViewById(ej0.scan_progress_bar);
        this.H0 = effectiveAnimationView2;
        wa0.u(effectiveAnimationView2, this.F1);
        this.I0 = (ImageView) findViewById(ej0.scan_ok_icon);
        this.J0 = (TextView) findViewById(ej0.scan_progress_tip);
        this.M0 = (TextView) findViewById(ej0.channel_app_tip);
        this.K0 = (TextView) findViewById(ej0.app_store_advice);
        this.P0 = (TextView) findViewById(ej0.virus_warning);
        this.L0 = findViewById(ej0.virus_area);
        this.N0 = (TextView) findViewById(ej0.risk_info_tips);
        this.O0 = (RiskDetailView) findViewById(ej0.risk_detail);
        this.Q0 = findViewById(ej0.safe_button_layout);
        ConfusedTextView confusedTextView = (ConfusedTextView) findViewById(ej0.btn_allow_once);
        this.R0 = confusedTextView;
        confusedTextView.setCts(vs.b);
        this.S0 = (Button) findViewById(ej0.btn_app_store_safe);
        this.T0 = findViewById(ej0.ad_button_layout);
        this.U0 = (Button) findViewById(ej0.btn_app_store_ad);
        this.V0 = (Button) findViewById(ej0.btn_continue_install_ad);
        this.W0 = (TextView) findViewById(ej0.btn_continue_install_ad_white);
        this.X0 = (TextView) findViewById(ej0.btn_exit_install_ad);
        this.a1 = findViewById(ej0.single_button_layout);
        this.b1 = (LinearLayout) findViewById(ej0.appstore_button_layout);
        this.c1 = (LinearLayout) findViewById(ej0.safecenter_button_layout);
        this.d1 = (LinearLayout) findViewById(ej0.newversion_bottom_button_layout);
        this.e1 = (LinearLayout) findViewById(ej0.protection_reminder_layout);
        this.f1 = (LinearLayout) findViewById(ej0.protection_reminder_layout2);
        this.g1 = (Button) findViewById(ej0.btn_continue_install);
        this.j1 = (Button) findViewById(ej0.btn_safe_install);
        this.Y0 = (Button) findViewById(ej0.btn_install_new_version);
        this.L1 = findViewById(ej0.incompatible_bottom_button_layout);
        this.M1 = (Button) findViewById(ej0.btn_incompatible_jump_to_appstore);
        this.N1 = (Button) findViewById(ej0.btn_incompatible_jump_to_retrieve);
        this.Q1 = (LinearLayout) findViewById(ej0.new_risk_button_layout);
        this.R1 = (Button) findViewById(ej0.btn_exit_install);
        ConfusedTextView confusedTextView2 = (ConfusedTextView) findViewById(ej0.btn_still_install);
        this.S1 = confusedTextView2;
        confusedTextView2.setCts(vs.b);
        this.R1.setOnClickListener(this);
        this.S1.setOnClickListener(this);
        this.S1.setText(getString(ck0.continue_install));
        ((TextView) findViewById(ej0.appstore_bottom_button_continue)).setOnClickListener(this);
        Button button = (Button) findViewById(ej0.appstore_bottom_button_jump);
        this.h1 = button;
        button.setOnClickListener(this);
        findViewById(ej0.safecenter_bottom_button_continue).setOnClickListener(this);
        findViewById(ej0.safecenter_bottom_button_jump).setOnClickListener(this);
        TextView textView3 = (TextView) findViewById(ej0.btn_continue_install_old);
        this.Z0 = textView3;
        textView3.setOnClickListener(this);
        this.Y0.setOnClickListener(this);
        this.g1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        this.R0.setOnClickListener(this);
        this.S0.setOnClickListener(this);
        this.j1.setOnClickListener(this);
        this.M1.setOnClickListener(this);
        this.N1.setOnClickListener(this);
        this.U0.setOnClickListener(this);
        this.V0.setOnClickListener(this);
        this.W0.setOnClickListener(this);
        this.X0.setOnClickListener(this);
        this.R0.setCts(vs.b);
        this.R0.setText(getString(ck0.continue_install));
        if (wa0.c(getApplicationContext())) {
            SharedPreferences sharedPreferences = getSharedPreferences("user_autodelete", 0);
            if (sharedPreferences.getBoolean("DONE", false)) {
                this.o1 = sharedPreferences.getBoolean("AUTO_DELETE", false);
            } else {
                this.o1 = getSharedPreferences("rom_update", 0).getInt("delete_apk", 1) == 1;
            }
            this.p1 = true;
        }
        ConfusedButton confusedButton = (ConfusedButton) findViewById(ej0.ok_button);
        this.A0 = confusedButton;
        confusedButton.setEnabled(false);
        this.A0.setText(getString(ck0.install));
        this.A0.setCts(vs.b);
        this.A0.setOnClickListener(this);
        if (this.t0 || !D(getIntent()) || this.O != null) {
            Log.i("PackageInstaller", "install allowed");
            K(this.k0);
            return;
        }
        String str4 = this.p0;
        if (str4 == null) {
            if (this.N != null) {
                jc0.g("PackageInstaller", "No source found for package " + this.N.packageName);
            }
            S(13);
            return;
        }
        Set<String> stringSet2 = this.F1.getSharedPreferences("rom_update", 0).getStringSet("skip_permission", null);
        if ((stringSet2 != null ? stringSet2.contains(str4) : oj.d.contains(str4)) && !"com.android.packageinstaller".equals(this.p0)) {
            Settings.Global.putInt(getContentResolver(), "oplus_customize_apk_prescan_switch", 1);
            K(this.k0);
            return;
        }
        int iPermissionToOpCode = AppOpsManager.permissionToOpCode("android.permission.REQUEST_INSTALL_PACKAGES");
        int iNoteOpNoThrow = this.q0.noteOpNoThrow(iPermissionToOpCode, this.n0, this.p0, this.s0, "Started package installation activity");
        jc0.b("PackageInstaller", "appOpMode: " + iNoteOpNoThrow);
        if (iNoteOpNoThrow == 0) {
            K(this.k0);
            return;
        }
        if (iNoteOpNoThrow != 2) {
            if (iNoteOpNoThrow != 3) {
                StringBuilder sbJ = l.j(iNoteOpNoThrow, "Invalid app op mode ", " for OP_REQUEST_INSTALL_PACKAGES found for uid ");
                sbJ.append(this.n0);
                jc0.d("PackageInstaller", sbJ.toString());
                q();
                return;
            }
            this.q0.setMode(iPermissionToOpCode, this.n0, this.p0, 2);
        }
        try {
            ApplicationInfo applicationInfo2 = this.L.getApplicationInfo(this.p0.toString(), 0);
            HashMap map = new HashMap();
            map.put("unknown_source_info_time", "1");
            P(map);
            String string2 = this.F1.getString(ck0.permission_oppo_install_detail, this.L.getApplicationLabel(applicationInfo2));
            String[] stringArray = getResources().getStringArray(bg0.permission_dialog_buttons);
            if (!isFinishing() && !isDestroyed()) {
                y9 y9Var = new y9(this.F1, tk0.COUIAlertDialog_List);
                y9Var.j(string2);
                y9Var.f(getString(ck0.permission_dialog_unkown_warning_OS16));
                String str5 = stringArray[0];
                ia0 ia0Var = new ia0(i2);
                ia0Var.g = this;
                VarHandle.storeStoreFence();
                f2 f2Var = (f2) y9Var.g;
                f2Var.g = str5;
                f2Var.h = ia0Var;
                String str6 = stringArray[1];
                ia0 ia0Var2 = new ia0(i);
                ia0Var2.g = this;
                VarHandle.storeStoreFence();
                f2Var.k = str6;
                f2Var.l = ia0Var2;
                String str7 = stringArray[2];
                ia0 ia0Var3 = new ia0(i4);
                ia0Var3.g = this;
                VarHandle.storeStoreFence();
                f2Var.i = str7;
                f2Var.j = ia0Var3;
                f2Var.m = false;
                this.K = y9Var.l();
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            jc0.d("PackageInstaller", "Did not find app info for " + this.p0);
            q();
        }
    }

    @Override // android.app.Activity
    public final Dialog onCreateDialog(int i, Bundle bundle) {
        int i2 = 1;
        int i3 = 0;
        if (i == 101) {
            y9 y9Var = new y9(this);
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
            y9Var.j(oPlusPackageInstallerActivity.getString(ck0.color_runtime_warning_dialog_title, oPlusPackageInstallerActivity.getString(ck0.app_name)));
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity2 = this.F1;
            y9Var.f(oPlusPackageInstallerActivity2.getString(ck0.color_runtime_warning_dialog_disc, oPlusPackageInstallerActivity2.getString(ck0.app_name), this.F1.getString(ck0.color_runtime_read_phone_state)));
            int i4 = ck0.color_runtime_warning_dialog_ok;
            ja0 ja0Var = new ja0(7);
            ja0Var.g = this;
            VarHandle.storeStoreFence();
            y9Var.h(i4, ja0Var);
            int i5 = ck0.color_runtime_warning_dialog_cancel;
            ja0 ja0Var2 = new ja0(6);
            ja0Var2.g = this;
            VarHandle.storeStoreFence();
            y9Var.g(i5, ja0Var2);
            f2 f2Var = (f2) y9Var.g;
            f2Var.m = false;
            gn gnVar = new gn(i2);
            gnVar.g = this;
            VarHandle.storeStoreFence();
            f2Var.n = gnVar;
            return y9Var.a();
        }
        int i6 = 8;
        switch (i) {
            case 1:
                y9 y9Var2 = new y9(this);
                y9Var2.i(ck0.Parse_error_dlg_title);
                y9Var2.e(ck0.Parse_error_dlg_text);
                int i7 = ck0.ok;
                ja0 ja0Var3 = new ja0(20);
                ja0Var3.g = this;
                VarHandle.storeStoreFence();
                y9Var2.h(i7, ja0Var3);
                f2 f2Var2 = (f2) y9Var2.g;
                f2Var2.m = false;
                f2Var2.n = this;
                return y9Var2.a();
            case 2:
                String string = getString(ck0.out_of_space_dlg_text);
                y9 y9Var3 = new y9(this);
                y9Var3.i(ck0.out_of_space_dlg_title);
                y9Var3.f(string);
                int i8 = ck0.manage_applications;
                ja0 ja0Var4 = new ja0(22);
                ja0Var4.g = this;
                VarHandle.storeStoreFence();
                y9Var3.h(i8, ja0Var4);
                int i9 = ck0.cancel;
                ja0 ja0Var5 = new ja0(21);
                ja0Var5.g = this;
                VarHandle.storeStoreFence();
                y9Var3.g(i9, ja0Var5);
                f2 f2Var3 = (f2) y9Var3.g;
                f2Var3.m = false;
                f2Var3.n = this;
                return y9Var3.a();
            case 3:
                PackageInfo packageInfo = this.N;
                String string2 = getString(ck0.install_failed_msg, (packageInfo != null ? this.L.getApplicationLabel(packageInfo.applicationInfo) : "").toString());
                y9 y9Var4 = new y9(this);
                f2 f2Var4 = (f2) y9Var4.g;
                y9Var4.i(ck0.install_failed);
                int i10 = ck0.ok;
                ja0 ja0Var6 = new ja0(23);
                ja0Var6.g = this;
                VarHandle.storeStoreFence();
                f2Var4.k = f2Var4.a.getText(i10);
                f2Var4.l = ja0Var6;
                y9Var4.f(string2);
                f2Var4.m = false;
                f2Var4.n = this;
                return y9Var4.a();
            case 4:
                String strR = wa0.r(this, this.k1.j);
                if (TextUtils.isEmpty(strR)) {
                    strR = this.k1.i;
                }
                String string3 = getString(ck0.replace_install_tip, wa0.F(this.k1.h), this.k1.i, strR);
                y9 y9Var5 = new y9(this);
                y9Var5.f(string3);
                int i11 = ck0.cancel;
                ja0 ja0Var7 = new ja0(i3);
                ja0Var7.g = this;
                VarHandle.storeStoreFence();
                y9Var5.g(i11, ja0Var7);
                y9Var5.h(ck0.replace, null);
                f2 f2Var5 = (f2) y9Var5.g;
                f2Var5.m = false;
                f2Var5.n = this;
                return y9Var5.a();
            case ConstraintLayout.LayoutParams.BASELINE /* 5 */:
                boolean zC = C();
                this.x0.o = zC ? "+Y" : "+Z";
                int i12 = zC ? ck0.apk_error_to_market : ck0.apk_not_exist_to_market;
                View viewInflate = LayoutInflater.from(this.F1).inflate(lj0.dialog_apk_error, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(ej0.apk_parse_fail_title);
                textView.setText(Html.fromHtml(getString(ck0.apk_shop_desc)));
                if (!zC) {
                    viewInflate.findViewById(ej0.delete_file_layout).setVisibility(8);
                }
                if (getResources().getConfiguration().locale.toLanguageTag().equals("en-US")) {
                    textView.setGravity(8388611);
                }
                y9 y9Var6 = new y9(this.F1);
                f2 f2Var6 = (f2) y9Var6.g;
                y9Var6.k(viewInflate);
                y9Var6.i(i12);
                f2Var6.m = false;
                int i13 = ck0.cancel;
                ja0 ja0Var8 = new ja0(i2);
                ja0Var8.g = this;
                VarHandle.storeStoreFence();
                y9Var6.g(i13, ja0Var8);
                int i14 = ck0.app_store;
                ka0 ka0Var = new ka0(i3);
                ka0Var.i = this;
                ka0Var.g = viewInflate;
                ka0Var.h = zC;
                VarHandle.storeStoreFence();
                y9Var6.h(i14, ka0Var);
                f2Var6.n = this;
                return y9Var6.a();
            case ConstraintLayout.LayoutParams.START /* 6 */:
                boolean zC2 = C();
                this.x0.o = zC2 ? "+Y" : "+Z";
                View viewInflate2 = LayoutInflater.from(this.F1).inflate(lj0.dialog_apk_error, (ViewGroup) null);
                int i15 = zC2 ? ck0.apk_error : ck0.apk_not_exist;
                viewInflate2.findViewById(ej0.apk_parse_fail_title).setVisibility(8);
                viewInflate2.findViewById(ej0.apk_parse_fail_guide).setVisibility(8);
                if (!zC2) {
                    viewInflate2.findViewById(ej0.delete_file_layout).setVisibility(8);
                }
                y9 y9Var7 = new y9(this.F1);
                y9Var7.k(viewInflate2);
                y9Var7.i(i15);
                int i16 = ck0.get_it;
                ka0 ka0Var2 = new ka0(i2);
                ka0Var2.i = this;
                ka0Var2.g = viewInflate2;
                ka0Var2.h = zC2;
                VarHandle.storeStoreFence();
                y9Var7.h(i16, ka0Var2);
                f2 f2Var7 = (f2) y9Var7.g;
                f2Var7.n = this;
                f2Var7.m = false;
                return y9Var7.a();
            case ConstraintLayout.LayoutParams.END /* 7 */:
                String string4 = getString(ck0.replace_same_version_install_tip, wa0.F(this.k1.h), wa0.r(this.F1, this.k1.j));
                y9 y9Var8 = new y9(this);
                y9Var8.j(string4);
                int i17 = ck0.cancel;
                ja0 ja0Var9 = new ja0(4);
                ja0Var9.g = this;
                VarHandle.storeStoreFence();
                y9Var8.g(i17, ja0Var9);
                int i18 = ck0.replace_current_app;
                ja0 ja0Var10 = new ja0(3);
                ja0Var10.g = this;
                VarHandle.storeStoreFence();
                y9Var8.h(i18, ja0Var10);
                ((f2) y9Var8.g).n = this;
                k2 k2VarA = y9Var8.a();
                k2VarA.setCancelable(false);
                return k2VarA;
            case 8:
                String strR2 = wa0.r(this, this.k1.j);
                if (TextUtils.isEmpty(strR2)) {
                    strR2 = this.k1.i;
                }
                String str = this.k1.j;
                String string5 = (str == null || !str.equals("com.android.vending")) ? getString(ck0.replace_lower_version_install_tip, wa0.F(this.k1.h), strR2) : getString(ck0.replace_lower_version_google_install_tip, wa0.F(this.k1.h), strR2);
                y9 y9Var9 = new y9(this);
                y9Var9.j(getString(ck0.replace_error_title));
                y9Var9.f(string5);
                int i19 = ck0.get_it;
                ja0 ja0Var11 = new ja0(5);
                ja0Var11.g = this;
                VarHandle.storeStoreFence();
                y9Var9.g(i19, ja0Var11);
                f2 f2Var8 = (f2) y9Var9.g;
                f2Var8.m = false;
                f2Var8.n = this;
                return y9Var9.a();
            case 9:
                this.x0.o = C() ? "+Y" : "+Z";
                y9 y9Var10 = new y9(this);
                y9Var10.i(ck0.apk_error_require_newer_sdk);
                int i20 = ck0.get_it;
                ja0 ja0Var12 = new ja0(2);
                ja0Var12.g = this;
                VarHandle.storeStoreFence();
                y9Var10.h(i20, ja0Var12);
                f2 f2Var9 = (f2) y9Var10.g;
                f2Var9.m = false;
                f2Var9.n = this;
                return y9Var10.a();
            case 10:
                y9 y9Var11 = new y9(this);
                y9Var11.j(this.F1.getString(ck0.permission_twice_verify_title));
                y9Var11.f(this.F1.getString(ck0.permission_twice_verify_tips));
                int i21 = ck0.permission_twice_verify_postive;
                ja0 ja0Var13 = new ja0(9);
                ja0Var13.g = this;
                VarHandle.storeStoreFence();
                y9Var11.g(i21, ja0Var13);
                int i22 = ck0.permission_twice_verify_negative;
                ja0 ja0Var14 = new ja0(i6);
                ja0Var14.g = this;
                VarHandle.storeStoreFence();
                y9Var11.h(i22, ja0Var14);
                ((f2) y9Var11.g).m = false;
                return y9Var11.a();
            case 11:
                y9 y9Var12 = new y9(this);
                y9Var12.e(ck0.install_apps_user_restriction_dlg_text);
                int i23 = ck0.ok;
                ja0 ja0Var15 = new ja0(10);
                ja0Var15.g = this;
                VarHandle.storeStoreFence();
                y9Var12.h(i23, ja0Var15);
                f2 f2Var10 = (f2) y9Var12.g;
                f2Var10.m = false;
                f2Var10.n = this;
                return y9Var12.a();
            case 12:
                y9 y9Var13 = new y9(this);
                y9Var13.e(ck0.unknown_apps_user_restriction_dlg_text);
                int i24 = ck0.ok;
                ja0 ja0Var16 = new ja0(11);
                ja0Var16.g = this;
                VarHandle.storeStoreFence();
                y9Var13.h(i24, ja0Var16);
                f2 f2Var11 = (f2) y9Var13.g;
                f2Var11.m = false;
                f2Var11.n = this;
                return y9Var13.a();
            case 13:
                y9 y9Var14 = new y9(this);
                y9Var14.e(ck0.anonymous_source_warning);
                int i25 = ck0.anonymous_source_continue;
                ja0 ja0Var17 = new ja0(13);
                ja0Var17.g = this;
                VarHandle.storeStoreFence();
                y9Var14.h(i25, ja0Var17);
                int i26 = ck0.cancel;
                ja0 ja0Var18 = new ja0(12);
                ja0Var18.g = this;
                VarHandle.storeStoreFence();
                y9Var14.g(i26, ja0Var18);
                f2 f2Var12 = (f2) y9Var14.g;
                f2Var12.m = false;
                f2Var12.n = this;
                return y9Var14.a();
            default:
                switch (i) {
                    case 15:
                        y9 y9Var15 = new y9(this.F1);
                        f2 f2Var13 = (f2) y9Var15.g;
                        y9Var15.u = 1;
                        y9Var15.j(getString(ck0.confirm_deletion_title));
                        String string6 = getString(ck0.confirm_deletion_positive);
                        ja0 ja0Var19 = new ja0(15);
                        ja0Var19.g = this;
                        VarHandle.storeStoreFence();
                        f2Var13.k = string6;
                        f2Var13.l = ja0Var19;
                        String string7 = getString(ck0.confirm_deletion_negative);
                        ja0 ja0Var20 = new ja0(14);
                        ja0Var20.g = this;
                        VarHandle.storeStoreFence();
                        f2Var13.i = string7;
                        f2Var13.j = ja0Var20;
                        f2Var13.m = false;
                        return y9Var15.a();
                    case AppBarLayout.LayoutParams.SCROLL_FLAG_SNAP /* 16 */:
                        y9 y9Var16 = new y9(this);
                        y9Var16.i(ck0.risk_title);
                        y9Var16.e(ck0.apk_incompatible_suggest_appstore);
                        int i27 = ck0.anonymous_source_continue;
                        ja0 ja0Var21 = new ja0(17);
                        ja0Var21.g = this;
                        VarHandle.storeStoreFence();
                        y9Var16.h(i27, ja0Var21);
                        int i28 = ck0.cancel;
                        ja0 ja0Var22 = new ja0(16);
                        ja0Var22.g = this;
                        VarHandle.storeStoreFence();
                        y9Var16.g(i28, ja0Var22);
                        f2 f2Var14 = (f2) y9Var16.g;
                        f2Var14.m = false;
                        f2Var14.n = this;
                        return y9Var16.a();
                    case 17:
                        y9 y9Var17 = new y9(this);
                        y9Var17.i(ck0.risk_title);
                        y9Var17.e(ck0.apk_imcompatible_suggest_retrieve);
                        int i29 = ck0.anonymous_source_continue;
                        ja0 ja0Var23 = new ja0(19);
                        ja0Var23.g = this;
                        VarHandle.storeStoreFence();
                        y9Var17.h(i29, ja0Var23);
                        int i30 = ck0.cancel;
                        ja0 ja0Var24 = new ja0(18);
                        ja0Var24.g = this;
                        VarHandle.storeStoreFence();
                        y9Var17.g(i30, ja0Var24);
                        f2 f2Var15 = (f2) y9Var17.g;
                        f2Var15.m = false;
                        f2Var15.n = this;
                        return y9Var17.a();
                    default:
                        return null;
                }
        }
    }

    @Override // com.android.packageinstaller.oplus.permission.ui.OverlayTouchActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        k2 k2Var = this.K;
        if (k2Var != null && k2Var.isShowing()) {
            this.K.dismiss();
            this.K = null;
        }
        if (this.R && !this.A1) {
            jc0.b("PackageInstaller", "onDestroy cancel the install! mApkPath = " + this.O);
            Intent intent = new Intent("oplus.intent.action.OPLUS_ADB_INSTALL_CANCEL");
            intent.setPackage("android");
            intent.putExtra("apkPath", this.O);
            PackageInfo packageInfo = this.N;
            if (packageInfo != null) {
                intent.putExtra("packageName", packageInfo.packageName);
            }
            sendBroadcast(intent);
        }
        this.r2.removeCallbacksAndMessages(null);
        if (this.t2.booleanValue()) {
            unbindService(this.A2);
        }
        if (this.T1) {
            unbindService(this.l2);
        }
        if (this.a2) {
            unbindService(this.B2);
        }
        sa0 sa0Var = this.c2;
        if (sa0Var != null) {
            sa0Var.cancel(true);
            this.c2 = null;
        }
        if (!this.A1) {
            if (this.h0 != -1) {
                try {
                    getPackageManager().getPackageInstaller().abandonSession(this.h0);
                } catch (SecurityException unused) {
                }
            }
            int i = this.j0;
            if (i != -1) {
                this.M.setPermissionsResult(i, false);
            }
        }
        OplusWhiteListManager oplusWhiteListManager = PackageInstallerApp.h;
        if (oplusWhiteListManager != null) {
            oplusWhiteListManager.removeStageProtectInfo(PackageInstallerApp.i);
        }
        super.onDestroy();
    }

    @Override // com.android.packageinstaller.oplus.permission.ui.OverlayTouchActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ConfusedButton confusedButton = this.A0;
        if (confusedButton != null) {
            confusedButton.setEnabled(false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Uri uri;
        int i2 = 1;
        if (i != 1) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0 && (uri = this.k0) != null) {
            String path = uri.getPath();
            pa0 pa0Var = new pa0(i2);
            pa0Var.h = this;
            pa0Var.g = path;
            VarHandle.storeStoreFence();
            q70.a(pa0Var);
        }
        finish();
    }

    @Override // com.android.packageinstaller.oplus.permission.ui.OverlayTouchActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        s0.b().c(this.F1);
        ConfusedButton confusedButton = this.A0;
        if (confusedButton != null) {
            confusedButton.setEnabled(this.C0);
        }
        this.Z1.e();
    }

    public final void q() {
        if (this.O != null) {
            jc0.f("onDestroy cancel the install! mApkPath = " + this.O);
            Intent intent = new Intent("oplus.intent.action.OPLUS_ADB_INSTALL_CANCEL");
            intent.putExtra("apkPath", this.O);
            intent.setPackage("android");
            PackageInfo packageInfo = this.N;
            if (packageInfo != null) {
                intent.putExtra("packageName", packageInfo.packageName);
            }
            sendBroadcast(intent);
        }
        finish();
    }

    public final void r() {
        ApkInfo apkInfo;
        if (u30.F(this) && this.r1) {
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
            Uri uri = nc0.a;
            int i = 0;
            if (oPlusPackageInstallerActivity.getSharedPreferences("rom_update", 0).getInt("suggest_switch", 1) == 1 && Settings.Global.getInt(getContentResolver(), "oplus_customize_apk_prescan_switch", 0) == 1 && (apkInfo = this.k1) != null) {
                boolean zU = lk.u(this, "/dtd", apkInfo.j);
                if (!zU) {
                    jc0.a("是否支持跳转商店详情模块：" + zU);
                }
                if (zU) {
                    this.E1 = false;
                    oa0 oa0Var = this.r2;
                    oa0Var.removeMessages(104);
                    oa0Var.sendEmptyMessageDelayed(104, 5000L);
                    j6 j6Var = new j6(i);
                    j6Var.c = "";
                    j6Var.d = null;
                    j6Var.b = null;
                    j6Var.d = getApplicationContext();
                    j6Var.b = this;
                    j6Var.execute(this.k1.j);
                    new qa0(this, j6Var, i).start();
                }
            }
        }
    }

    public final void s() {
        r();
        String str = this.x2;
        if ((str != null && str.equals("com.heytap.market")) || !u30.F(this) || !this.r1 || !this.n1 || Settings.Global.getInt(getContentResolver(), "oplus_customize_apk_prescan_switch", 0) == 0 || !this.b0) {
            I(false, this.k1.j, "", "", false);
            return;
        }
        int i = 1;
        j6 j6Var = new j6(i);
        j6Var.b = this;
        ApkInfo apkInfo = this.k1;
        j6Var.execute(apkInfo.j, Build.MODEL, apkInfo.h, this.x2, this.l1.g, apkInfo.i, String.valueOf(apkInfo.k), wa0.l(), wa0.i());
        new qa0(this, j6Var, i).start();
    }

    public final void t() {
        this.m2 = System.currentTimeMillis();
        if (!this.C1 && !this.R) {
            this.D0.setVisibility(8);
            B();
            return;
        }
        this.x0.o((byte) 4);
        this.a1.setVisibility(8);
        this.G0.setVisibility(0);
        this.H0.setVisibility(0);
        if (!this.b0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e1.getLayoutParams();
            layoutParams.addRule(12);
            OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
            List list = oj.a;
            layoutParams.setMargins(0, 0, 0, (int) ((20.0f * oPlusPackageInstallerActivity.getResources().getDisplayMetrics().density) + 0.5f));
            this.e1.setLayoutParams(layoutParams);
            this.e1.setVisibility(0);
        }
        String strA = A(this.v1[0]);
        getResources().getDimensionPixelSize(th0.scan_loading_view_width);
        R(strA);
        this.Q0.setVisibility(4);
        this.y1 = true;
        Intent intentN = wa0.n(this, new Intent("oplus.intent.action.CHECK_APK_VIRUS"));
        if (intentN != null) {
            bindService(intentN, this.A2, 1);
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean zContains = oj.j.contains(this.x2);
        ScanResult scanResult = ScanResult.f;
        if (zContains) {
            G(scanResult, arrayList);
        } else {
            H(scanResult, arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.content.pm.PackageInstaller$Session, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [int] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [float] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final void u(PackageManager packageManager) {
        boolean zContains;
        ?? r7;
        int i = 1;
        PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
        sessionParams.referrerUri = this.m0;
        sessionParams.originatingUri = this.l0;
        sessionParams.originatingUid = this.n0;
        File file = new File(this.k0.getPath());
        int i2 = this.S;
        if (i2 != -1) {
            sessionParams.installFlags = i2;
        }
        OPlusPackageInstallerActivity oPlusPackageInstallerActivity = this.F1;
        String str = this.x2;
        Uri uri = nc0.a;
        ?? r8 = 0;
        ?? r9 = 0;
        ?? r10 = 0;
        if (oPlusPackageInstallerActivity == null) {
            zContains = false;
        } else {
            Set<String> stringSet = oPlusPackageInstallerActivity.getSharedPreferences("rom_update", 0).getStringSet("shop_restrict", null);
            if (stringSet != null) {
                zContains = stringSet.contains("com.xx.xxx") ? true : stringSet.contains(str);
            } else {
                zContains = oj.f.contains(str);
            }
        }
        if (!zContains) {
            int i3 = this.F1.getSharedPreferences("rom_update", 0).getInt("threads", 1);
            int i4 = sessionParams.installFlags;
            if (i3 == 2) {
                sessionParams.installFlags = 536870912 | i4;
            } else {
                sessionParams.installFlags = 1073741824 | i4;
            }
        }
        String str2 = this.x2;
        if (str2 != null) {
            sessionParams.installerPackageName = str2;
        }
        if (!this.R) {
            if ("com.heytap.market".equals(str2)) {
                i = 2;
            } else {
                i = this.m0 != null ? 4 : 3;
            }
        }
        sessionParams.setPackageSource(i);
        try {
            this.h0 = packageManager.getPackageInstaller().createSession(sessionParams);
        } catch (IOException e) {
            e.printStackTrace();
        }
        int i5 = this.h0;
        if (i5 == -1) {
            jc0.i("PackageInstaller", "pre session is default");
            return;
        }
        long length = file.length();
        jc0.g("PackageInstaller", "write start");
        try {
            try {
                ?? OpenSession = packageManager.getPackageInstaller().openSession(i5);
                try {
                    jc0.b("PackageInstaller", "mIsStaging = " + this.U);
                    byte[] bArr = new byte[1048576];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    ?? OpenWrite = OpenSession.openWrite("PackageInstaller", 0L, length);
                    while (true) {
                        try {
                            try {
                                r9 = fileInputStream.read(bArr);
                                if (r9 == -1) {
                                    break;
                                }
                                OpenWrite.write(bArr, 0, r9);
                                if (length > 0) {
                                    r9 = ((float) r9) / length;
                                    OpenSession.addProgress(r9);
                                }
                            } catch (Exception e2) {
                                this.h0 = -1;
                                e2.printStackTrace();
                                r7 = r9;
                            }
                        } catch (Throwable th) {
                            vl.y(fileInputStream);
                            vl.y(OpenWrite);
                            throw th;
                        }
                    }
                    OpenSession.fsync(OpenWrite);
                    r7 = r9;
                    vl.y(fileInputStream);
                    vl.y(OpenWrite);
                    vl.y(OpenSession);
                    r8 = r7;
                } catch (Exception e3) {
                    e = e3;
                    r10 = OpenSession;
                    e.printStackTrace();
                    vl.y(r10);
                    r8 = r10;
                } catch (Throwable th2) {
                    th = th2;
                    r8 = OpenSession;
                    vl.y(r8);
                    jc0.g("PackageInstaller", "write end");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e = e4;
        }
        jc0.g("PackageInstaller", "write end");
    }

    public final void v() {
        if (!this.R) {
            finish();
            return;
        }
        na0 na0Var = new na0(2);
        na0Var.g = this;
        VarHandle.storeStoreFence();
        this.r2.postDelayed(na0Var, 500L);
    }

    public final void w() {
        if (checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
            return;
        }
        Uri uri = this.k0;
        if (uri != null) {
            String path = uri.getPath();
            pa0 pa0Var = new pa0(0);
            pa0Var.h = this;
            pa0Var.g = path;
            VarHandle.storeStoreFence();
            q70.a(pa0Var);
        }
        if (this.W != null) {
            File file = new File(this.W);
            if (file.exists()) {
                if (file.delete()) {
                    x(this.W);
                } else {
                    jc0.a("delete realFile fail: " + file.getPath());
                }
            }
        }
        finish();
    }

    public final void x(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Uri contentUri = MediaStore.Files.getContentUri("external");
            String[] strArr = {str};
            if (TextUtils.isEmpty(str) || this.F1.getContentResolver().delete(contentUri, "_data=?", strArr) != -1) {
                return;
            }
            jc0.g("PackageInstaller", "remove file InMediaStore failed: " + str);
        } catch (Exception unused) {
            jc0.g("PackageInstaller", "remove " + str + " exception ");
        }
    }

    public final String y(String str) {
        int length = this.v1.length;
        for (int i = 0; i < length; i++) {
            if (i < length - 1 && this.v1[i].equals(str)) {
                return this.v1[i + 1];
            }
        }
        return null;
    }

    public final String z(RiskDetailView.RiskId riskId) {
        int iOrdinal = riskId.ordinal();
        if (iOrdinal == 1) {
            return getResources().getString(ck0.has_ads);
        }
        if (iOrdinal == 2) {
            return getResources().getString(ck0.risk_title_32BitApp);
        }
        if (iOrdinal != 3) {
            return null;
        }
        return getResources().getString(ck0.risk_no_launcher);
    }
}
