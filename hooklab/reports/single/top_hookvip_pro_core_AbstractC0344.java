package top.hookvip.pro.core;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.kongzue.dialogx.interfaces.AbstractC0022;
import java.io.EOFException;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.sql.Struct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.luckypray.dexkit.DexKitBridge;
import top.hookvip.pro.app.FixApplication;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᛲᤝᤞ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0344 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static volatile ExecutorService f2234;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ, reason: contains not printable characters */
    public static final C0844 f2239;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public static final C0844 f2240;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public static final C0844 f2241;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public static final C0844 f2242;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤞ, reason: contains not printable characters */
    public static final C0844 f2243;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ, reason: contains not printable characters */
    public static Class f2247;

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛱ, reason: contains not printable characters */
    public static volatile boolean f2248;

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛲ, reason: contains not printable characters */
    public static Class f2249;

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛳ, reason: contains not printable characters */
    public static volatile boolean f2250;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public static final float[][] f2235 = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public static final float[][] f2236 = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public static final float[] f2237 = {95.047f, 100.0f, 108.883f};

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public static final float[][] f2238 = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲀ, reason: contains not printable characters */
    public static final C1195 f2244 = new C1195(false);

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲁ, reason: contains not printable characters */
    public static final C1195 f2245 = new C1195(true);

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲇ, reason: contains not printable characters */
    public static final char[] f2246 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    static {
        int i = 4;
        f2239 = new C0844("COMPLETING_ALREADY", i);
        f2240 = new C0844("COMPLETING_WAITING_CHILDREN", i);
        f2241 = new C0844("COMPLETING_RETRY", i);
        f2242 = new C0844("TOO_LATE_TO_CANCEL", i);
        f2243 = new C0844("SEALED", i);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static String m1324(String str, int i, int i2, String str2, int i3) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        int i5 = i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        return m1325(str, i4, i5, str2, z, z2, z3, z4, 128);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public static String m1325(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) throws EOFException {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = (i3 & 8) != 0 ? false : z;
        boolean z6 = (i3 & 16) != 0 ? false : z2;
        boolean z7 = (i3 & 64) == 0 ? z4 : false;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z7) || AbstractC3244.m6217(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z5 || (z6 && !m1351(str, iCharCount, length)))) || (iCodePointAt == 43 && z3)))) {
                C0482 c0482 = new C0482();
                c0482.m1747(str, i4, iCharCount);
                C0482 c0483 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z5 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        String str3 = InterfaceC2218.ANY_NON_NULL_MARKER;
                        if (iCodePointAt2 == 32 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                            c0482.m1746(InterfaceC2218.ANY_NON_NULL_MARKER);
                        } else if (iCodePointAt2 == 43 && z3) {
                            if (!z5) {
                                str3 = "%2B";
                            }
                            c0482.m1746(str3);
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z7) || AbstractC3244.m6217(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z5 || (z6 && !m1351(str, iCharCount, length)))))) {
                            if (c0483 == null) {
                                c0483 = new C0482();
                            }
                            c0483.m1748(iCodePointAt2);
                            while (!c0483.m1726()) {
                                byte b = c0483.readByte();
                                c0482.m1741(37);
                                char[] cArr = f2246;
                                c0482.m1741(cArr[((b & 255) >> 4) & 15]);
                                c0482.m1741(cArr[b & 15]);
                            }
                        } else {
                            c0482.m1748(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                }
                return c0482.m1736();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public static int m1326(Context context, String str) {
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

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public static float m1327(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public static int m1328(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        return i > i3 ? i3 : i;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ, reason: contains not printable characters */
    public static boolean m1329(Object[] objArr, Object obj) {
        objArr.getClass();
        return m1349(objArr, obj) >= 0;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public static void m1330(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public static void m1331(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public static void m1332(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤞ, reason: contains not printable characters */
    public static /* synthetic */ void m1333(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        m1332(objArr, objArr2, 0, i, i2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲀ, reason: contains not printable characters */
    public static byte[] m1334(byte[] bArr, int i, int i2) {
        bArr.getClass();
        m1336(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲁ, reason: contains not printable characters */
    public static Object[] m1335(Object[] objArr, int i, int i2) {
        objArr.getClass();
        m1336(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲇ, reason: contains not printable characters */
    public static final void m1336(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ, reason: contains not printable characters */
    public static void m1337(View view) {
        AbstractC0022 abstractC0022 = (AbstractC0022) view.getTag();
        if (abstractC0022 == null || abstractC0022.m553() == null) {
            return;
        }
        ((WindowManager) abstractC0022.m553().getSystemService("window")).removeViewImmediate((View) view.getParent());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛱ, reason: contains not printable characters */
    public static void m1338(Object[] objArr, int i, int i2) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛲ, reason: contains not printable characters */
    public static ArrayList m1339(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛳ, reason: contains not printable characters */
    public static byte m1340(byte[] bArr) {
        if (bArr.length != 0) {
            return bArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛴ, reason: contains not printable characters */
    public static C0656 m1341(DexKitBridge dexKitBridge, C0031 c0031) {
        dexKitBridge.getClass();
        int iM6288 = c0031.m6288(4);
        int i = iM6288 != 0 ? c0031.f11170.getInt(iM6288 + c0031.f11169) : 0;
        int iM6289 = c0031.m6288(6);
        int i2 = iM6289 != 0 ? c0031.f11170.getInt(iM6289 + c0031.f11169) : 0;
        int iM62810 = c0031.m6288(8);
        if (iM62810 != 0) {
            c0031.m6290(iM62810 + c0031.f11169);
        }
        int iM62811 = c0031.m6288(10);
        int i3 = iM62811 != 0 ? c0031.f11170.getInt(iM62811 + c0031.f11169) : 0;
        int iM62812 = c0031.m6288(12);
        if (iM62812 != 0) {
            c0031.f11170.getInt(iM62812 + c0031.f11169);
        }
        int iM62813 = c0031.m6288(14);
        String strM6290 = iM62813 != 0 ? c0031.m6290(iM62813 + c0031.f11169) : null;
        if (strM6290 == null) {
            strM6290 = "";
        }
        String str = strM6290;
        int iM62814 = c0031.m6288(16);
        int i4 = iM62814 != 0 ? c0031.f11170.getInt(iM62814 + c0031.f11169) : 0;
        Integer numValueOf = i4 != -1 ? Integer.valueOf(i4) : null;
        ArrayList arrayList = new ArrayList();
        int iM62815 = c0031.m6288(18);
        int iM6292 = iM62815 != 0 ? c0031.m6292(iM62815) : 0;
        for (int i5 = 0; i5 < iM6292; i5++) {
            int iM62816 = c0031.m6288(18);
            arrayList.add(Integer.valueOf(iM62816 != 0 ? c0031.f11170.getInt((i5 * 4) + c0031.m6291(iM62816)) : 0));
        }
        ArrayList arrayList2 = new ArrayList();
        int iM62817 = c0031.m6288(20);
        int iM6293 = iM62817 != 0 ? c0031.m6292(iM62817) : 0;
        for (int i6 = 0; i6 < iM6293; i6++) {
            int iM62818 = c0031.m6288(20);
            arrayList2.add(Integer.valueOf(iM62818 != 0 ? c0031.f11170.getInt((i6 * 4) + c0031.m6291(iM62818)) : 0));
        }
        ArrayList arrayList3 = new ArrayList();
        int iM62819 = c0031.m6288(22);
        int iM6294 = iM62819 != 0 ? c0031.m6292(iM62819) : 0;
        for (int i7 = 0; i7 < iM6294; i7++) {
            int iM62820 = c0031.m6288(22);
            arrayList3.add(Integer.valueOf(iM62820 != 0 ? c0031.f11170.getInt((i7 * 4) + c0031.m6291(iM62820)) : 0));
        }
        return new C0656(dexKitBridge, i, i2, i3, str, numValueOf, arrayList, arrayList2, arrayList3);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0167  */
    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛵ, reason: contains not printable characters */
    public static void m1342(SharedPreferencesC1298 sharedPreferencesC1298, int i) {
        int i2;
        MappedByteBuffer mappedByteBufferM4766;
        ArrayList arrayList = sharedPreferencesC1298.f5266;
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            C3091 c3091 = (C3091) arrayList.get(0);
            int size = arrayList.size();
            int i3 = 0;
            for (int i4 = 1; i4 < size; i4++) {
                C3091 c3092 = (C3091) arrayList.get(i4);
                if (c3092.f10540 == c3091.f10541) {
                    c3091.f10541 = c3092.f10541;
                } else {
                    i3++;
                    if (i3 != i4) {
                        arrayList.set(i3, c3092);
                    }
                    c3091 = c3092;
                }
            }
            int i5 = i3 + 1;
            if (size > i5) {
                arrayList.subList(i5, size).clear();
            }
        }
        C3091 c3093 = (C3091) arrayList.get(0);
        int i6 = c3093.f10540;
        int i7 = sharedPreferencesC1298.f5255;
        int i8 = i7 - sharedPreferencesC1298.f5265;
        int i9 = i8 - 12;
        int i10 = i8 - i6;
        int i11 = i7 - i6;
        boolean z = i9 < i11 + i10;
        if (!z) {
            sharedPreferencesC1298.f5256 ^= sharedPreferencesC1298.f5259.m1150(i6, i11);
        }
        int size2 = arrayList.size();
        int i12 = size2 - 1;
        int i13 = sharedPreferencesC1298.f5255 - ((C3091) arrayList.get(i12)).f10541;
        int i14 = i13 > 0 ? size2 : i12;
        int[] iArr = new int[i14];
        int[] iArr2 = new int[i14];
        int i15 = c3093.f10540;
        int i16 = c3093.f10541;
        int i17 = 1;
        while (i17 < size2) {
            ArrayList arrayList2 = arrayList;
            C3091 c3094 = (C3091) arrayList.get(i17);
            int i18 = i17;
            int i19 = c3094.f10540 - i16;
            int i20 = size2;
            byte[] bArr = (byte[]) sharedPreferencesC1298.f5259.f2024;
            System.arraycopy(bArr, i16, bArr, i15, i19);
            int i21 = i18 - 1;
            iArr[i21] = i16;
            iArr2[i21] = i16 - i15;
            i15 += i19;
            i16 = c3094.f10541;
            i17 = i18 + 1;
            arrayList = arrayList2;
            size2 = i20;
        }
        ArrayList arrayList3 = arrayList;
        if (i13 > 0) {
            byte[] bArr2 = (byte[]) sharedPreferencesC1298.f5259.f2024;
            System.arraycopy(bArr2, i16, bArr2, i15, i13);
            iArr[i12] = i16;
            iArr2[i12] = i16 - i15;
        }
        sharedPreferencesC1298.f5265 = 0;
        arrayList3.clear();
        if (z) {
            sharedPreferencesC1298.f5256 = sharedPreferencesC1298.f5259.m1150(12, i9);
        } else {
            sharedPreferencesC1298.f5256 ^= sharedPreferencesC1298.f5259.m1150(i6, i10);
        }
        sharedPreferencesC1298.f5255 = i8;
        if (sharedPreferencesC1298.f5254 != null) {
            i9 |= 1073741824;
        }
        if (sharedPreferencesC1298.f5274 == 0) {
            sharedPreferencesC1298.f5271.putInt(0, -1);
            sharedPreferencesC1298.f5271.putLong(4, sharedPreferencesC1298.f5256);
            sharedPreferencesC1298.f5271.position(i6);
            sharedPreferencesC1298.f5271.put((byte[]) sharedPreferencesC1298.f5259.f2024, i6, i10);
            sharedPreferencesC1298.f5271.putInt(0, i9);
            sharedPreferencesC1298.f5272.putInt(0, i9);
            sharedPreferencesC1298.f5272.putLong(4, sharedPreferencesC1298.f5256);
            sharedPreferencesC1298.f5272.position(i6);
            sharedPreferencesC1298.f5272.put((byte[]) sharedPreferencesC1298.f5259.f2024, i6, i10);
        } else {
            sharedPreferencesC1298.f5259.m1163(0, i9);
            sharedPreferencesC1298.f5259.m1164(4, sharedPreferencesC1298.f5256);
        }
        int i22 = sharedPreferencesC1298.f5255 + i;
        if (((byte[]) sharedPreferencesC1298.f5259.f2024).length - i22 > 32768) {
            int i23 = SharedPreferencesC1298.f5250;
            int iM4724 = AbstractC2084.m4724(i23, i22 + i23);
            byte[] bArr3 = (byte[]) sharedPreferencesC1298.f5259.f2024;
            if (iM4724 >= bArr3.length) {
                i2 = 0;
            } else {
                byte[] bArr4 = new byte[iM4724];
                i2 = 0;
                System.arraycopy(bArr3, 0, bArr4, 0, sharedPreferencesC1298.f5255);
                sharedPreferencesC1298.f5259.f2024 = bArr4;
                if (sharedPreferencesC1298.f5274 == 0) {
                    FileChannel fileChannel = sharedPreferencesC1298.f5269;
                    long j = iM4724;
                    MappedByteBuffer mappedByteBufferM4767 = null;
                    try {
                        fileChannel.truncate(j);
                        mappedByteBufferM4766 = AbstractC2084.m4766(fileChannel, iM4724);
                    } catch (IOException unused) {
                        mappedByteBufferM4766 = null;
                    }
                    FileChannel fileChannel2 = sharedPreferencesC1298.f5270;
                    try {
                        fileChannel2.truncate(j);
                        mappedByteBufferM4767 = AbstractC2084.m4766(fileChannel2, iM4724);
                    } catch (IOException unused2) {
                    }
                    if (mappedByteBufferM4766 == null || mappedByteBufferM4767 == null) {
                        Log.e("FastKV", sharedPreferencesC1298.f5252, new Exception("map failed"));
                        AbstractC2084.m4783(sharedPreferencesC1298);
                    } else {
                        sharedPreferencesC1298.f5271 = mappedByteBufferM4766;
                        sharedPreferencesC1298.f5272 = mappedByteBufferM4767;
                    }
                }
                C2260.m5082(sharedPreferencesC1298, "truncate finish");
            }
        } else {
            i2 = 0;
        }
        for (AbstractC0772 abstractC0772 : sharedPreferencesC1298.f5257.values()) {
            int i24 = abstractC0772.f3864;
            if (i24 > i6) {
                int i25 = i14 - 1;
                int i26 = i2;
                while (i26 <= i25) {
                    int i27 = (i26 + i25) >>> 1;
                    int i28 = iArr[i27];
                    if (i28 >= i24) {
                        if (i28 <= i24) {
                            i25 = i27;
                            break;
                        }
                        i25 = i27 - 1;
                    } else {
                        i26 = i27 + 1;
                    }
                }
                int i29 = iArr2[i25];
                abstractC0772.f3864 -= i29;
                if (abstractC0772.mo2269() >= 6) {
                    ((AbstractC0780) abstractC0772).f3872 -= i29;
                }
            }
        }
        C2260.m5082(sharedPreferencesC1298, "gc finish");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛶ, reason: contains not printable characters */
    public static Executor m1343() {
        if (f2234 == null) {
            synchronized (AbstractC0344.class) {
                try {
                    if (f2234 == null) {
                        f2234 = Executors.newCachedThreadPool();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2234;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛷ, reason: contains not printable characters */
    public static boolean m1344() {
        String strM6206 = AbstractC3234.m6206(new byte[]{-106, -106, 120, -76, 36, 60, 113, -33, -96, 118, 65, 7, -26, 44, -29, 50, 95, -91, 39, -128, -6, -11, 43, -16, -119, -69, 100, 20, -85, 124, 48, -90, 103, -84, -41, 49, -128, 61, 36, -73, 83, 10, -104, -20, 14, 94, 62, -73}, new byte[]{38, -95, -94, -44, 29, 109, 21, -97, 15, -23, 109, 47, 94, -3, 87, -2});
        String strM6207 = AbstractC3234.m6206(new byte[]{-113, 111, 22, -118, -111, -57, 57, 75, -50, -98, -28, -90, -115, -31, 0, 65, -48, 83, 40, -4, -125, -77, 93, -3, 105, -2, 64, -66, 50, -53, 9, 34}, new byte[]{44, 123, -97, 31, 80, 0, 48, -59, 66, -58, -127, -9, 66, -95, 89, -21});
        int i = AbstractC0724.f3477;
        return FixApplication.f1285.getSharedPreferences(strM6206, 0).getBoolean(strM6207, false);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛸ, reason: contains not printable characters */
    public static String m1345() {
        String strM6206 = AbstractC3234.m6206(new byte[]{40, -39, 18, 20, -45, -100, -39, 71, 34, 24, -12, 124, 76, -83, 18, 39, -35, 66, 111, 53, 111, 39, 53, -70, -110, 40, -4, 90, 21, -67, -45, 47, 36, 126, -127, -73, 68, 113, -98, 99, 117, -78, 88, 47, -43, -56, 11, 56}, new byte[]{44, 118, 34, 99, -79, -117, -70, -114, -118, -80, 9, 85, -103, -116, -113, 61});
        String strM6207 = AbstractC3234.m6206(new byte[]{-87, 81, -114, -25, -51, 12, 123, -97, 1, 81, 99, -115, 85, -36, -101, 16, 22, 78, -8, 24, -90, 74, 37, 35, -4, 109, -33, 96, -52, -95, 105, 28}, new byte[]{27, -24, 2, -11, -46, -9, 113, -19, -60, 93, 42, 114, -33, 124, 75, 15});
        String strM6208 = AbstractC3234.m6206(new byte[]{-56, -37, -79, -125, 94, 51, 11, 71, 83, -104, 23, -54, 65, -20, 35, -127, 69, -23, 11, -94, -40, 64, -97, 84, -34, 72, -44, 66, 104, -89, 63, -79}, new byte[]{112, 2, -45, -127, -70, -3, -115, 103, 58, 113, -31, -27, -30, 22, -33, 22});
        int i = AbstractC0724.f3477;
        return FixApplication.f1285.getSharedPreferences(strM6206, 0).getString(strM6207, strM6208);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᤝ, reason: contains not printable characters */
    public static int m1346() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        int[] iArr = new int[2];
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0);
        if (iArr2[0] == 0) {
            return 0;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
        int[] iArr3 = new int[1];
        GLES20.glGetIntegerv(3379, iArr3, 0);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        return iArr3[0];
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᤞ, reason: contains not printable characters */
    public static Object m1347(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲀ, reason: contains not printable characters */
    public static String m1348() {
        String strM6206 = AbstractC3234.m6206(new byte[]{24, 32, -103, 76, 43, 40, 127, -74, 86, 123, 121, -33, 80, -11, -31, 5, 41, 101, -55, 80, -114, 22, 17, -53, 55, 98, -127, -105, -51, 125, 67, -107, -12, -54, -46, -61, -31, 99, 47, 34, 34, 51, 68, -123, 62, 17, 36, -42}, new byte[]{21, -42, -49, -103, -114, -32, 6, 103, 2, 104, -103, 112, -35, 38, -102, 70});
        String strM6207 = AbstractC3234.m6206(new byte[]{5, -92, 13, -19, 15, 24, 114, -107, -117, 43, -21, 127, -59, 13, -46, 49, -29, -49, 5, 84, -7, 108, 78, -47, 87, 78, 51, 49, -104, -80, 56, 16}, new byte[]{44, 97, -6, -36, 21, 86, 111, -117, 44, -58, 23, -113, 24, 65, 32, -30});
        String strValueOf = String.valueOf(-1);
        int i = AbstractC0724.f3477;
        return FixApplication.f1285.getSharedPreferences(strM6206, 0).getString(strM6207, strValueOf);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲁ, reason: contains not printable characters */
    public static int m1349(Object[] objArr, Object obj) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲇ, reason: contains not printable characters */
    public static int m1350(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f2237;
        return AbstractC0691.m2116(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲈ, reason: contains not printable characters */
    public static final boolean m1351(String str, int i, int i2) {
        str.getClass();
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && AbstractC3714.m6815(str.charAt(i + 1)) != -1 && AbstractC3714.m6815(str.charAt(i3)) != -1;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛱ, reason: contains not printable characters */
    public static boolean m1352(Class cls) {
        if (f2247 == null && !f2248) {
            try {
                f2247 = Struct.class;
            } catch (Throwable unused) {
                f2248 = true;
            }
        }
        Class cls2 = f2247;
        return cls2 != null && cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛲ, reason: contains not printable characters */
    public static String m1353(Object[] objArr, InterfaceC1535 interfaceC1535) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            AbstractC1582.m3678(sb, obj, interfaceC1535);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛳ, reason: contains not printable characters */
    public static float m1354(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛴ, reason: contains not printable characters */
    public static void m1355(SharedPreferencesC1298 sharedPreferencesC1298, C0272 c0272, byte b, String str, int i) {
        HashMap map = sharedPreferencesC1298.f5257;
        if (b == 1) {
            byte[] bArr = (byte[]) c0272.f2024;
            int i2 = c0272.f2022;
            c0272.f2022 = i2 + 1;
            map.put(str, new C0773(i, bArr[i2] == 1));
            return;
        }
        if (b == 2) {
            map.put(str, new C0776(i, c0272.m1151()));
            return;
        }
        if (b == 3) {
            map.put(str, new C0775(i, Float.intBitsToFloat(c0272.m1151())));
        } else if (b != 4) {
            map.put(str, new C0774(i, Double.longBitsToDouble(c0272.m1153())));
        } else {
            map.put(str, new C0777(i, c0272.m1153()));
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛵ, reason: contains not printable characters */
    public static void m1356(SharedPreferencesC1298 sharedPreferencesC1298, C0272 c0272, C2662 c2662, byte b, String str, int i, int i2, byte b2) throws Exception {
        Object objM5585;
        int length;
        C0272 c0273;
        byte b3 = b;
        HashMap map = sharedPreferencesC1298.f5257;
        boolean z = b3 == 9 || b3 == 10 || b3 == 11;
        int iM1151 = z ? c0272.m1151() : c0272.m1155() & 65535;
        int i3 = z ? 4 : 2;
        boolean z2 = (b2 & 64) != 0;
        if (z2 && iM1151 != 32) {
            C2479.m5392("name size not match");
            return;
        }
        switch (b3) {
            case 9:
                b3 = 6;
                break;
            case 10:
                b3 = 7;
                break;
            case 11:
                b3 = 8;
                break;
        }
        if (b3 == 6) {
            map.put(str, new C0779(i2, i + i3, z2 ? c0272.m1156(iM1151) : c0272.m1157(c2662, iM1151), iM1151, z2));
            return;
        }
        if (b3 == 7) {
            if (z2) {
                objM5585 = c0272.m1156(iM1151);
            } else {
                c0272.getClass();
                byte[] bArr = new byte[iM1151];
                System.arraycopy((byte[]) c0272.f2024, c0272.f2022, bArr, 0, iM1151);
                c0272.f2022 += iM1151;
                objM5585 = c2662 != null ? c2662.m5585(bArr) : bArr;
            }
            map.put(str, new C0771(i2, i + i3, objM5585, iM1151, z2));
            return;
        }
        if (z2) {
            map.put(str, new C0778(i2, i + i3, c0272.m1156(iM1151), iM1151, true));
            return;
        }
        if (c2662 == null) {
            c0273 = sharedPreferencesC1298.f5259;
            length = iM1151;
        } else {
            byte[] bArr2 = new byte[iM1151];
            C0272 c0274 = sharedPreferencesC1298.f5259;
            System.arraycopy((byte[]) c0274.f2024, c0274.f2022, bArr2, 0, iM1151);
            byte[] bArrM5585 = c2662.m5585(bArr2);
            C0272 c0275 = new C0272(bArrM5585, 0);
            length = bArrM5585.length;
            c0273 = c0275;
        }
        byte[] bArr3 = (byte[]) c0273.f2024;
        int i4 = c0273.f2022;
        c0273.f2022 = i4 + 1;
        int i5 = bArr3[i4] & 255;
        String strM1156 = c0273.m1156(i5);
        C3239 c3239 = (C3239) sharedPreferencesC1298.f5253.get(strM1156);
        int i6 = length - (i5 + 1);
        if (i6 < 0) {
            throw new Exception("parse dara failed");
        }
        if (c3239 != null) {
            try {
                C0778 c0778 = new C0778(i2, i + 2, C3239.m6207((byte[]) c0273.f2024, c0273.f2022, i6), iM1151, false);
                c0778.f3870 = c3239;
                map.put(str, c0778);
            } catch (Exception e) {
                Log.e("FastKV", sharedPreferencesC1298.f5252, e);
            }
        } else {
            C2260.m5077(sharedPreferencesC1298, "object with tag: " + strM1156 + " without encoder");
        }
        c0272.f2022 = i + i3 + iM1151;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛶ, reason: contains not printable characters */
    public static boolean m1357(SharedPreferencesC1298 sharedPreferencesC1298, boolean z) {
        int iM1151;
        C2662 c2662 = sharedPreferencesC1298.f5254;
        boolean z2 = false;
        if (z && c2662 == null) {
            C2260.m5077(sharedPreferencesC1298, "miss cipher");
            return false;
        }
        C2662 c2663 = z ? c2662 : null;
        C0272 c0272 = sharedPreferencesC1298.f5259;
        String str = sharedPreferencesC1298.f5252;
        c0272.f2022 = 12;
        while (true) {
            try {
                int i = c0272.f2022;
                int i2 = sharedPreferencesC1298.f5255;
                boolean z3 = true;
                if (i >= i2) {
                    if (i != i2) {
                        Log.e("FastKV", str, new Exception("parse dara failed"));
                        return false;
                    }
                    if (!z && c2662 != null && i2 != 12) {
                        z2 = true;
                    }
                    sharedPreferencesC1298.f5263 = z2;
                    return true;
                }
                byte[] bArr = (byte[]) c0272.f2024;
                int i3 = i + 1;
                c0272.f2022 = i3;
                byte b = bArr[i];
                byte b2 = (byte) (b & 63);
                if (b2 < 1 || b2 > 11) {
                    throw new Exception("parse dara failed");
                }
                int i4 = i + 2;
                c0272.f2022 = i4;
                int i5 = bArr[i3] & 255;
                if (i5 == 0) {
                    throw new IllegalStateException("invalid key size");
                }
                if (b < 0) {
                    c0272.f2022 = i4 + i5;
                    if (b2 <= 5) {
                        iM1151 = SharedPreferencesC1298.f5249[b2];
                    } else {
                        if (b2 != 9 && b2 != 10 && b2 != 11) {
                            z3 = false;
                        }
                        iM1151 = z3 ? c0272.m1151() : c0272.m1155() & 65535;
                    }
                    int i6 = c0272.f2022 + iM1151;
                    c0272.f2022 = i6;
                    sharedPreferencesC1298.f5265 = (i6 - i) + sharedPreferencesC1298.f5265;
                    ArrayList arrayList = sharedPreferencesC1298.f5266;
                    C3091 c3091 = new C3091();
                    c3091.f10540 = i;
                    c3091.f10541 = i6;
                    arrayList.add(c3091);
                } else {
                    String strM1157 = c0272.m1157(c2663, i5);
                    int i7 = c0272.f2022;
                    if (b2 <= 5) {
                        m1355(sharedPreferencesC1298, c0272, b2, strM1157, i7);
                    } else {
                        m1356(sharedPreferencesC1298, c0272, c2663, b2, strM1157, i7, i, b);
                    }
                }
            } catch (Exception e) {
                Log.e("FastKV", str, e);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛷ, reason: contains not printable characters */
    public static String m1358(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                C0482 c0482 = new C0482();
                c0482.m1747(str, i, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iM6815 = AbstractC3714.m6815(str.charAt(iCharCount + 1));
                        int iM6816 = AbstractC3714.m6815(str.charAt(i4));
                        if (iM6815 == -1 || iM6816 == -1) {
                            c0482.m1748(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            c0482.m1741((iM6815 << 4) + iM6816);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        c0482.m1741(32);
                        iCharCount++;
                    } else {
                        c0482.m1748(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return c0482.m1736();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛸ, reason: contains not printable characters */
    public static C1079 m1359(EnumC1659 enumC1659) {
        SharedPreferences sharedPreferences = FixApplication.f1285.getSharedPreferences(AbstractC3234.m6206(new byte[]{-6, 84, -109, 62, 0, 90, -35, 122, -26, -59, -86, -101, 60, -76, -81, 79, 125, -35, -108, 44, -113, 47, 37, -6, 92, -114, -21, 79, 83, -102, 52, -113, 80, -55, -41, -48, -100, 127, -121, -82, 7, -24, 103, -123, 79, -35, -89, -68}, new byte[]{-92, 93, -5, -65, -19, -106, -82, 24, -5, -120, -63, -109, -90, 67, -41, -58}), 0);
        boolean z = sharedPreferences.getBoolean(enumC1659.getEnabledKey(), enumC1659.isDefaultEnabled());
        String strM3803 = AbstractC1661.m3803(enumC1659, sharedPreferences.getString(enumC1659.getSourceKey(), enumC1659.getDefaultSource()));
        String string = sharedPreferences.getString(enumC1659.getCustomUrlKey(), "");
        return new C1079(enumC1659, z, strM3803, string != null ? string.trim() : "");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᤝ, reason: contains not printable characters */
    public static boolean m1360(EnumC1659 enumC1659, String str) {
        String strTrim = str.trim();
        if (!strTrim.isEmpty()) {
            return AbstractC0724.m2142(AbstractC3234.m6206(new byte[]{55, 94, -64, 7, -59, 28, -99, -11, -107, -103, -29, 47, 112, -22, -83, -118, 91, -62, -111, -46, -17, 76, 32, -82, 20, 16, -66, 99, -75, 2, -17, -2, 126, 107, -8, -87, 81, 5, -54, 126, -45, -69, -89, 126, 24, -3, 71, 28}, new byte[]{-26, 60, -47, -20, -101, 10, -8, 61, -11, -68, 68, 17, 45, -8, 80, -21}), enumC1659.getCustomUrlKey(), strTrim);
        }
        String strM6206 = AbstractC3234.m6206(new byte[]{1, -35, -56, 1, 45, 87, 100, 18, -37, 106, 29, -70, 113, 66, -124, -9, 82, -89, -75, 3, -62, -118, 12, 88, -73, 99, 67, -78, 79, -11, 24, -44, 102, -84, 102, -76, -77, -79, 120, 108, 47, 97, 72, -97, -62, 33, 53, -119}, new byte[]{44, 51, 16, 125, -15, -60, 121, 9, 90, 113, 100, 59, -108, 124, -37, 36});
        String customUrlKey = enumC1659.getCustomUrlKey();
        int i = AbstractC0724.f3477;
        return FixApplication.f1285.getSharedPreferences(strM6206, 0).edit().remove(customUrlKey).commit();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᤞ, reason: contains not printable characters */
    public static boolean m1361(EnumC1659 enumC1659, String str) {
        return AbstractC0724.m2142(AbstractC3234.m6206(new byte[]{75, 115, 83, -120, -40, -127, 116, -105, 111, 121, -7, 59, 79, -92, 40, -22, -41, 96, 57, -20, -103, -109, 26, -42, 50, -18, 43, 90, -70, 21, -38, -108, 96, -111, -31, 120, -14, 54, -58, -50, -86, 89, 113, 75, 111, 85, -106, -39}, new byte[]{51, 26, -8, -86, -15, 123, 15, 71, 40, 47, -13, -123, 63, 89, 54, 125}), enumC1659.getSourceKey(), AbstractC1661.m3803(enumC1659, str));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲀ, reason: contains not printable characters */
    public static void m1362(Activity activity, View view) {
        C2262 c2262 = AbstractC1058.f4495;
        FrameLayout frameLayout = new FrameLayout(activity);
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 16;
        layoutParams.format = -2;
        layoutParams.type = 1003;
        layoutParams.flags = 201327872;
        layoutParams.softInputMode = 16;
        layoutParams.layoutInDisplayCutoutMode = 1;
        windowManager.addView(frameLayout, layoutParams);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲁ, reason: contains not printable characters */
    public static char m1363(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        C2479.m5388("Array has more than one element.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲇ, reason: contains not printable characters */
    public static Object m1364(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        C2479.m5388("Array has more than one element.");
        return null;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲈ, reason: contains not printable characters */
    public static final C3024 m1365(C3024 c3024) {
        c3024.getClass();
        C3022 c3022M5960 = c3024.m5960();
        AbstractC3027 abstractC3027 = c3024.f10370;
        c3022M5960.f10352 = new C3474(abstractC3027.mo1815(), abstractC3027.mo1814());
        return c3022M5960.m5958();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛱ, reason: contains not printable characters */
    public static List m1366(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return C1200.INSTANCE;
        }
        if (length == 1) {
            return AbstractC1582.m3684(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛲ, reason: contains not printable characters */
    public static float m1367() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }
}
