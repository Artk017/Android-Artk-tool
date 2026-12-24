package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.SSLSessionCache;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.transition.Visibility;
import com.cdo.oaps.aq;
import com.google.android.material.button.MaterialButton;
import com.oplus.drs.statistics.DataTypeConstants;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class m20 {
    public static int a = 0;
    public static volatile aa0 b = null;
    public static volatile z90 c = null;
    public static wq d = null;
    public static boolean e = false;
    public static boolean f = false;
    public static Context g;

    public static TimeInterpolator A0(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            u5.f("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!g0(strValueOf, "cubic-bezier") && !g0(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (g0(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(Q(strArrSplit, 0), Q(strArrSplit, 1), Q(strArrSplit, 2), Q(strArrSplit, 3));
            }
            u5.g("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ", strArrSplit.length);
            return null;
        }
        if (!g0(strValueOf, "path")) {
            u5.f("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        try {
            x20.O(x20.y(strSubstring), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing ".concat(strSubstring), e2);
        }
    }

    public static ObjectAnimator B(View view, kx0 kx0Var, int i, int i2, float f2, float f3, float f4, float f5, TimeInterpolator timeInterpolator, Visibility visibility) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) kx0Var.b.getTag(dj0.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - i) + translationX;
            f3 = (iArr[1] - i2) + translationY;
        }
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f2, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f3, f5));
        View view2 = kx0Var.b;
        mx0 mx0Var = new mx0();
        mx0Var.b = view;
        mx0Var.a = view2;
        mx0Var.f = translationX;
        mx0Var.g = translationY;
        int[] iArr2 = (int[]) view2.getTag(dj0.transition_position);
        mx0Var.c = iArr2;
        if (iArr2 != null) {
            view2.setTag(dj0.transition_position, null);
        }
        VarHandle.storeStoreFence();
        visibility.addListener(mx0Var);
        objectAnimatorOfPropertyValuesHolder.addListener(mx0Var);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static vs0 B0(Context context, int i, int i2) {
        TypedValue typedValueP = q20.P(context.getTheme(), i);
        TypedArray typedArrayObtainStyledAttributes = typedValueP == null ? context.obtainStyledAttributes(null, zk0.MaterialSpring, 0, i2) : context.obtainStyledAttributes(typedValueP.resourceId, zk0.MaterialSpring);
        vs0 vs0Var = new vs0();
        try {
            float f2 = typedArrayObtainStyledAttributes.getFloat(zk0.MaterialSpring_stiffness, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f3 = typedArrayObtainStyledAttributes.getFloat(zk0.MaterialSpring_damping, Float.MIN_VALUE);
            if (f3 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            vs0Var.b(f2);
            vs0Var.a(f3);
            typedArrayObtainStyledAttributes.recycle();
            return vs0Var;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static final long C(long j, float f2) {
        return ct.a(a0(j) / f2, b0(j) / f2);
    }

    public static final float D(long j, long j2) {
        return (b0(j2) * b0(j)) + (a0(j2) * a0(j));
    }

    public static final long D0(long j, float f2) {
        return ct.a(a0(j) * f2, b0(j) * f2);
    }

    public static void E() {
        int i = a;
        if (i > 0) {
            a = i - 1;
        }
    }

    public static final long E0(long j, sn0 sn0Var) {
        float fA0 = a0(j);
        float fB0 = b0(j);
        float[] fArr = (float[]) sn0Var.g;
        fArr[0] = fA0;
        fArr[1] = fB0;
        ((Matrix) sn0Var.h).mapPoints(fArr);
        long jA = ct.a(fArr[0], fArr[1]);
        return ct.a(Float.intBitsToFloat((int) (jA >> 32)), Float.intBitsToFloat((int) (jA & 4294967295L)));
    }

    public static Dialog F(Context context, String str, View view, int i, int i2, fz fzVar, DialogInterface.OnClickListener onClickListener) {
        String string = i == 0 ? null : context.getString(i);
        String string2 = i2 != 0 ? context.getString(i2) : null;
        if (!jd0.h(context)) {
            AlertDialog.Builder view2 = new AlertDialog.Builder(context, 0).setTitle(str).setView(view);
            if (string != null) {
                view2.setPositiveButton(string, fzVar);
            }
            if (string2 != null) {
                view2.setNegativeButton(string2, onClickListener);
            }
            return view2.create();
        }
        l50 l50Var = new l50(context);
        f2 f2Var = (f2) l50Var.g;
        f2Var.d = str;
        f2Var.s = view;
        f2Var.r = 0;
        if (string != null) {
            f2Var.g = string;
            f2Var.h = fzVar;
        }
        if (string2 != null) {
            f2Var.i = string2;
            f2Var.j = onClickListener;
        }
        return l50Var.a();
    }

    public static Button G(Dialog dialog, int i) {
        if (dialog instanceof AlertDialog) {
            return ((AlertDialog) dialog).getButton(i);
        }
        if (!(dialog instanceof k2)) {
            return null;
        }
        i2 i2Var = ((k2) dialog).k;
        if (i == -3) {
            return i2Var.p;
        }
        if (i == -2) {
            return i2Var.m;
        }
        if (i == -1) {
            return i2Var.j;
        }
        i2Var.getClass();
        return null;
    }

    public static i00 G0(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? i00.i : new i00(i, i2 - 1, 1);
    }

    public static ColorStateList H(Context context, fw0 fw0Var, int i) {
        int resourceId;
        ColorStateList colorStateListK;
        TypedArray typedArray = fw0Var.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListK = vl.K(context, resourceId)) == null) ? fw0Var.a(i) : colorStateListK;
    }

    public static void H0(Context context, Dialog dialog) {
        if (jd0.h(context)) {
            return;
        }
        Button buttonG = G(dialog, -1);
        if (buttonG == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) buttonG.getParent();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof Button) {
                if (childAt.getVisibility() == 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            } else if (childAt.getLayoutParams().width != 0) {
                arrayList2.add(Integer.valueOf(i));
            }
        }
        int iIntValue = arrayList.isEmpty() ? -1 : ((Integer) arrayList.getFirst()).intValue();
        int iIntValue2 = arrayList.isEmpty() ? -1 : ((Integer) arrayList.getLast()).intValue();
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue3 = ((Integer) arrayList2.get(i2)).intValue();
            if (arrayList.size() <= 1) {
                viewGroup.getChildAt(iIntValue3).setVisibility(8);
            } else if (iIntValue3 < iIntValue) {
                viewGroup.getChildAt(iIntValue3).setVisibility(8);
            } else if (iIntValue3 <= iIntValue || iIntValue3 >= iIntValue2) {
                viewGroup.getChildAt(iIntValue3).setVisibility(8);
            } else {
                viewGroup.getChildAt(iIntValue3).setVisibility(0);
            }
        }
    }

    public static ColorStateList I(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListK;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListK = vl.K(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListK;
    }

    public static int K(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static final long L(long j) {
        float fSqrt = (float) Math.sqrt((b0(j) * b0(j)) + (a0(j) * a0(j)));
        if (fSqrt > 0.0f) {
            return C(j, fSqrt);
        }
        u5.f("Can't get the direction of a 0-length vector");
        return 0L;
    }

    public static Drawable M(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawableY;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableY = xx0.y(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableY;
    }

    public static d41 P(Window window, View view) {
        d41 d41Var = new d41();
        wf0 wf0Var = new wf0(20);
        a6 a6Var = new a6(view);
        a6Var.i = view;
        wf0Var.g = a6Var;
        a6 a6Var2 = new a6(window.getInsetsController(), wf0Var);
        a6Var2.g = window;
        d41Var.a = a6Var2;
        return d41Var;
    }

    public static float Q(String[] strArr, int i) {
        float f2 = Float.parseFloat(strArr[i]);
        if (f2 >= 0.0f && f2 <= 1.0f) {
            return f2;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f2);
    }

    public static String T() {
        int i;
        HashMap mapP;
        if (!u30.f) {
            Log.e("IDHelper", "1001");
            return "";
        }
        if (!u30.h) {
            ThreadPoolExecutor threadPoolExecutor = i51.a;
            i = 8 <= s51.a ? 10000 : 10001;
            if (i != 10000) {
                throw new RuntimeException(i + "");
            }
            ArrayList arrayListG = i51.g();
            if (!e) {
                Log.e("IDHelper", "1001");
            } else if (!f) {
                Log.e("IDHelper", "1002");
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                Log.e("IDHelper", "1003");
            } else {
                mapP = m51.a.p(g, arrayListG);
            }
            HashMap map = new HashMap();
            int size = arrayListG.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListG.get(i2);
                i2++;
                String str = (String) obj;
                map.put(str, str == "OUID_STATUS" ? "FALSE" : "");
            }
            mapP = map;
        } else {
            if (!u30.g) {
                Log.e("IDHelper", "1002");
                return "";
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Log.e("IDHelper", "1003");
                return "";
            }
            ThreadPoolExecutor threadPoolExecutor2 = i51.a;
            i = 8 <= s51.a ? 10000 : 10001;
            if (i != 10000) {
                throw new RuntimeException(i + "");
            }
            mapP = g51.a.p(u30.i, i51.g());
        }
        return mapP.get("OUID") == null ? "" : (String) mapP.get("OUID");
    }

    public static int X(Context context, int i) {
        if (i == 0) {
            return 0;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, zk0.MaterialTextAppearance);
        TypedValue typedValue = new TypedValue();
        boolean value = typedArrayObtainStyledAttributes.getValue(zk0.MaterialTextAppearance_lineHeight, typedValue);
        if (!value) {
            value = typedArrayObtainStyledAttributes.getValue(zk0.MaterialTextAppearance_android_lineHeight, typedValue);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!value) {
            return 0;
        }
        int complexUnit = typedValue.getComplexUnit();
        int i2 = typedValue.data;
        return complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i2) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i2, context.getResources().getDisplayMetrics());
    }

    public static int a(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return 0;
    }

    public static final float a0(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "-1";
        }
        try {
            return URLEncoder.encode("&jump_from_where=" + str, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static final float b0(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String c(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "-1";
        }
        try {
            return URLEncoder.encode("&jump_from_where=" + str2 + str, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static void c0(Context context) {
        boolean z;
        boolean z2;
        if (context != null && context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        u30.i = context;
        ThreadPoolExecutor threadPoolExecutor = i51.a;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
            i51.b = "watch";
        } else if (packageManager.hasSystemFeature("android.software.leanback")) {
            i51.b = "tv";
        }
        p51 p51Var = n51.a;
        Context context2 = u30.i;
        p51Var.h = context2;
        try {
            PackageInfo packageInfo = context2.getPackageManager().getPackageInfo("com.oplus.stdid", 8);
            z = packageInfo != null && packageInfo.versionCode >= 1;
        } catch (PackageManager.NameNotFoundException e2) {
            x20.R("1078", e2);
        } catch (Exception e3) {
            x20.R("1079", e3);
        }
        u30.g = z;
        if (z) {
            u30.h = true;
        } else {
            u30.h = false;
            g = u30.i;
            p51 p51Var2 = r51.a;
            p51Var2.h = g;
            try {
                PackageInfo packageInfo2 = p51Var2.h.getPackageManager().getPackageInfo(i51.b("Y29tLmhleXRhcC5vcGVuaWQ="), 8);
                z2 = packageInfo2 != null && packageInfo2.versionCode >= 1;
                if (z2) {
                    ProviderInfo[] providerInfoArr = packageInfo2.providers;
                    if (providerInfoArr == null || providerInfoArr.length == 0) {
                        Log.e("IDHelper", "1089");
                    } else {
                        for (ProviderInfo providerInfo : providerInfoArr) {
                            if (providerInfo.authority.equals("com.oplus.omes.oaid_status_provider")) {
                                p51Var2.i = true;
                                break;
                            }
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException e4) {
                x20.R("1068", e4);
                z2 = false;
            } catch (Exception e5) {
                x20.R("1069", e5);
                z2 = false;
            }
            f = z2;
            if (z2) {
                m51.a.b = "OP_APP";
            } else {
                p51 p51Var3 = u51.a;
                p51Var3.h = g;
                try {
                    p51Var3.h.getPackageManager().getPackageInfo(i51.b("Y29tLmNvbG9yb3MubWNz"), 0);
                } catch (PackageManager.NameNotFoundException e6) {
                    x20.R("1072", e6);
                } catch (Exception e7) {
                    x20.R("1073", e7);
                }
                m51.a.b = "MCS_APP";
            }
            e = true;
        }
        u30.f = true;
    }

    public static JSONArray d(Context context, JSONObject jSONObject) {
        if (context != null && jSONObject != null) {
            vl.C("MergeSTConfigUtil", "getMetaListArray=" + jSONObject.toString());
            try {
                if (jSONObject.has("data") && !jSONObject.isNull("data")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    if (jSONObject2.has("metaList") && !jSONObject2.isNull("metaList")) {
                        return jSONObject2.getJSONArray("metaList");
                    }
                }
            } catch (JSONException e2) {
                vl.s0("MergeSTConfigUtil", "", e2);
            }
        }
        return null;
    }

    public static SSLSocketFactory d0(Context context) throws NoSuchAlgorithmException, KeyManagementException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                    SSLSessionCache sSLSessionCache = context == null ? null : new SSLSessionCache(context);
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                    sSLContext.getClientSessionContext().setSessionCacheSize(0);
                    sSLContext.getClientSessionContext().setSessionTimeout(604800);
                    if (sSLSessionCache != null) {
                        try {
                            SSLSessionCache.class.getMethod("install", SSLSessionCache.class, SSLContext.class).invoke(null, sSLSessionCache, sSLContext);
                        } catch (Exception unused) {
                        }
                    }
                    return sSLContext.getSocketFactory();
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException unused2) {
            throw new AssertionError();
        }
    }

    public static boolean e(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction(q20.f("Y29tLm9wcG8ubWFpbi5BQ1RJT05fTEFVTkNI"));
        intent.setFlags(268435456);
        intent.setPackage(q41.b(context));
        intent.setDataAndType(Uri.parse(str), q20.f("b3Bwby9sYXVuY2g="));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 32);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
            return false;
        }
        ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
        ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent2, DataTypeConstants.APP_START);
            return true;
        }
        context.startActivity(intent2);
        return true;
    }

    public static boolean f(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean f0(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean g(JSONArray jSONArray, JSONArray jSONArray2, HashSet hashSet) {
        boolean z = false;
        if (jSONArray.length() > 0 && jSONArray2.length() > 0) {
            int length = jSONArray2.length();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject != null && jSONObject.has("dataType") && !jSONObject.isNull("dataType")) {
                        String string = jSONObject.getString("dataType");
                        if (!TextUtils.isEmpty(string) && hashSet != null && !hashSet.contains(string)) {
                            jSONArray2.put(jSONObject);
                        }
                    }
                } catch (Exception e2) {
                    vl.s0("MergeSTConfigUtil", "", e2);
                }
            }
            if (jSONArray2.length() >= length) {
                vl.C("MergeSTConfigUtil", "onlineJsonArray length:" + jSONArray2.length() + ",originLength:" + length);
                z = true;
            }
        }
        vl.C("MergeSTConfigUtil", "mergeMetaFromLocalJson mergeResult:" + z);
        return z;
    }

    public static boolean g0(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean h(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 8192);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || !applicationInfo.enabled) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void i(Context context, Button button) {
        if (jd0.h(context) && (button instanceof MaterialButton)) {
            MaterialButton materialButton = (MaterialButton) button;
            materialButton.setBackgroundTintList(ColorStateList.valueOf(context.getColor(zg0.primaryColor)));
            materialButton.setTextColor(ColorStateList.valueOf(context.getColor(zg0.onPrimaryColor)));
            materialButton.setStrokeColor(ColorStateList.valueOf(context.getColor(R.color.transparent)));
            materialButton.setRippleColor(ColorStateList.valueOf(context.getColor(ah0.m3_button_ripple_color_selector)));
        }
    }

    public static boolean i0(View view) {
        int i;
        if (!(view.getLayoutParams() instanceof FrameLayout.LayoutParams) || (i = ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity) == -1) {
            i = 8388613;
        }
        return (Gravity.getAbsoluteGravity(i, view.getLayoutDirection()) & 7) == 5;
    }

    public static void j(Context context, Button button) {
        if (jd0.h(context) && (button instanceof MaterialButton)) {
            MaterialButton materialButton = (MaterialButton) button;
            materialButton.setBackgroundTintList(ColorStateList.valueOf(context.getColor(R.color.transparent)));
            materialButton.setTextColor(ColorStateList.valueOf(context.getColor(zg0.primaryColor)));
            materialButton.setStrokeColor(ColorStateList.valueOf(context.getColor(zg0.outlineVariantColor)));
            materialButton.setRippleColor(ColorStateList.valueOf(context.getColor(ah0.m3_button_ripple_color_selector)));
        }
    }

    public static void k(Context context, Button button) {
        if (jd0.h(context) && (button instanceof MaterialButton)) {
            MaterialButton materialButton = (MaterialButton) button;
            materialButton.setBackgroundTintList(ColorStateList.valueOf(context.getColor(R.color.transparent)));
            materialButton.setTextColor(ColorStateList.valueOf(context.getColor(zg0.primaryColor)));
            materialButton.setStrokeColor(ColorStateList.valueOf(context.getColor(R.color.transparent)));
            materialButton.setRippleColor(ColorStateList.valueOf(context.getColor(ah0.m3_text_button_ripple_color_selector)));
        }
    }

    public static ArrayList k0(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    arrayList.add(l0((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    arrayList.add(k0((JSONArray) obj));
                } else {
                    arrayList.add(obj);
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public static int l(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(q20.f("Y29tLm9wcG8ubWFya2V0"), 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (Exception e2) {
            if (!(e2 instanceof PackageManager.NameNotFoundException)) {
                return 0;
            }
            try {
                PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(q20.f("Y29tLmhleXRhcC5tYXJrZXQ="), 0);
                if (packageInfo2 != null) {
                    return packageInfo2.versionCode;
                }
                return 0;
            } catch (Exception unused) {
                return 0;
            }
        }
    }

    public static HashMap l0(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj = jSONObject.get(next);
                    if (obj instanceof JSONObject) {
                        map.put(next, l0((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        map.put(next, k0((JSONArray) obj));
                    } else {
                        map.put(next, obj);
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return map;
    }

    public static String m(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            if ("mk".equalsIgnoreCase(str)) {
                String strF = q20.f("Y29tLmhleXRhcC5tYXJrZXQ=");
                if (h(context, strF)) {
                    return strF;
                }
                String strF2 = q20.f("Y29tLm9wcG8ubWFya2V0");
                h(context, strF2);
                return strF2;
            }
            if ("gc".equalsIgnoreCase(str)) {
                String strF3 = q20.f("Y29tLm5lYXJtZS5nYW1lY2VudGVy");
                h(context, strF3);
                return strF3;
            }
            if ("mk".equalsIgnoreCase(str)) {
                String strF4 = q20.f("Y29tLmhleXRhcC50aGVtZXN0b3Jl");
                if (h(context, strF4)) {
                    return strF4;
                }
                String strF5 = q20.f("Y29tLm5lYXJtZS50aGVtZXN0b3Jl");
                h(context, strF5);
                return strF5;
            }
        }
        return null;
    }

    public static void m0(Activity activity, String str, String str2, String str3, String str4, boolean z) throws Throwable {
        s0.b().d(4);
        wq wqVar = d;
        if (wqVar == null) {
            wqVar = new wq();
            wqVar.a = activity;
            d = wqVar;
        }
        Context context = wqVar.a;
        if (lk.s(context, "/dtd")) {
            HashMap map = new HashMap();
            h10 h10Var = new h10();
            h10Var.Q = wqVar;
            h10Var.P = str2;
            VarHandle.storeStoreFence();
            Map map2 = (Map) new WeakReference(map).get();
            if (map2 != null) {
                map2.put("scheme", "oaps");
            }
            Map map3 = (Map) new WeakReference(map).get();
            if (map3 != null) {
                map3.put("host", "mk");
            }
            Map map4 = (Map) new WeakReference(map).get();
            if (map4 != null) {
                map4.put("path", "/dtd");
            }
            Map map5 = (Map) new WeakReference(map).get();
            if (map5 != null) {
                map5.put("pkg", str);
            }
            HashMap map6 = new HashMap();
            if (!TextUtils.isEmpty(str2)) {
                map6.put("enterMod", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                map6.put("enterMod2", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                map6.put("Ext-Module", str4);
            }
            map6.put("token", "d2e078841e5d6d39");
            if (!map6.isEmpty()) {
                map.putAll(map6);
            }
            if (z) {
                WeakReference weakReference = new WeakReference(map);
                Boolean bool = Boolean.TRUE;
                Map map7 = (Map) weakReference.get();
                if (map7 != null) {
                    map7.put("atd", bool);
                }
                Map map8 = (Map) new WeakReference(map).get();
                if (map8 != null) {
                    map8.put("ad", bool);
                }
            }
            ContentValues contentValues = new ContentValues();
            lk lkVar = new lk(9);
            lkVar.g = context;
            lkVar.h = map;
            lkVar.i = h10Var;
            lkVar.j = contentValues;
            lkVar.q();
        }
    }

    public static HashSet n(Context context, JSONObject jSONObject) {
        HashSet hashSet = null;
        if (context != null && jSONObject != null) {
            try {
                if (jSONObject.has("data") && !jSONObject.isNull("data")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    if (jSONObject2.has("metaList") && !jSONObject2.isNull("metaList")) {
                        JSONArray jSONArray = jSONObject2.getJSONArray("metaList");
                        if (jSONArray.length() > 0) {
                            HashSet hashSet2 = new HashSet();
                            if (jSONArray.length() > 0) {
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    try {
                                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                                        if (jSONObject3 != null && jSONObject3.has("dataType") && !jSONObject3.isNull("dataType")) {
                                            String string = jSONObject3.getString("dataType");
                                            if (TextUtils.isEmpty(string)) {
                                                continue;
                                            } else {
                                                hashSet2.add(string);
                                            }
                                        }
                                    } catch (JSONException e2) {
                                        vl.s0("MergeSTConfigUtil", "", e2);
                                    }
                                }
                            }
                            hashSet = hashSet2;
                        }
                    }
                }
            } catch (JSONException e3) {
                vl.s0("MergeSTConfigUtil", "", e3);
            }
        }
        StringBuilder sb = new StringBuilder("getOnlineDataTypeSet=");
        sb.append(hashSet != null ? hashSet : "false");
        vl.C("MergeSTConfigUtil", sb.toString());
        return hashSet;
    }

    public static JSONArray n0(List list) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Map) {
                jSONArray.put(o0((Map) obj));
            } else if (obj instanceof List) {
                jSONArray.put(n0((List) obj));
            } else if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                jSONArray.put(obj);
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    public static boolean o(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction(q20.f("Y29tLm9wcG8ubWFpbi5BQ1RJT05fTEFVTkNI"));
        intent.setPackage(q41.b(context));
        intent.setDataAndType(Uri.parse(str), q20.f("b3Bwby9sYXVuY2g="));
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 32);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            return false;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        context.startService(intent2);
        return true;
    }

    public static JSONObject o0(Map map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                Object value = entry.getValue();
                if (value instanceof Map) {
                    jSONObject.put((String) entry.getKey(), o0((Map) value));
                } else if (value instanceof List) {
                    jSONObject.put((String) entry.getKey(), n0((List) value));
                } else if ((value instanceof JSONObject) || (value instanceof JSONArray)) {
                    jSONObject.put((String) entry.getKey(), value);
                } else {
                    jSONObject.put((String) entry.getKey(), value);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public static boolean p(Context context, HashMap map) {
        String str;
        Object obj;
        try {
            Map map2 = (Map) new WeakReference(map).get();
            if (map2 != null) {
                obj = map2.get("host");
                if (obj == null) {
                    throw new aq("host");
                }
            } else {
                obj = null;
            }
            str = (String) obj;
        } catch (aq unused) {
            str = "";
        }
        return !"gc".equals(str) || a(context, q20.f("Y29tLm5lYXJtZS5nYW1lY2VudGVy")) >= 7300;
    }

    public static final long p0(long j, long j2) {
        return ct.a(a0(j) - a0(j2), b0(j) - b0(j2));
    }

    public static boolean q(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 8192) != null;
        } catch (Exception unused) {
        }
    }

    public static z90 q0(Context context) {
        z90 z90Var;
        Context applicationContext = context.getApplicationContext();
        z90 z90Var2 = c;
        if (z90Var2 != null) {
            return z90Var2;
        }
        synchronized (z90.class) {
            try {
                z90Var = c;
                if (z90Var == null) {
                    wq wqVar = new wq();
                    wqVar.a = applicationContext;
                    VarHandle.storeStoreFence();
                    z90Var = new z90(0);
                    z90Var.g = wqVar;
                    VarHandle.storeStoreFence();
                    c = z90Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z90Var;
    }

    public static String r(String str) {
        try {
            return new String(Base64.decode(str, 0), "UTF-8");
        } catch (Exception e2) {
            e2.getMessage();
            return "";
        }
    }

    public static void s(long j, s9 s9Var, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            u5.f("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((ByteString) arrayList4.get(i8)).c() < i7) {
                u5.f("Failed requirement.");
                return;
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i2);
        ByteString byteString2 = (ByteString) arrayList4.get(i3 - 1);
        if (i7 == byteString.c()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            ByteString byteString3 = (ByteString) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            byteString = byteString3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (byteString.f(i7) == byteString2.f(i7)) {
            int iMin = Math.min(byteString.c(), byteString2.c());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && byteString.f(i11) == byteString2.f(i11); i11++) {
                i10++;
            }
            long j3 = (s9Var.g / 4) + j + 2 + ((long) i10) + 1;
            s9Var.l(-i10);
            s9Var.l(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                s9Var.l(byteString.f(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((ByteString) arrayList4.get(i4)).c()) {
                    s9Var.l(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    u5.q("Check failed.");
                    return;
                }
            }
            s9 s9Var2 = new s9();
            s9Var.l(((int) ((s9Var2.g / 4) + j3)) * (-1));
            s(j3, s9Var2, i12, arrayList4, i4, i3, arrayList5);
            while (s9Var2.g(s9Var, 8192L) != -1) {
            }
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((ByteString) arrayList4.get(i14 - 1)).f(i7) != ((ByteString) arrayList4.get(i14)).f(i7)) {
                i13++;
            }
        }
        long j4 = (s9Var.g / 4) + j + 2 + ((long) (i13 * 2));
        s9Var.l(i13);
        s9Var.l(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            byte bF = ((ByteString) arrayList4.get(i15)).f(i7);
            if (i15 == i4 || bF != ((ByteString) arrayList4.get(i15 - 1)).f(i7)) {
                s9Var.l(bF & 255);
            }
        }
        s9 s9Var3 = new s9();
        int i16 = i4;
        while (i16 < i3) {
            byte bF2 = ((ByteString) arrayList4.get(i16)).f(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bF2 != ((ByteString) arrayList4.get(i18)).f(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((ByteString) arrayList4.get(i16)).c()) {
                s9Var.l(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
            } else {
                s9Var.l(((int) ((s9Var3.g / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
                s(j2, s9Var3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        while (s9Var3.g(s9Var, 8192L) != -1) {
        }
    }

    public static float x(float f2, float f3, float f4) {
        if (f2 < f3) {
            return f3;
        }
        return f2 > f4 ? f4 : f2;
    }

    public static int y(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        return i > i3 ? i3 : i;
    }

    public static final long z0(long j, long j2) {
        return ct.a(a0(j2) + a0(j), b0(j2) + b0(j));
    }

    public int A(View view, int i) {
        return 0;
    }

    public abstract boolean C0(View view, float f2);

    public abstract boolean F0(View view, int i);

    public abstract void I0(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    public abstract int J(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract void J0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);

    public abstract int N();

    public abstract int O();

    public abstract int R();

    public abstract int S();

    public abstract int U(View view);

    public abstract int V(CoordinatorLayout coordinatorLayout);

    public abstract int W();

    public int Y(View view) {
        return 0;
    }

    public int Z() {
        return 0;
    }

    public abstract boolean e0(float f2);

    public abstract boolean h0(View view);

    public abstract boolean j0(float f2, float f3);

    public void r0(int i, int i2) {
    }

    public void s0() {
    }

    public abstract int t(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract void t0(int i);

    public abstract float u(int i);

    public abstract void u0(Typeface typeface);

    public void v(int i) {
        Handler handler = new Handler(Looper.getMainLooper());
        u50 u50Var = new u50(1);
        u50Var.h = this;
        u50Var.g = i;
        VarHandle.storeStoreFence();
        handler.post(u50Var);
    }

    public void v0(View view, int i) {
    }

    public void w(Typeface typeface) {
        Handler handler = new Handler(Looper.getMainLooper());
        b4 b4Var = new b4(5);
        b4Var.g = this;
        b4Var.h = typeface;
        VarHandle.storeStoreFence();
        handler.post(b4Var);
    }

    public void w0(int i) {
    }

    public abstract void x0(View view, int i, int i2);

    public abstract void y0(View view, float f2, float f3);

    public abstract int z(View view, int i);
}
