package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.s;
import com.android.packageinstaller.oplus.common.BaseActivity;
import com.cdo.oaps.aq;
import com.heytap.openid.sdk.HeytapIDSDK;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.drs.statistics.OplusTrack;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.builders.ListBuilder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class u30 implements is0 {
    public static volatile String a = "";
    public static String b = "";
    public static String c = "";
    public static l20 d = null;
    public static boolean e = false;
    public static boolean f = false;
    public static boolean g = false;
    public static boolean h = false;
    public static Context i;

    public static String A(Context context) {
        if (!q20.D(b)) {
            l.o(new StringBuilder("get Region result ="), b, "RegionTool");
            return b;
        }
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.opos.cmn.biz.ext.prefs", 0);
            String string = sharedPreferences != null ? sharedPreferences.getString("LAST_REGION", "") : "";
            vl.C("SPUtils", "getLastRegion=" + string);
            b = string;
        }
        if (q20.D(b)) {
            b = ab0.b();
            l.o(new StringBuilder("get region by os:"), b, "RegionTool");
            if (q20.D(b)) {
                b = "CN";
                vl.C("RegionTool", "set default region");
            }
        }
        return b;
    }

    public static String B(Context context) {
        String strW = "";
        try {
            StringBuilder sb = new StringBuilder("$1\u0001$");
            sb.append(x(context));
            sb.append("\u0001$");
            sb.append(he0.a(context, context.getPackageName()));
            sb.append("\u0001$");
            String str = Build.MODEL;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append("\u0001$");
            sb.append(xx0.v(context));
            sb.append("\u0001$");
            sb.append(A(context));
            sb.append("\u0001$");
            strW = u41.w(sb.toString());
        } catch (Exception e2) {
            vl.s0("RouteDataTool", "", e2);
        }
        vl.C("RouteDataTool", "getRouteDataValue=" + strW);
        return strW;
    }

    public static String C(Context context) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(c) && context != null) {
            if (d == null) {
                ConcurrentHashMap concurrentHashMap = l20.b;
                l20 l20Var = (l20) concurrentHashMap.get("drs_sdk_storage");
                if (l20Var == null) {
                    synchronized (concurrentHashMap) {
                        try {
                            l20Var = (l20) concurrentHashMap.get("drs_sdk_storage");
                            if (l20Var == null) {
                                l20Var = new l20();
                                qc qcVar = new qc(11);
                                try {
                                    sharedPreferences = context.getApplicationContext().getSharedPreferences("drs_sdk_storage", 0);
                                } catch (Throwable unused) {
                                    sharedPreferences = null;
                                }
                                qcVar.g = sharedPreferences;
                                VarHandle.storeStoreFence();
                                l20Var.a = qcVar;
                                VarHandle.storeStoreFence();
                                l20.b.put("drs_sdk_storage", l20Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                d = l20Var;
            }
            I();
        }
        if (TextUtils.isEmpty(c) && d != null) {
            I();
        }
        String str = c;
        return str != null ? str : "";
    }

    public static boolean D(int i2) {
        if (i2 == 0) {
            return false;
        }
        ThreadLocal threadLocal = vi.a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        if (dArr.length != 3) {
            u5.f("outXyz must have a length of 3.");
            return false;
        }
        double d2 = ((double) iRed) / 255.0d;
        double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) iGreen) / 255.0d;
        double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = ((double) iBlue) / 255.0d;
        double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public static boolean E(MotionEvent motionEvent, int i2) {
        return (motionEvent.getSource() & i2) == i2;
    }

    public static boolean F(BaseActivity baseActivity) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) baseActivity.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) ? false : true;
    }

    public static int G(int i2, float f2, int i3) {
        return vi.c(vi.f(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    public static float H(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static void I() {
        try {
            l20 l20Var = d;
            if (l20Var != null) {
                SharedPreferences sharedPreferences = (SharedPreferences) l20Var.a.g;
                boolean zContains = false;
                if (sharedPreferences != null) {
                    try {
                        zContains = sharedPreferences.contains("USERTOKEN");
                    } catch (Throwable unused) {
                    }
                }
                if (zContains) {
                    String string = "";
                    SharedPreferences sharedPreferences2 = (SharedPreferences) d.a.g;
                    if (sharedPreferences2 != null) {
                        try {
                            string = sharedPreferences2.getString("USERTOKEN", "");
                        } catch (Throwable unused2) {
                        }
                    }
                    c = string;
                }
            }
        } catch (Exception e2) {
            q20.p("DRS_SDK_COMMON_UserTokenHelper", "loadFromCacheIfPossible error: " + e2.getMessage());
        }
    }

    public static Typeface J(Configuration configuration, Typeface typeface) {
        int i2 = configuration.fontWeightAdjustment;
        if (i2 == Integer.MAX_VALUE || i2 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, m20.y(typeface.getWeight() + configuration.fontWeightAdjustment, 1, DataTypeConstants.APP_START), typeface.isItalic());
    }

    public static void K(Context context, String str, HashMap map) {
        OplusTrack.getInstance("20092").onCommon(context, "KVEvent", str, map);
    }

    public static ArrayList L(ArrayList arrayList, Object obj) {
        if (arrayList == null) {
            return arrayList;
        }
        arrayList.remove(obj);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final void M(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static int N(Context context, TypedValue typedValue) {
        int i2 = typedValue.resourceId;
        return i2 != 0 ? context.getColor(i2) : typedValue.data;
    }

    public static final String O(Object[] objArr, int i2, int i3, q qVar) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == qVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006c A[PHI: r15
  0x006c: PHI (r15v3 long) = (r15v2 long), (r15v4 long) binds: [B:30:0x005f, B:34:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a A[LOOP:0: B:25:0x004c->B:39:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0078 A[SYNTHETIC] */
    public static final long P(String str, long j, long j2, long j3) {
        String property;
        Long lValueOf;
        boolean z;
        long j4;
        int i2;
        int i3;
        long j5;
        int i4 = vu0.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        int length = property.length();
        if (length != 0) {
            int i5 = 0;
            char cCharAt = property.charAt(0);
            long j6 = -9223372036854775807L;
            if (cCharAt < '0') {
                z = true;
                if (length != 1) {
                    if (cCharAt == '+') {
                        z = false;
                        i5 = 1;
                    } else if (cCharAt == '-') {
                        j6 = Long.MIN_VALUE;
                        i5 = 1;
                    }
                }
                lValueOf = null;
                break;
            }
            z = false;
            long j7 = 0;
            long j8 = -256204778801521550L;
            while (true) {
                if (i5 >= length) {
                    if (!z) {
                        lValueOf = Long.valueOf(-j7);
                        break;
                    }
                    lValueOf = Long.valueOf(j7);
                    break;
                }
                int iDigit = Character.digit((int) property.charAt(i5), 10);
                if (iDigit >= 0) {
                    if (j7 >= j8) {
                        j4 = j7 * 10;
                        i2 = length;
                        i3 = i5;
                        j5 = iDigit;
                        if (j4 < j6 + j5) {
                            j7 = j4 - j5;
                            i5 = i3 + 1;
                            length = i2;
                        }
                    } else if (j8 == -256204778801521550L) {
                        j8 = j6 / 10;
                        if (j7 >= j8) {
                            j4 = j7 * 10;
                            i2 = length;
                            i3 = i5;
                            j5 = iDigit;
                            if (j4 < j6 + j5) {
                                j7 = j4 - j5;
                                i5 = i3 + 1;
                                length = i2;
                            }
                        }
                    }
                }
                lValueOf = null;
                break;
            }
        }
        lValueOf = null;
        break;
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int Q(int i2, int i3, String str) {
        return (int) P(str, i2, 1L, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final jo0 R(jo0 jo0Var, Matrix matrix) {
        jo0Var.getClass();
        sn0 sn0Var = new sn0(13);
        sn0Var.g = new float[2];
        sn0Var.h = matrix;
        VarHandle.storeStoreFence();
        long jE0 = m20.E0(ct.a(jo0Var.b, jo0Var.c), sn0Var);
        ListBuilder listBuilderB = vl.B();
        List list = jo0Var.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            listBuilderB.add(((us) list.get(i2)).a(sn0Var));
        }
        return new jo0(listBuilderB.i(), m20.a0(jE0), m20.b0(jE0));
    }

    public static int a(String str) {
        if ("4".equals(str)) {
            return 1607;
        }
        if ("6".equals(str)) {
            return 1609;
        }
        if ("8".equals(str)) {
            return 1611;
        }
        if ("7".equals(str)) {
            return 1610;
        }
        return "5".equals(str) ? 1608 : 1607;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0198  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:129:0x0218  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:151:0x028b  */
    /* JADX WARN: Code duplicated, block: B:154:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:185:0x0367  */
    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    /* JADX WARN: Code duplicated, block: B:296:0x059e  */
    /* JADX WARN: Code duplicated, block: B:300:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:307:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:308:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x011a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Code duplicated, block: B:80:0x0157  */
    /* JADX WARN: Code duplicated, block: B:87:0x016a  */
    /* JADX WARN: Code duplicated, block: B:94:0x017d  */
    public static cj c(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        String str3;
        int i2;
        String string;
        a6 a6Var;
        cj cjVar;
        int i3;
        int i4;
        ArrayList arrayListI;
        ArrayList arrayListI2;
        ArrayList arrayListI3;
        long j;
        int i5;
        int i6;
        int i7;
        ArrayList arrayListI4;
        ArrayList arrayListI5;
        ArrayList arrayListI6;
        String str4;
        ArrayList arrayListI7;
        String str5;
        int i8;
        ArrayList arrayListI8;
        yt0 yt0Var;
        JSONObject jSONObject2;
        String str6;
        String strA;
        lk lkVar;
        lk lkVar2;
        yt0 yt0Var2;
        HashMap map;
        String str7;
        String str8;
        String str9;
        String str10;
        String string2;
        String str11;
        String string3;
        String string4;
        int i9;
        String string5;
        String string6;
        String str12 = "judgePosid";
        String str13 = "split";
        String str14 = "uploadFlag";
        String str15 = "aggrFlag";
        String str16 = "immFlag";
        String str17 = "eventKeys";
        String str18 = "url";
        String str19 = "setName";
        String str20 = "eventValue";
        String str21 = "category";
        String str22 = "dataType";
        vl.C("WrapSTConfigUtil", "st config read form jsonObject");
        if (jSONObject != null) {
            try {
                if (jSONObject.has("code")) {
                    try {
                        if (jSONObject.isNull("code")) {
                            i2 = 0;
                        } else {
                            i2 = jSONObject.getInt("code");
                        }
                        if (jSONObject.has("msg") || jSONObject.isNull("msg")) {
                            string = null;
                        } else {
                            string = jSONObject.getString("msg");
                        }
                        if (jSONObject.has("data") || jSONObject.isNull("data")) {
                            str = "";
                            str2 = "WrapSTConfigUtil";
                            a6Var = null;
                        } else {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                            String str23 = "noCollect";
                            String str24 = "md5Encrypt";
                            String str25 = "sha256Encrypt";
                            String str26 = "aesEncrypt";
                            String str27 = "modifyTime";
                            String str28 = "batchNums";
                            if (jSONObject3.has("strategy")) {
                                try {
                                    if (jSONObject3.isNull("strategy")) {
                                        str28 = "batchNums";
                                        str24 = "md5Encrypt";
                                        str25 = "sha256Encrypt";
                                        str23 = "noCollect";
                                        str26 = "aesEncrypt";
                                        str27 = "modifyTime";
                                        str2 = "WrapSTConfigUtil";
                                        str = "";
                                        jSONObject2 = jSONObject3;
                                        yt0Var = null;
                                    } else {
                                        JSONObject jSONObject4 = jSONObject3.getJSONObject("strategy");
                                        if (jSONObject4.has("frequencyTime")) {
                                            try {
                                                if (jSONObject4.isNull("frequencyTime")) {
                                                    i3 = 0;
                                                } else {
                                                    i3 = jSONObject4.getInt("frequencyTime");
                                                }
                                                if (jSONObject4.has("batchNums") || jSONObject4.isNull("batchNums")) {
                                                    i4 = 0;
                                                } else {
                                                    i4 = jSONObject4.getInt("batchNums");
                                                }
                                                if (jSONObject4.has("headKeys") || jSONObject4.isNull("headKeys")) {
                                                    arrayListI = null;
                                                } else {
                                                    arrayListI = i(jSONObject4.getString("headKeys"));
                                                }
                                                if (jSONObject4.has("bodyKeys") || jSONObject4.isNull("bodyKeys")) {
                                                    arrayListI2 = null;
                                                } else {
                                                    arrayListI2 = i(jSONObject4.getString("bodyKeys"));
                                                }
                                                if (jSONObject4.has("dms") || jSONObject4.isNull("dms")) {
                                                    arrayListI3 = null;
                                                } else {
                                                    arrayListI3 = i(jSONObject4.getString("dms"));
                                                }
                                                if (jSONObject4.has("modifyTime") || jSONObject4.isNull("modifyTime")) {
                                                    j = 0;
                                                } else {
                                                    j = jSONObject4.getLong("modifyTime");
                                                }
                                                if (jSONObject4.has("wfTime") || jSONObject4.isNull("wfTime")) {
                                                    i5 = 0;
                                                } else {
                                                    i5 = jSONObject4.getInt("wfTime");
                                                }
                                                if (jSONObject4.has("triggerNums") || jSONObject4.isNull("triggerNums")) {
                                                    i6 = 0;
                                                } else {
                                                    i6 = jSONObject4.getInt("triggerNums");
                                                }
                                                if (jSONObject4.has("prtflg") || jSONObject4.isNull("prtflg")) {
                                                    i7 = 0;
                                                } else {
                                                    i7 = jSONObject4.getInt("prtflg");
                                                }
                                                if (jSONObject4.has("aesEncrypt") || jSONObject4.isNull("aesEncrypt")) {
                                                    arrayListI4 = null;
                                                } else {
                                                    arrayListI4 = i(jSONObject4.getString("aesEncrypt"));
                                                }
                                                if (jSONObject4.has("sha256Encrypt") || jSONObject4.isNull("sha256Encrypt")) {
                                                    arrayListI5 = null;
                                                } else {
                                                    arrayListI5 = i(jSONObject4.getString("sha256Encrypt"));
                                                }
                                                if (jSONObject4.has("md5Encrypt") || jSONObject4.isNull("md5Encrypt")) {
                                                    arrayListI6 = null;
                                                } else {
                                                    arrayListI6 = i(jSONObject4.getString("md5Encrypt"));
                                                }
                                                if (jSONObject4.has("noCollect") || jSONObject4.isNull("noCollect")) {
                                                    str4 = "reportLimit";
                                                    arrayListI7 = null;
                                                } else {
                                                    str4 = "reportLimit";
                                                    arrayListI7 = i(jSONObject4.getString("noCollect"));
                                                }
                                                if (jSONObject4.has(str4) || jSONObject4.isNull(str4)) {
                                                    str5 = "extKeys";
                                                    i8 = 0;
                                                } else {
                                                    i8 = jSONObject4.getInt(str4);
                                                    str5 = "extKeys";
                                                }
                                                if (jSONObject4.has(str5) || jSONObject4.isNull(str5)) {
                                                    i8 = i8;
                                                    str2 = "WrapSTConfigUtil";
                                                    str = "";
                                                    jSONObject3 = jSONObject3;
                                                    arrayListI8 = null;
                                                } else {
                                                    String string7 = jSONObject4.getString(str5);
                                                    try {
                                                        if (TextUtils.isEmpty(string7)) {
                                                            str6 = "";
                                                            str2 = "WrapSTConfigUtil";
                                                        } else {
                                                            try {
                                                                strA = x20.A(string7);
                                                                i8 = i8;
                                                                str2 = "WrapSTConfigUtil";
                                                                str = "";
                                                                jSONObject3 = jSONObject3;
                                                            } catch (Exception e2) {
                                                                str6 = "";
                                                                str2 = "WrapSTConfigUtil";
                                                                try {
                                                                    vl.s0(str2, str6, e2);
                                                                    strA = str6;
                                                                    str = strA;
                                                                } catch (JSONException e3) {
                                                                    e = e3;
                                                                    str = str6;
                                                                    str3 = str;
                                                                    vl.s0(str2, str3, e);
                                                                    cjVar = null;
                                                                    if (cjVar == null) {
                                                                        string6 = "null";
                                                                    } else {
                                                                        string6 = cjVar.toString();
                                                                    }
                                                                    vl.C(str2, "wrapSTConfigEntityFromJson stConfigEntity=".concat(string6));
                                                                    return cjVar;
                                                                }
                                                            }
                                                            vl.C(str2, "urlDecodeString before:" + string7 + ",after:" + strA);
                                                            arrayListI8 = i(strA);
                                                        }
                                                        vl.C(str2, "urlDecodeString before:" + string7 + ",after:" + strA);
                                                        arrayListI8 = i(strA);
                                                    } catch (JSONException e4) {
                                                        e = e4;
                                                        str3 = str;
                                                        vl.s0(str2, str3, e);
                                                        cjVar = null;
                                                        if (cjVar == null) {
                                                            string6 = "null";
                                                        } else {
                                                            string6 = cjVar.toString();
                                                        }
                                                        vl.C(str2, "wrapSTConfigEntityFromJson stConfigEntity=".concat(string6));
                                                        return cjVar;
                                                    }
                                                    strA = str6;
                                                    str = strA;
                                                }
                                                yt0Var = new yt0();
                                                yt0Var.a = i3;
                                                yt0Var.b = i4;
                                                yt0Var.c = arrayListI;
                                                yt0Var.d = arrayListI2;
                                                yt0Var.e = arrayListI3;
                                                yt0Var.f = j;
                                                yt0Var.g = i5;
                                                yt0Var.h = i6;
                                                yt0Var.i = i7;
                                                yt0Var.j = arrayListI4;
                                                yt0Var.k = arrayListI5;
                                                yt0Var.l = arrayListI6;
                                                yt0Var.m = arrayListI7;
                                                yt0Var.n = i8;
                                                yt0Var.o = arrayListI8;
                                                VarHandle.storeStoreFence();
                                                jSONObject2 = jSONObject3;
                                            } catch (JSONException e5) {
                                                e = e5;
                                                str3 = "";
                                                str2 = "WrapSTConfigUtil";
                                                vl.s0(str2, str3, e);
                                                cjVar = null;
                                            }
                                        } else {
                                            i3 = 0;
                                            if (jSONObject4.has("batchNums")) {
                                                i4 = 0;
                                            } else {
                                                i4 = 0;
                                            }
                                            if (jSONObject4.has("headKeys")) {
                                                arrayListI = null;
                                            } else {
                                                arrayListI = null;
                                            }
                                            if (jSONObject4.has("bodyKeys")) {
                                                arrayListI2 = null;
                                            } else {
                                                arrayListI2 = null;
                                            }
                                            if (jSONObject4.has("dms")) {
                                                arrayListI3 = null;
                                            } else {
                                                arrayListI3 = null;
                                            }
                                            if (jSONObject4.has("modifyTime")) {
                                                j = 0;
                                            } else {
                                                j = 0;
                                            }
                                            if (jSONObject4.has("wfTime")) {
                                                i5 = 0;
                                            } else {
                                                i5 = 0;
                                            }
                                            if (jSONObject4.has("triggerNums")) {
                                                i6 = 0;
                                            } else {
                                                i6 = 0;
                                            }
                                            if (jSONObject4.has("prtflg")) {
                                                i7 = 0;
                                            } else {
                                                i7 = 0;
                                            }
                                            if (jSONObject4.has("aesEncrypt")) {
                                                arrayListI4 = null;
                                            } else {
                                                arrayListI4 = null;
                                            }
                                            if (jSONObject4.has("sha256Encrypt")) {
                                                arrayListI5 = null;
                                            } else {
                                                arrayListI5 = null;
                                            }
                                            if (jSONObject4.has("md5Encrypt")) {
                                                arrayListI6 = null;
                                            } else {
                                                arrayListI6 = null;
                                            }
                                            if (jSONObject4.has("noCollect")) {
                                                str4 = "reportLimit";
                                                arrayListI7 = null;
                                            } else {
                                                str4 = "reportLimit";
                                                arrayListI7 = null;
                                            }
                                            if (jSONObject4.has(str4)) {
                                                str5 = "extKeys";
                                                i8 = 0;
                                            } else {
                                                str5 = "extKeys";
                                                i8 = 0;
                                            }
                                            if (jSONObject4.has(str5)) {
                                                i8 = i8;
                                                str2 = "WrapSTConfigUtil";
                                                str = "";
                                                jSONObject3 = jSONObject3;
                                                arrayListI8 = null;
                                                yt0Var = new yt0();
                                                yt0Var.a = i3;
                                                yt0Var.b = i4;
                                                yt0Var.c = arrayListI;
                                                yt0Var.d = arrayListI2;
                                                yt0Var.e = arrayListI3;
                                                yt0Var.f = j;
                                                yt0Var.g = i5;
                                                yt0Var.h = i6;
                                                yt0Var.i = i7;
                                                yt0Var.j = arrayListI4;
                                                yt0Var.k = arrayListI5;
                                                yt0Var.l = arrayListI6;
                                                yt0Var.m = arrayListI7;
                                                yt0Var.n = i8;
                                                yt0Var.o = arrayListI8;
                                                VarHandle.storeStoreFence();
                                                jSONObject2 = jSONObject3;
                                            } else {
                                                i8 = i8;
                                                str2 = "WrapSTConfigUtil";
                                                str = "";
                                                jSONObject3 = jSONObject3;
                                                arrayListI8 = null;
                                                yt0Var = new yt0();
                                                yt0Var.a = i3;
                                                yt0Var.b = i4;
                                                yt0Var.c = arrayListI;
                                                yt0Var.d = arrayListI2;
                                                yt0Var.e = arrayListI3;
                                                yt0Var.f = j;
                                                yt0Var.g = i5;
                                                yt0Var.h = i6;
                                                yt0Var.i = i7;
                                                yt0Var.j = arrayListI4;
                                                yt0Var.k = arrayListI5;
                                                yt0Var.l = arrayListI6;
                                                yt0Var.m = arrayListI7;
                                                yt0Var.n = i8;
                                                yt0Var.o = arrayListI8;
                                                VarHandle.storeStoreFence();
                                                jSONObject2 = jSONObject3;
                                            }
                                        }
                                    }
                                    try {
                                        if (jSONObject2.has(r28) || jSONObject2.isNull(r28)) {
                                            lkVar = null;
                                        } else {
                                            JSONObject jSONObject5 = jSONObject2.getJSONObject("encrypt");
                                            String str29 = str26;
                                            ArrayList arrayListI9 = (!jSONObject5.has(str29) || jSONObject5.isNull(str29)) ? null : i(jSONObject5.getString(str29));
                                            ArrayList arrayListI10 = (!jSONObject5.has(str25) || jSONObject5.isNull(str25)) ? null : i(jSONObject5.getString(str25));
                                            ArrayList arrayListI11 = (!jSONObject5.has(str24) || jSONObject5.isNull(str24)) ? null : i(jSONObject5.getString(str24));
                                            ArrayList arrayListI12 = (!jSONObject5.has(str23) || jSONObject5.isNull(str23)) ? null : i(jSONObject5.getString(str23));
                                            lkVar = new lk(5);
                                            lkVar.g = arrayListI9;
                                            lkVar.h = arrayListI10;
                                            lkVar.i = arrayListI11;
                                            lkVar.j = arrayListI12;
                                            VarHandle.storeStoreFence();
                                        }
                                        if (jSONObject2.has(r27) || jSONObject2.isNull(r27)) {
                                            lkVar2 = lkVar;
                                            yt0Var2 = yt0Var;
                                            str2 = str2;
                                            map = null;
                                            a6Var = new a6(7);
                                            a6Var.i = yt0Var2;
                                            a6Var.h = map;
                                            a6Var.g = lkVar2;
                                            VarHandle.storeStoreFence();
                                        } else {
                                            JSONArray jSONArray = jSONObject2.getJSONArray("metaList");
                                            if (jSONArray.length() > 0) {
                                                map = new HashMap();
                                                int i10 = 0;
                                                while (i10 < jSONArray.length()) {
                                                    JSONObject jSONObject6 = jSONArray.getJSONObject(i10);
                                                    if (jSONObject6 != null) {
                                                        str22 = str22;
                                                        if (!jSONObject6.has(str22) || jSONObject6.isNull(str22)) {
                                                            string2 = str;
                                                            str11 = null;
                                                        } else {
                                                            string2 = jSONObject6.getString(str22);
                                                            str11 = string2;
                                                        }
                                                        str21 = str21;
                                                        int i11 = (!jSONObject6.has(str21) || jSONObject6.isNull(str21)) ? 0 : jSONObject6.getInt(str21);
                                                        int i12 = (!jSONObject6.has(str20) || jSONObject6.isNull(str20)) ? 0 : jSONObject6.getInt(str20);
                                                        if (!jSONObject6.has(str19) || jSONObject6.isNull(str19)) {
                                                            str10 = str18;
                                                            string3 = null;
                                                        } else {
                                                            string3 = jSONObject6.getString(str19);
                                                            str10 = str18;
                                                        }
                                                        if (!jSONObject6.has(str10) || jSONObject6.isNull(str10)) {
                                                            str9 = str17;
                                                            string4 = null;
                                                        } else {
                                                            string4 = jSONObject6.getString(str10);
                                                            str9 = str17;
                                                        }
                                                        ArrayList arrayListI13 = (!jSONObject6.has(str9) || jSONObject6.isNull(str9)) ? null : i(jSONObject6.getString(str9));
                                                        int i13 = (!jSONObject6.has(str16) || jSONObject6.isNull(str16)) ? 0 : jSONObject6.getInt(str16);
                                                        int i14 = (!jSONObject6.has(str15) || jSONObject6.isNull(str15)) ? 0 : jSONObject6.getInt(str15);
                                                        str28 = str28;
                                                        if (!jSONObject6.has(str28) || jSONObject6.isNull(str28)) {
                                                            str8 = str14;
                                                            i9 = 0;
                                                        } else {
                                                            str8 = str14;
                                                            i9 = jSONObject6.getInt(str28);
                                                        }
                                                        int i15 = (!jSONObject6.has(str8) || jSONObject6.isNull(str8)) ? 0 : jSONObject6.getInt(str8);
                                                        str27 = str27;
                                                        try {
                                                            long j2 = (!jSONObject6.has(str27) || jSONObject6.isNull(str27)) ? 0L : jSONObject6.getLong(str27);
                                                            if (!jSONObject6.has(str13) || jSONObject6.isNull(str13)) {
                                                                str7 = str12;
                                                                string5 = null;
                                                            } else {
                                                                str7 = str12;
                                                                string5 = jSONObject6.getString(str13);
                                                            }
                                                            ArrayList arrayListI14 = (!jSONObject6.has(str7) || jSONObject6.isNull(str7)) ? null : i(jSONObject6.getString(str7));
                                                            r70 r70Var = new r70();
                                                            r70Var.a = str11;
                                                            r70Var.b = i11;
                                                            r70Var.c = i12;
                                                            r70Var.d = string3;
                                                            r70Var.e = string4;
                                                            r70Var.f = arrayListI13;
                                                            r70Var.g = i13;
                                                            r70Var.h = i14;
                                                            r70Var.i = i9;
                                                            r70Var.j = i15;
                                                            r70Var.k = j2;
                                                            r70Var.l = string5;
                                                            r70Var.m = arrayListI14;
                                                            VarHandle.storeStoreFence();
                                                            map.put(string2, r70Var);
                                                        } catch (JSONException e6) {
                                                            e = e6;
                                                            str2 = str2;
                                                            str3 = str;
                                                            vl.s0(str2, str3, e);
                                                            cjVar = null;
                                                            if (cjVar == null) {
                                                                string6 = "null";
                                                            } else {
                                                                string6 = cjVar.toString();
                                                            }
                                                            vl.C(str2, "wrapSTConfigEntityFromJson stConfigEntity=".concat(string6));
                                                            return cjVar;
                                                        }
                                                    } else {
                                                        lkVar = lkVar;
                                                        str2 = str2;
                                                        str7 = str12;
                                                        str8 = str14;
                                                        str19 = str19;
                                                        str20 = str20;
                                                        jSONArray = jSONArray;
                                                        yt0Var = yt0Var;
                                                        str9 = str17;
                                                        str10 = str18;
                                                        i10 = i10;
                                                    }
                                                    i10++;
                                                    yt0Var = yt0Var;
                                                    str18 = str10;
                                                    jSONArray = jSONArray;
                                                    str17 = str9;
                                                    str20 = str20;
                                                    str2 = str2;
                                                    lkVar = lkVar;
                                                    str12 = str7;
                                                    str19 = str19;
                                                    str14 = str8;
                                                }
                                                lkVar2 = lkVar;
                                                yt0Var2 = yt0Var;
                                                str2 = str2;
                                            } else {
                                                lkVar2 = lkVar;
                                                yt0Var2 = yt0Var;
                                                str2 = str2;
                                                map = null;
                                            }
                                            a6Var = new a6(7);
                                            a6Var.i = yt0Var2;
                                            a6Var.h = map;
                                            a6Var.g = lkVar2;
                                            VarHandle.storeStoreFence();
                                        }
                                    } catch (JSONException e7) {
                                        e = e7;
                                        str3 = str;
                                        vl.s0(str2, str3, e);
                                        cjVar = null;
                                    }
                                } catch (JSONException e8) {
                                    e = e8;
                                    str2 = "WrapSTConfigUtil";
                                    str = "";
                                }
                            } else {
                                str28 = "batchNums";
                                str24 = "md5Encrypt";
                                str25 = "sha256Encrypt";
                                str23 = "noCollect";
                                str26 = "aesEncrypt";
                                str27 = "modifyTime";
                                str2 = "WrapSTConfigUtil";
                                str = "";
                                jSONObject2 = jSONObject3;
                                yt0Var = null;
                                if (jSONObject2.has(r28)) {
                                    lkVar = null;
                                } else {
                                    lkVar = null;
                                }
                                if (jSONObject2.has(r27)) {
                                    lkVar2 = lkVar;
                                    yt0Var2 = yt0Var;
                                    str2 = str2;
                                    map = null;
                                    a6Var = new a6(7);
                                    a6Var.i = yt0Var2;
                                    a6Var.h = map;
                                    a6Var.g = lkVar2;
                                    VarHandle.storeStoreFence();
                                } else {
                                    lkVar2 = lkVar;
                                    yt0Var2 = yt0Var;
                                    str2 = str2;
                                    map = null;
                                    a6Var = new a6(7);
                                    a6Var.i = yt0Var2;
                                    a6Var.h = map;
                                    a6Var.g = lkVar2;
                                    VarHandle.storeStoreFence();
                                }
                            }
                        }
                        cj cjVar2 = new cj();
                        cjVar2.b = i2;
                        cjVar2.c = string;
                        cjVar2.d = a6Var;
                        VarHandle.storeStoreFence();
                        cjVar = cjVar2;
                        str2 = str2;
                    } catch (JSONException e9) {
                        e = e9;
                        str2 = "WrapSTConfigUtil";
                        str3 = "";
                        vl.s0(str2, str3, e);
                        cjVar = null;
                        if (cjVar == null) {
                            string6 = "null";
                        } else {
                            string6 = cjVar.toString();
                        }
                        vl.C(str2, "wrapSTConfigEntityFromJson stConfigEntity=".concat(string6));
                        return cjVar;
                    }
                } else {
                    i2 = 0;
                    if (jSONObject.has("msg")) {
                        string = null;
                    } else {
                        string = null;
                    }
                    if (jSONObject.has("data")) {
                        str = "";
                        str2 = "WrapSTConfigUtil";
                        a6Var = null;
                        cj cjVar3 = new cj();
                        cjVar3.b = i2;
                        cjVar3.c = string;
                        cjVar3.d = a6Var;
                        VarHandle.storeStoreFence();
                        cjVar = cjVar3;
                        str2 = str2;
                    } else {
                        str = "";
                        str2 = "WrapSTConfigUtil";
                        a6Var = null;
                        cj cjVar4 = new cj();
                        cjVar4.b = i2;
                        cjVar4.c = string;
                        cjVar4.d = a6Var;
                        VarHandle.storeStoreFence();
                        cjVar = cjVar4;
                        str2 = str2;
                    }
                }
            } catch (JSONException e10) {
                e = e10;
                str = "";
                str2 = "WrapSTConfigUtil";
            }
            if (cjVar == null) {
                string6 = "null";
            } else {
                string6 = cjVar.toString();
            }
            vl.C(str2, "wrapSTConfigEntityFromJson stConfigEntity=".concat(string6));
            return cjVar;
        }
        str2 = "WrapSTConfigUtil";
        cjVar = null;
        if (cjVar == null) {
            string6 = "null";
        } else {
            string6 = cjVar.toString();
        }
        vl.C(str2, "wrapSTConfigEntityFromJson stConfigEntity=".concat(string6));
        return cjVar;
    }

    public static String d(Context context) {
        String str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!e) {
                HeytapIDSDK.init(context);
                e = true;
            }
            String guid = HeytapIDSDK.isSupported() ? HeytapIDSDK.getGUID(context) : "";
            try {
                vl.C("IdentifierManager", "getGUID costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " result=" + guid);
                return guid;
            } catch (Exception e2) {
                str = guid;
                e = e2;
                vl.s0("IdentifierManager", "", e);
                return str;
            }
        } catch (Exception e3) {
            e = e3;
            str = "";
        }
    }

    public static String f(Context context, o1 o1Var) {
        String str;
        boolean zF;
        String str2;
        long jB = o1Var.B();
        try {
            str = (String) o1Var.e("pkg");
        } catch (aq unused) {
            str = "";
        }
        try {
            zF = o1Var.f("atd");
        } catch (aq unused2) {
            zF = false;
        }
        boolean zEquals = "1".equals(o1Var.A());
        String strX = o1Var.x();
        String strY = o1Var.y();
        String strZ = o1Var.z();
        int iL = l(strX);
        try {
            str2 = (String) o1Var.e("Ext-Module");
        } catch (aq unused3) {
            str2 = "";
        }
        if (!q41.a(context, 4600)) {
            if (!q41.a(context, 4550)) {
                return "";
            }
            return "softmarket://market_appdetail?params=" + Uri.encode("out_pid=" + jB + "&out_package_name=" + str + "&out_start_download=" + zF + "&out_intent_from=" + iL + "&enter_id=" + strX + "&out_operator=" + strY + "&out_match_type=" + strZ) + "&gb=" + (zEquals ? 1 : 0);
        }
        String strG = l.g("Ext-Module#", str2);
        StringBuilder sb = new StringBuilder("out_operator#");
        sb.append(strY);
        sb.append(m20.f(strZ) ? "" : l.g("^out_match_type#", strZ));
        return "softmarket://market_appdetail?params=" + Uri.encode("out_pid=" + jB + "&out_package_name=" + str + "&out_start_download=" + zF + "&out_intent_from=" + iL + "&enter_id=" + strX + "&enter_params=" + sb.toString() + "&cpd_params=" + strG) + "&gb=" + (zEquals ? 1 : 0);
    }

    public static String g(Context context, m8 m8Var) {
        boolean zEquals = "1".equals(m8Var.A());
        String strX = m8Var.x();
        String strY = m8Var.y();
        if (q41.a(context, 4600)) {
            return "softmarket://market_mainmenu?params=" + Uri.encode("enter_id=" + strX + "&enter_params=" + l.g("out_operator#", strY)) + "&gb=" + (zEquals ? 1 : 0);
        }
        if (!q41.a(context, 4550)) {
            return "";
        }
        return "softmarket://market_mainmenu?params=" + Uri.encode("enter_id=" + strX + "&out_operator=" + strY) + "&gb=" + (zEquals ? 1 : 0);
    }

    public static String h(Context context, rx rxVar) {
        String str;
        String str2;
        boolean zF;
        try {
            str = (String) rxVar.e("kw");
        } catch (aq unused) {
            str = "";
        }
        try {
            str2 = (String) rxVar.e("pkg");
        } catch (aq unused2) {
            str2 = "";
        }
        try {
            zF = rxVar.f("ad");
        } catch (aq unused3) {
            zF = false;
        }
        boolean zEquals = "1".equals(rxVar.A());
        String strX = rxVar.x();
        String strY = rxVar.y();
        String strZ = rxVar.z();
        int iL = l(strX);
        if (q41.a(context, 4600)) {
            StringBuilder sb = new StringBuilder("out_operator#");
            sb.append(strY);
            sb.append(m20.f(strZ) ? "" : l.g("^out_match_type#", strZ));
            return "softmarket://market_search_result?params=" + Uri.encode("out_package_name=" + str2 + "&out_app_name=" + str + "&out_operator=" + strY + "&out_start_download=" + zF + "&out_intent_from=" + iL + "&enter_id=" + strX + "&enter_params=" + sb.toString()) + "&gb=" + (zEquals ? 1 : 0);
        }
        if (!q41.a(context, 4550)) {
            return "";
        }
        return "softmarket://market_search_result?params=" + Uri.encode("out_package_name=" + str2 + "&out_app_name=" + str + "&out_operator=" + strY + "&out_start_download=" + zF + "&out_intent_from=" + iL + "&enter_id=" + strX + "&out_operator=" + strY + "&out_match_type=" + strZ) + "&gb=" + (zEquals ? 1 : 0);
    }

    public static ArrayList i(String str) {
        if (str == null || "".equals(str.trim())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken().trim());
        }
        return arrayList;
    }

    public static w51 j(String str) {
        if ("mk".equals(str)) {
            return new bb(24);
        }
        if ("gc".equals(str)) {
            return new ip(23);
        }
        return "mk_op".equals(str) ? new ys(24) : new v51();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:114:0x0307  */
    /* JADX WARN: Code duplicated, block: B:123:0x032f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0336  */
    /* JADX WARN: Code duplicated, block: B:127:0x0375  */
    /* JADX WARN: Code duplicated, block: B:131:0x037f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0392  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b6 A[Catch: aq -> 0x03bb, TRY_LEAVE, TryCatch #7 {aq -> 0x03bb, blocks: (B:135:0x03a5, B:138:0x03b6), top: B:181:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:150:0x0444  */
    /* JADX WARN: Code duplicated, block: B:152:0x044c  */
    /* JADX WARN: Code duplicated, block: B:153:0x048b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0493 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x049c  */
    /* JADX WARN: Code duplicated, block: B:173:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x013e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0149  */
    /* JADX WARN: Code duplicated, block: B:46:0x0158  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c5 A[Catch: Exception -> 0x04a3, TRY_LEAVE, TryCatch #10 {Exception -> 0x04a3, blocks: (B:23:0x0082, B:25:0x00ca, B:27:0x00d0, B:31:0x00db, B:33:0x0123, B:35:0x0129, B:57:0x0183, B:59:0x01c5, B:74:0x0202, B:76:0x0208, B:78:0x0212), top: B:188:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0202 A[Catch: Exception -> 0x04a3, TRY_ENTER, TryCatch #10 {Exception -> 0x04a3, blocks: (B:23:0x0082, B:25:0x00ca, B:27:0x00d0, B:31:0x00db, B:33:0x0123, B:35:0x0129, B:57:0x0183, B:59:0x01c5, B:74:0x0202, B:76:0x0208, B:78:0x0212), top: B:188:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x021c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0234  */
    /* JADX WARN: Code duplicated, block: B:84:0x0245  */
    /* JADX WARN: Code duplicated, block: B:93:0x0274  */
    /* JADX WARN: Code duplicated, block: B:95:0x027b  */
    /* JADX WARN: Code duplicated, block: B:98:0x028e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0291  */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x044c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.util.HashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.StringBuilder] */
    public static boolean k(Context context, HashMap map, int i2) {
        boolean z;
        String str;
        String str2;
        boolean zEquals;
        String strDecode;
        String strX;
        String strY;
        String strZ;
        int iL;
        String string;
        String strG;
        o1 o1Var;
        String strG2;
        String str3;
        int iH;
        String strF;
        Intent intent;
        List<ResolveInfo> listQueryIntentServices;
        String str4;
        int iH2;
        String strZ2;
        ?? r11;
        String strG3;
        m8 m8Var;
        PackageManager packageManager;
        Intent launchIntentForPackage;
        rx rxVar;
        String str5;
        Intent intent2;
        String str6;
        boolean zF;
        Context context2 = context;
        z90 z90Var = new z90((Map) map);
        String str7 = "";
        String str8 = "1";
        String str9 = "out_intent_from";
        try {
            if (z90Var.m().equals("/dt")) {
                o1 o1Var2 = new o1(z90Var.l());
                if (i2 != 0 ? m20.o(context2, f(context2, o1Var2)) : m20.e(context2, f(context2, o1Var2))) {
                    return true;
                }
                if (q41.a(context2, 390)) {
                    map = 0;
                    map = 0;
                    map = 0;
                    map = 0;
                    map = 0;
                    map = 0;
                    map = 0;
                    long jB = o1Var2.B();
                    try {
                        str6 = (String) o1Var2.e("pkg");
                    } catch (aq unused) {
                        str6 = "";
                    }
                    z = true;
                    try {
                        zF = o1Var2.f("atd");
                    } catch (aq unused2) {
                        zF = false;
                    }
                    boolean zEquals2 = "1".equals(o1Var2.A());
                    int iL2 = l(o1Var2.x());
                    if (jB > 0) {
                        Uri uri = Uri.parse(q20.f("b3Bwbw==") + "market://ProductDetail?pid=" + jB);
                        Intent intent3 = new Intent();
                        intent3.setAction("android.intent.action.VIEW");
                        intent3.setData(uri);
                        intent3.setPackage(q41.b(context2));
                        intent3.putExtra("out_intent_from", iL2);
                        intent3.addFlags(335544320);
                        intent3.putExtra("extra.key.productdetail_start_with_download", zF);
                        intent3.putExtra("go_back_to_launcher_app", zEquals2);
                        List<ResolveInfo> listQueryIntentActivities = context2.getPackageManager().queryIntentActivities(intent3, 32);
                        if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                            context2.startActivity(intent3);
                            return z;
                        }
                        return map;
                    }
                    if (!m20.f(str6)) {
                        Uri uri2 = Uri.parse(q20.f("b3Bwbw==") + "market://details?packagename=" + str6);
                        Intent intent4 = new Intent();
                        intent4.setAction("android.intent.action.VIEW");
                        intent4.setData(uri2);
                        intent4.setPackage(q41.b(context2));
                        intent4.putExtra("out_intent_from", iL2);
                        intent4.addFlags(335544320);
                        intent4.putExtra("extra.key.productdetail_start_with_download", zF);
                        intent4.putExtra("go_back_to_launcher_app", zEquals2);
                        List<ResolveInfo> listQueryIntentActivities2 = context2.getPackageManager().queryIntentActivities(intent4, 32);
                        if (listQueryIntentActivities2 != null && listQueryIntentActivities2.size() > 0) {
                            context2.startActivity(intent4);
                            return z;
                        }
                        return map;
                    }
                }
                if (z90Var.m().equals("/search")) {
                    rxVar = new rx(z90Var.l());
                    if (i2 == 0) {
                        if (m20.e(context2, h(context2, rxVar))) {
                            return z;
                        }
                    } else if (m20.o(context2, h(context2, rxVar))) {
                        return z;
                    }
                    if (q41.a(context2, 390)) {
                        try {
                            str5 = (String) rxVar.e("kw");
                        } catch (aq unused3) {
                            str5 = "";
                        }
                        try {
                            str7 = (String) rxVar.e("pkg");
                        } catch (aq unused4) {
                        }
                        int iL3 = l(rxVar.x());
                        intent2 = new Intent("android.intent.action.VIEW", Uri.parse(q20.f("b3Bwbw==") + "market://detail_search?keyword=" + str5 + "&packagename=" + str7));
                        intent2.addFlags(335544320);
                        intent2.setPackage(q41.b(context2));
                        intent2.putExtra("out_intent_from", iL3);
                        if (intent2.resolveActivity(context2.getPackageManager()) != null) {
                            context2.startActivity(intent2);
                            map = map;
                            return z;
                        }
                        return map;
                    }
                }
                if (z90Var.m().equals("/home")) {
                    m8Var = new m8(z90Var.l());
                    if (i2 == 0) {
                        if (m20.e(context2, g(context2, m8Var))) {
                            return z;
                        }
                    } else if (m20.o(context2, g(context2, m8Var))) {
                        return z;
                    }
                    if (q41.a(context2, 390)) {
                        packageManager = context2.getPackageManager();
                        if (packageManager != null && (launchIntentForPackage = packageManager.getLaunchIntentForPackage(q41.b(context2))) != null) {
                            launchIntentForPackage.setFlags(270532608);
                            context2.startActivity(launchIntentForPackage);
                            map = map;
                            return z;
                        }
                    } else {
                        if (z90Var.m().equals("/predown")) {
                            o1Var = new o1(z90Var.l());
                            if (q41.a(context2, 4600)) {
                                long jB2 = o1Var.B();
                                try {
                                    str4 = (String) o1Var.e("pkg");
                                } catch (aq unused5) {
                                    str4 = "";
                                }
                                try {
                                    iH2 = o1Var.h("type");
                                } catch (aq unused6) {
                                    iH2 = -1;
                                }
                                String strX2 = o1Var.x();
                                String strY2 = o1Var.y();
                                str = "";
                                strZ2 = o1Var.z();
                                int iL4 = l(strX2);
                                if (iH2 == 0) {
                                    r11 = map == true ? 1 : 0;
                                } else {
                                    r11 = z;
                                }
                                StringBuilder sb = new StringBuilder("out_operator#");
                                sb.append(strY2);
                                if (m20.f(strZ2)) {
                                    strG3 = str;
                                } else {
                                    strG3 = l.g("^out_match_type#", strZ2);
                                }
                                sb.append(strG3);
                                String string2 = sb.toString();
                                ?? sb2 = new StringBuilder("out_package_name=");
                                sb2.append(str4);
                                sb2.append("&out_pid=");
                                sb2.append(jB2);
                                sb2.append("&out_operator_type=");
                                sb2.append(r11);
                                sb2.append("&out_intent_from=");
                                sb2.append(iL4);
                                sb2.append("&enter_id=");
                                sb2.append(strX2);
                                str2 = "&enter_params=";
                                sb2.append(str2);
                                sb2.append(string2);
                                strG2 = l.g("softmarket://market_pre_download?params=", Uri.encode(sb2.toString()));
                            } else {
                                str = "";
                                str2 = "&enter_params=";
                                str9 = "out_intent_from";
                                strG2 = str;
                            }
                            if (m20.f(strG2) && i2 == 0) {
                                if (m20.e(context2, strG2)) {
                                    return z;
                                }
                            } else if (m20.o(context2, strG2)) {
                                return z;
                            }
                            if (q41.a(context2, 4550)) {
                                long jB3 = o1Var.B();
                                try {
                                    str3 = (String) o1Var.e("pkg");
                                } catch (aq unused7) {
                                    str3 = str;
                                }
                                try {
                                    iH = o1Var.h("type");
                                } catch (aq unused8) {
                                    iH = -1;
                                }
                                String strX3 = o1Var.x();
                                String strY3 = o1Var.y();
                                String strZ3 = o1Var.z();
                                int iL5 = l(strX3);
                                if (iH == 0) {
                                    strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLnN0YXJ0");
                                } else {
                                    strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLmNhbmNlbA==");
                                }
                                intent = new Intent();
                                intent.setAction(strF);
                                intent.setPackage(q41.b(context2));
                                intent.putExtra("out_pid", jB3);
                                intent.putExtra("out_package_name", str3);
                                intent.putExtra("out_operator", strY3);
                                intent.putExtra("out_match_type", strZ3);
                                intent.putExtra(str9, iL5);
                                intent.putExtra("enter_id", strX3);
                                listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 32);
                                if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                                    context2.startService(intent);
                                    return z;
                                }
                            }
                        } else {
                            z90Var = z90Var;
                            str = "";
                            str8 = "1";
                            str2 = "&enter_params=";
                        }
                        if (z90Var.m().equals("/web")) {
                            rx rxVar2 = new rx(z90Var.l());
                            zEquals = str8.equals(rxVar2.A());
                            try {
                                strDecode = (String) rxVar2.e("u");
                                if (strDecode.contains("://")) {
                                    strDecode = Uri.decode(strDecode);
                                }
                            } catch (aq unused9) {
                                strDecode = str;
                            }
                            strX = rxVar2.x();
                            strY = rxVar2.y();
                            strZ = rxVar2.z();
                            iL = l(strX);
                            try {
                            } catch (aq unused10) {
                            }
                            if (q41.a(context2, 4600)) {
                                String strG4 = l.g("Ext-Module#", strZ);
                                StringBuilder sb3 = new StringBuilder("out_operator#");
                                sb3.append(strY);
                                if (m20.f(strZ)) {
                                    strG = str;
                                } else {
                                    strG = l.g("^out_match_type#", strZ);
                                }
                                sb3.append(strG);
                                String strEncode = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + str2 + sb3.toString() + "&cpd_params=" + strG4);
                                StringBuilder sb4 = new StringBuilder("softmarket://market_latestact?params=");
                                sb4.append(strEncode);
                                sb4.append("&gb=");
                                sb4.append(zEquals ? 1 : 0);
                                string = sb4.toString();
                                context2 = context;
                            } else if (q41.a(context2, 4550)) {
                                String strEncode2 = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + "&out_operator=" + strY + "&out_match_type=" + strZ);
                                StringBuilder sb5 = new StringBuilder("softmarket://market_latestact?params=");
                                sb5.append(strEncode2);
                                sb5.append("&gb=");
                                sb5.append(zEquals ? 1 : 0);
                                string = sb5.toString();
                            } else {
                                string = str;
                            }
                            if (m20.f(string) && i2 == 0) {
                                if (m20.e(context2, string)) {
                                    return z;
                                }
                            } else if (m20.o(context2, string)) {
                                return z;
                            }
                        }
                    }
                } else {
                    if (z90Var.m().equals("/predown")) {
                        o1Var = new o1(z90Var.l());
                        if (q41.a(context2, 4600)) {
                            long jB4 = o1Var.B();
                            str4 = (String) o1Var.e("pkg");
                            iH2 = o1Var.h("type");
                            String strX4 = o1Var.x();
                            String strY4 = o1Var.y();
                            str = "";
                            strZ2 = o1Var.z();
                            int iL6 = l(strX4);
                            if (iH2 == 0) {
                                r11 = map == true ? 1 : 0;
                            } else {
                                r11 = z;
                            }
                            StringBuilder sb6 = new StringBuilder("out_operator#");
                            sb6.append(strY4);
                            if (m20.f(strZ2)) {
                                strG3 = str;
                            } else {
                                strG3 = l.g("^out_match_type#", strZ2);
                            }
                            sb6.append(strG3);
                            String string3 = sb6.toString();
                            ?? sb7 = new StringBuilder("out_package_name=");
                            sb7.append(str4);
                            sb7.append("&out_pid=");
                            sb7.append(jB4);
                            sb7.append("&out_operator_type=");
                            sb7.append(r11);
                            sb7.append("&out_intent_from=");
                            sb7.append(iL6);
                            sb7.append("&enter_id=");
                            sb7.append(strX4);
                            str2 = "&enter_params=";
                            sb7.append(str2);
                            sb7.append(string3);
                            strG2 = l.g("softmarket://market_pre_download?params=", Uri.encode(sb7.toString()));
                        } else {
                            str = "";
                            str2 = "&enter_params=";
                            str9 = "out_intent_from";
                            strG2 = str;
                        }
                        if (m20.f(strG2)) {
                            if (m20.o(context2, strG2)) {
                                return z;
                            }
                        } else if (m20.o(context2, strG2)) {
                            return z;
                        }
                        if (q41.a(context2, 4550)) {
                            long jB5 = o1Var.B();
                            str3 = (String) o1Var.e("pkg");
                            iH = o1Var.h("type");
                            String strX5 = o1Var.x();
                            String strY5 = o1Var.y();
                            String strZ4 = o1Var.z();
                            int iL7 = l(strX5);
                            if (iH == 0) {
                                strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLnN0YXJ0");
                            } else {
                                strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLmNhbmNlbA==");
                            }
                            intent = new Intent();
                            intent.setAction(strF);
                            intent.setPackage(q41.b(context2));
                            intent.putExtra("out_pid", jB5);
                            intent.putExtra("out_package_name", str3);
                            intent.putExtra("out_operator", strY5);
                            intent.putExtra("out_match_type", strZ4);
                            intent.putExtra(str9, iL7);
                            intent.putExtra("enter_id", strX5);
                            listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 32);
                            if (listQueryIntentServices != null) {
                                context2.startService(intent);
                                return z;
                            }
                        }
                    } else {
                        z90Var = z90Var;
                        str = "";
                        str8 = "1";
                        str2 = "&enter_params=";
                    }
                    if (z90Var.m().equals("/web")) {
                        rx rxVar3 = new rx(z90Var.l());
                        zEquals = str8.equals(rxVar3.A());
                        strDecode = (String) rxVar3.e("u");
                        if (strDecode.contains("://")) {
                            strDecode = Uri.decode(strDecode);
                        }
                        strX = rxVar3.x();
                        strY = rxVar3.y();
                        strZ = rxVar3.z();
                        iL = l(strX);
                        if (q41.a(context2, 4600)) {
                            String strG5 = l.g("Ext-Module#", strZ);
                            StringBuilder sb8 = new StringBuilder("out_operator#");
                            sb8.append(strY);
                            if (m20.f(strZ)) {
                                strG = str;
                            } else {
                                strG = l.g("^out_match_type#", strZ);
                            }
                            sb8.append(strG);
                            String strEncode3 = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + str2 + sb8.toString() + "&cpd_params=" + strG5);
                            StringBuilder sb9 = new StringBuilder("softmarket://market_latestact?params=");
                            sb9.append(strEncode3);
                            sb9.append("&gb=");
                            sb9.append(zEquals ? 1 : 0);
                            string = sb9.toString();
                            context2 = context;
                        } else if (q41.a(context2, 4550)) {
                            String strEncode4 = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + "&out_operator=" + strY + "&out_match_type=" + strZ);
                            StringBuilder sb10 = new StringBuilder("softmarket://market_latestact?params=");
                            sb10.append(strEncode4);
                            sb10.append("&gb=");
                            sb10.append(zEquals ? 1 : 0);
                            string = sb10.toString();
                        } else {
                            string = str;
                        }
                        if (m20.f(string)) {
                            if (m20.o(context2, string)) {
                                return z;
                            }
                        } else if (m20.o(context2, string)) {
                            return z;
                        }
                    }
                }
                return map;
            }
            map = 0;
            z = true;
            if (z90Var.m().equals("/search")) {
                rxVar = new rx(z90Var.l());
                if (i2 == 0) {
                    if (m20.e(context2, h(context2, rxVar))) {
                        return z;
                    }
                } else if (m20.o(context2, h(context2, rxVar))) {
                    return z;
                }
                if (q41.a(context2, 390)) {
                    str5 = (String) rxVar.e("kw");
                    str7 = (String) rxVar.e("pkg");
                    int iL8 = l(rxVar.x());
                    intent2 = new Intent("android.intent.action.VIEW", Uri.parse(q20.f("b3Bwbw==") + "market://detail_search?keyword=" + str5 + "&packagename=" + str7));
                    intent2.addFlags(335544320);
                    intent2.setPackage(q41.b(context2));
                    intent2.putExtra("out_intent_from", iL8);
                    if (intent2.resolveActivity(context2.getPackageManager()) != null) {
                        context2.startActivity(intent2);
                        map = map;
                        return z;
                    }
                    return map;
                }
            }
            if (z90Var.m().equals("/home")) {
                m8Var = new m8(z90Var.l());
                if (i2 == 0) {
                    if (m20.e(context2, g(context2, m8Var))) {
                        return z;
                    }
                } else if (m20.o(context2, g(context2, m8Var))) {
                    return z;
                }
                if (q41.a(context2, 390)) {
                    packageManager = context2.getPackageManager();
                    if (packageManager != null) {
                        launchIntentForPackage.setFlags(270532608);
                        context2.startActivity(launchIntentForPackage);
                        map = map;
                        return z;
                    }
                } else {
                    if (z90Var.m().equals("/predown")) {
                        o1Var = new o1(z90Var.l());
                        if (q41.a(context2, 4600)) {
                            long jB6 = o1Var.B();
                            str4 = (String) o1Var.e("pkg");
                            iH2 = o1Var.h("type");
                            String strX6 = o1Var.x();
                            String strY6 = o1Var.y();
                            str = "";
                            strZ2 = o1Var.z();
                            int iL9 = l(strX6);
                            if (iH2 == 0) {
                                r11 = map == true ? 1 : 0;
                            } else {
                                r11 = z;
                            }
                            StringBuilder sb11 = new StringBuilder("out_operator#");
                            sb11.append(strY6);
                            if (m20.f(strZ2)) {
                                strG3 = str;
                            } else {
                                strG3 = l.g("^out_match_type#", strZ2);
                            }
                            sb11.append(strG3);
                            String string4 = sb11.toString();
                            ?? sb12 = new StringBuilder("out_package_name=");
                            sb12.append(str4);
                            sb12.append("&out_pid=");
                            sb12.append(jB6);
                            sb12.append("&out_operator_type=");
                            sb12.append(r11);
                            sb12.append("&out_intent_from=");
                            sb12.append(iL9);
                            sb12.append("&enter_id=");
                            sb12.append(strX6);
                            str2 = "&enter_params=";
                            sb12.append(str2);
                            sb12.append(string4);
                            strG2 = l.g("softmarket://market_pre_download?params=", Uri.encode(sb12.toString()));
                        } else {
                            str = "";
                            str2 = "&enter_params=";
                            str9 = "out_intent_from";
                            strG2 = str;
                        }
                        if (m20.f(strG2)) {
                            if (m20.o(context2, strG2)) {
                                return z;
                            }
                        } else if (m20.o(context2, strG2)) {
                            return z;
                        }
                        if (q41.a(context2, 4550)) {
                            long jB7 = o1Var.B();
                            str3 = (String) o1Var.e("pkg");
                            iH = o1Var.h("type");
                            String strX7 = o1Var.x();
                            String strY7 = o1Var.y();
                            String strZ5 = o1Var.z();
                            int iL10 = l(strX7);
                            if (iH == 0) {
                                strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLnN0YXJ0");
                            } else {
                                strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLmNhbmNlbA==");
                            }
                            intent = new Intent();
                            intent.setAction(strF);
                            intent.setPackage(q41.b(context2));
                            intent.putExtra("out_pid", jB7);
                            intent.putExtra("out_package_name", str3);
                            intent.putExtra("out_operator", strY7);
                            intent.putExtra("out_match_type", strZ5);
                            intent.putExtra(str9, iL10);
                            intent.putExtra("enter_id", strX7);
                            listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 32);
                            if (listQueryIntentServices != null) {
                                context2.startService(intent);
                                return z;
                            }
                        }
                    } else {
                        z90Var = z90Var;
                        str = "";
                        str8 = "1";
                        str2 = "&enter_params=";
                    }
                    if (z90Var.m().equals("/web")) {
                        rx rxVar4 = new rx(z90Var.l());
                        zEquals = str8.equals(rxVar4.A());
                        strDecode = (String) rxVar4.e("u");
                        if (strDecode.contains("://")) {
                            strDecode = Uri.decode(strDecode);
                        }
                        strX = rxVar4.x();
                        strY = rxVar4.y();
                        strZ = rxVar4.z();
                        iL = l(strX);
                        if (q41.a(context2, 4600)) {
                            String strG6 = l.g("Ext-Module#", strZ);
                            StringBuilder sb13 = new StringBuilder("out_operator#");
                            sb13.append(strY);
                            if (m20.f(strZ)) {
                                strG = str;
                            } else {
                                strG = l.g("^out_match_type#", strZ);
                            }
                            sb13.append(strG);
                            String strEncode5 = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + str2 + sb13.toString() + "&cpd_params=" + strG6);
                            StringBuilder sb14 = new StringBuilder("softmarket://market_latestact?params=");
                            sb14.append(strEncode5);
                            sb14.append("&gb=");
                            sb14.append(zEquals ? 1 : 0);
                            string = sb14.toString();
                            context2 = context;
                        } else if (q41.a(context2, 4550)) {
                            String strEncode6 = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + "&out_operator=" + strY + "&out_match_type=" + strZ);
                            StringBuilder sb15 = new StringBuilder("softmarket://market_latestact?params=");
                            sb15.append(strEncode6);
                            sb15.append("&gb=");
                            sb15.append(zEquals ? 1 : 0);
                            string = sb15.toString();
                        } else {
                            string = str;
                        }
                        if (m20.f(string)) {
                            if (m20.o(context2, string)) {
                                return z;
                            }
                        } else if (m20.o(context2, string)) {
                            return z;
                        }
                    }
                }
            } else {
                if (z90Var.m().equals("/predown")) {
                    o1Var = new o1(z90Var.l());
                    if (q41.a(context2, 4600)) {
                        long jB8 = o1Var.B();
                        str4 = (String) o1Var.e("pkg");
                        iH2 = o1Var.h("type");
                        String strX8 = o1Var.x();
                        String strY8 = o1Var.y();
                        str = "";
                        strZ2 = o1Var.z();
                        int iL11 = l(strX8);
                        if (iH2 == 0) {
                            r11 = map == true ? 1 : 0;
                        } else {
                            r11 = z;
                        }
                        StringBuilder sb16 = new StringBuilder("out_operator#");
                        sb16.append(strY8);
                        if (m20.f(strZ2)) {
                            strG3 = str;
                        } else {
                            strG3 = l.g("^out_match_type#", strZ2);
                        }
                        sb16.append(strG3);
                        String string5 = sb16.toString();
                        ?? sb17 = new StringBuilder("out_package_name=");
                        sb17.append(str4);
                        sb17.append("&out_pid=");
                        sb17.append(jB8);
                        sb17.append("&out_operator_type=");
                        sb17.append(r11);
                        sb17.append("&out_intent_from=");
                        sb17.append(iL11);
                        sb17.append("&enter_id=");
                        sb17.append(strX8);
                        str2 = "&enter_params=";
                        sb17.append(str2);
                        sb17.append(string5);
                        strG2 = l.g("softmarket://market_pre_download?params=", Uri.encode(sb17.toString()));
                    } else {
                        str = "";
                        str2 = "&enter_params=";
                        str9 = "out_intent_from";
                        strG2 = str;
                    }
                    if (m20.f(strG2)) {
                        if (m20.o(context2, strG2)) {
                            return z;
                        }
                    } else if (m20.o(context2, strG2)) {
                        return z;
                    }
                    if (q41.a(context2, 4550)) {
                        long jB9 = o1Var.B();
                        str3 = (String) o1Var.e("pkg");
                        iH = o1Var.h("type");
                        String strX9 = o1Var.x();
                        String strY9 = o1Var.y();
                        String strZ6 = o1Var.z();
                        int iL12 = l(strX9);
                        if (iH == 0) {
                            strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLnN0YXJ0");
                        } else {
                            strF = q20.f("Y29tLm9wcG8ubWFya2V0LnNlcnZpY2UucHJlX2Rvd25sb2FkLmNhbmNlbA==");
                        }
                        intent = new Intent();
                        intent.setAction(strF);
                        intent.setPackage(q41.b(context2));
                        intent.putExtra("out_pid", jB9);
                        intent.putExtra("out_package_name", str3);
                        intent.putExtra("out_operator", strY9);
                        intent.putExtra("out_match_type", strZ6);
                        intent.putExtra(str9, iL12);
                        intent.putExtra("enter_id", strX9);
                        listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 32);
                        if (listQueryIntentServices != null) {
                            context2.startService(intent);
                            return z;
                        }
                    }
                } else {
                    z90Var = z90Var;
                    str = "";
                    str8 = "1";
                    str2 = "&enter_params=";
                }
                if (z90Var.m().equals("/web")) {
                    rx rxVar5 = new rx(z90Var.l());
                    zEquals = str8.equals(rxVar5.A());
                    strDecode = (String) rxVar5.e("u");
                    if (strDecode.contains("://")) {
                        strDecode = Uri.decode(strDecode);
                    }
                    strX = rxVar5.x();
                    strY = rxVar5.y();
                    strZ = rxVar5.z();
                    iL = l(strX);
                    if (q41.a(context2, 4600)) {
                        String strG7 = l.g("Ext-Module#", strZ);
                        StringBuilder sb18 = new StringBuilder("out_operator#");
                        sb18.append(strY);
                        if (m20.f(strZ)) {
                            strG = str;
                        } else {
                            strG = l.g("^out_match_type#", strZ);
                        }
                        sb18.append(strG);
                        String strEncode7 = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + str2 + sb18.toString() + "&cpd_params=" + strG7);
                        StringBuilder sb19 = new StringBuilder("softmarket://market_latestact?params=");
                        sb19.append(strEncode7);
                        sb19.append("&gb=");
                        sb19.append(zEquals ? 1 : 0);
                        string = sb19.toString();
                        context2 = context;
                    } else if (q41.a(context2, 4550)) {
                        String strEncode8 = Uri.encode("url=" + strDecode + "&out_intent_from=" + iL + "&enter_id=" + strX + "&out_operator=" + strY + "&out_match_type=" + strZ);
                        StringBuilder sb110 = new StringBuilder("softmarket://market_latestact?params=");
                        sb110.append(strEncode8);
                        sb110.append("&gb=");
                        sb110.append(zEquals ? 1 : 0);
                        string = sb110.toString();
                    } else {
                        string = str;
                    }
                    if (m20.f(string)) {
                        if (m20.o(context2, string)) {
                            return z;
                        }
                    } else if (m20.o(context2, string)) {
                        return z;
                    }
                }
            }
        } catch (Exception unused11) {
        }
        return map;
    }

    public static int l(String str) {
        if ("4".equals(str)) {
            return 1607;
        }
        if ("6".equals(str)) {
            return 1609;
        }
        if ("8".equals(str)) {
            return 1611;
        }
        if ("7".equals(str)) {
            return 1610;
        }
        return "5".equals(str) ? 1608 : 1607;
    }

    public static ArrayList m(ArrayList arrayList, Object obj) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static String n(Context context) {
        String str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!e) {
                HeytapIDSDK.init(context);
                e = true;
            }
            String ouid = HeytapIDSDK.isSupported() ? HeytapIDSDK.getOUID(context) : "";
            try {
                vl.C("IdentifierManager", "getOUID costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " result=" + ouid);
                return ouid;
            } catch (Exception e2) {
                str = ouid;
                e = e2;
                vl.s0("IdentifierManager", "", e);
                return str;
            }
        } catch (Exception e3) {
            e = e3;
            str = "";
        }
    }

    public static String o(Context context) {
        String str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!e) {
                HeytapIDSDK.init(context);
                e = true;
            }
            String duid = HeytapIDSDK.isSupported() ? HeytapIDSDK.getDUID(context) : "";
            try {
                vl.C("IdentifierManager", "getDUID costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " result=" + duid);
                return duid;
            } catch (Exception e2) {
                str = duid;
                e = e2;
                vl.s0("IdentifierManager", "", e);
                return str;
            }
        } catch (Exception e3) {
            e = e3;
            str = "";
        }
    }

    public static int p(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName)) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, context.getOpPackageName()) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static int q(int i2, int i3) {
        return vi.f(i2, (Color.alpha(i2) * i3) / 255);
    }

    public static int r(wm0 wm0Var, rq rqVar, View view, View view2, s sVar, boolean z) {
        if (sVar.w() == 0 || wm0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(s.K(view) - s.K(view2)) + 1;
        }
        return Math.min(rqVar.l(), rqVar.b(view2) - rqVar.e(view));
    }

    public static int s(wm0 wm0Var, rq rqVar, View view, View view2, s sVar, boolean z, boolean z2) {
        if (sVar.w() == 0 || wm0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (wm0Var.b() - Math.max(s.K(view), s.K(view2))) - 1) : Math.max(0, Math.min(s.K(view), s.K(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(rqVar.b(view2) - rqVar.e(view)) / (Math.abs(s.K(view) - s.K(view2)) + 1))) + (rqVar.k() - rqVar.e(view)));
        }
        return iMax;
    }

    public static int t(wm0 wm0Var, rq rqVar, View view, View view2, s sVar, boolean z) {
        if (sVar.w() == 0 || wm0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return wm0Var.b();
        }
        return (int) (((rqVar.b(view2) - rqVar.e(view)) / (Math.abs(s.K(view) - s.K(view2)) + 1)) * wm0Var.b());
    }

    public static float u(float f2, float f3, float f4, float f5) {
        return (float) Math.hypot(f4 - f2, f5 - f3);
    }

    public static float v(float f2, float f3, float f4, float f5) {
        float fU = u(f2, f3, 0.0f, 0.0f);
        float fU2 = u(f2, f3, f4, 0.0f);
        float fU3 = u(f2, f3, f4, f5);
        float fU4 = u(f2, f3, 0.0f, f5);
        if (fU > fU2 && fU > fU3 && fU > fU4) {
            return fU;
        }
        if (fU2 <= fU3 || fU2 <= fU4) {
            return fU3 > fU4 ? fU3 : fU4;
        }
        return fU2;
    }

    public static final SharedPreferences w(Context context) {
        return context.getSharedPreferences("com.opos.cmn.third.id.prefs", 0);
    }

    public static String x(Context context) {
        String str = "";
        try {
            String strR = l00.r(context);
            if (q20.D(strR)) {
                if (context != null) {
                    try {
                        strR = ei.b.a(context);
                    } catch (Exception e2) {
                        vl.s0("ImeiTool", "", e2);
                        strR = "";
                    }
                } else {
                    strR = "";
                }
                vl.C("RouteDataTool", "getAdgValue=".concat(str));
                return str;
            }
            str = (Math.abs(strR.hashCode()) % 100000) + "";
        } catch (Exception e3) {
            vl.s0("RouteDataTool", "", e3);
        }
        vl.C("RouteDataTool", "getAdgValue=".concat(str));
        return str;
    }

    public static int y(Context context, int i2, int i3) {
        Integer numZ = z(context, i2);
        return numZ != null ? numZ.intValue() : i3;
    }

    public static Integer z(Context context, int i2) {
        TypedValue typedValueP = q20.P(context.getTheme(), i2);
        if (typedValueP != null) {
            return Integer.valueOf(N(context, typedValueP));
        }
        return null;
    }

    @Override // defpackage.is0
    public float e(ViewGroup viewGroup, View view) {
        return view.getTranslationX();
    }
}
