package top.hookvip.pro.core;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᤝᛶᛵ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public final class C1678 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public static final C0102 f6301;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public static final C0102 f6302;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public static final C0102 f6303;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ, reason: contains not printable characters */
    public static final C0102 f6304;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public static final C0102 f6305;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public static final C0102 f6306;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public static final C0102 f6307;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤞ, reason: contains not printable characters */
    public static final C0102 f6308;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲀ, reason: contains not printable characters */
    public static final C0102 f6309;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲁ, reason: contains not printable characters */
    public static final C0102 f6310;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲇ, reason: contains not printable characters */
    public static final C0102 f6311;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ, reason: contains not printable characters */
    public static final C0102 f6312;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC2005[] f6300 = {new C2422(C1678.class, AbstractC3234.m6206(new byte[]{-118, 23, -9, -107, 43, 63, 91, 40, 109, 91, 80, -41, 96, 42, 92, -15, 126, 36, 47, 25, 16, -125, 39, 100, 107, -57, 96, 82, 74, -110, -13, 37}, new byte[]{-51, 50, -99, -64, -124, 11, -37, 118, 47, 42, 52, 76, 123, -104, -83, 16}), AbstractC3234.m6206(new byte[]{0, 11, 5, -9, -31, -28, -59, 45, -117, -28, -102, 85, -106, -117, -2, -38, 109, 32, 77, 80, -64, 16, -26, 33, -50, 36, -106, -13, 85, -70, 53, 105, 104, -28, -53, 106, -34, -55, 119, 78, -75, 30, -91, 22, 65, 36, -41, -31, 37, 96, -16, 38, -91, -29, -75, -81, 18, 124, -37, -100, -1, 70, 79, -12, -63, 70, 77, -124, 126, 124, 18, 67, -91, 44, 30, -48, -32, -24, 72, 18}, new byte[]{-35, 41, -94, -52, -18, -24, -103, 33, -2, -23, -126, -27, 8, -117, -82, 58}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{59, 81, 117, 114, -54, -29, 13, 94, -19, -60, -45, -36, -12, 45, -117, -90, -77, 81, -20, 12, -112, -46, 4, 15, -68, -120, 80, 53, -36, 113, -36, 70}, new byte[]{-41, 74, -84, -97, -121, 24, -34, 72, 121, 123, -122, -44, 75, 108, -30, -119}), AbstractC3234.m6206(new byte[]{126, -18, 79, 40, -111, 107, 65, 49, -108, 67, -43, -128, -13, 95, -26, -29, 3, 36, -59, -42, -60, -113, -29, -128, 4, 81, 2, 26, -98, 120, -102, -16, -121, 125, 121, -51, -106, -20, 111, 122, 105, -64, 66, -117, -109, -12, -61, 118, -29, -40, -86, -93, 0, 44, -100, 89, -99, 68, 101, 12, -40, -46, 109, -120, 49, 35, 16, -81, -50, 22, -95, -45, -72, -101, 31, -75, 35, -57, 15, 34}, new byte[]{-62, -21, -16, -47, -102, -53, -86, 98, -44, 66, 32, -1, 123, 21, -28, 2}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{-47, 50, 93, 81, 35, -72, 19, 94, -81, -12, 64, -37, 76, 45, -26, 51, -86, 80, 0, 41, 72, 0, -57, -103, -54, 127, -25, -23, -72, -12, -49, 113}, new byte[]{118, -104, -16, -53, -76, 38, -27, 27, 106, 4, -96, -91, 68, 71, 16, -113}), AbstractC3234.m6206(new byte[]{-120, -108, -102, 12, -128, -32, 17, -74, -13, 101, -104, 83, -19, 3, -33, -37, 34, -17, 32, 90, 88, -115, -106, 16, 126, -15, -38, -61, -10, 12, 49, -58, -105, 96, 1, 26, 108, 17, 32, 5, 63, -35, 66, -107, 102, -60, 122, -117, -120, -122, -1, -65, -7, -50, -41, -35, 52, -60, 124, 111, 126, 19, -46, -1, -22, 81, -93, 43, -79, -1, -6, -65, -25, -6, 22, 56, -20, -94, -117, 121}, new byte[]{64, 117, 44, -126, -28, -122, -68, -88, -31, 10, 50, -88, -79, 103, 121, 40}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{68, 11, -55, -19, 21, 61, -85, 70, -65, 63, -24, -1, -15, -119, -85, -10, -22, 35, -99, -18, -107, -107, -93, 33, 48, 33, 94, -67, 40, -92, -28, 106}, new byte[]{8, -16, 66, 7, 94, -88, -11, -113, -27, -21, 23, -58, 44, -99, 107, 102}), AbstractC3234.m6206(new byte[]{61, -49, 50, -91, 70, -31, -56, -97, -39, 88, -117, -121, 121, 108, 90, 2, 92, 60, -97, 33, -55, -38, -56, 27, -19, 34, 32, -96, 126, 4, -47, -39, -111, -38, -14, -40, -19, -86, -80, -6, 45, 115, 52, 114, -3, -16, -3, -80, -93, 53, -35, -126, -11, -80, 126, 73, 52, -32, 85, 66, 114, -79, 37, -40}, new byte[]{80, 66, 71, 102, -6, -46, 109, 6, 30, -105, -22, 87, -4, -17, 59, -33}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{107, 121, -8, -52, -35, 57, 76, -46, -87, -43, -104, -24, 104, 85, -121, 1, -106, -37, -28, -34, -6, -117, -5, 95, 66, 103, -124, 39, 100, -83, 104, -26}, new byte[]{-18, -105, -76, -3, -43, 103, 41, 126, -7, 95, -36, -101, -117, -68, 126, 26}), AbstractC3234.m6206(new byte[]{48, 84, -90, -88, 6, 31, -96, 59, 58, 122, 3, 9, 41, -15, 115, -19, 69, 86, -18, -46, 46, 64, -16, -79, -101, 44, -115, 9, -33, -105, -92, 16, -35, -6, -19, -22, 37, 113, -30, -113, 3, -20, -61, -106, 33, 57, 92, 91, -36, -88, -58, 101, -28, -126, -89, 18, 64, -50, -104, -74, -32, -118, -59, -99}, new byte[]{72, 20, 94, 58, -127, 101, 81, -38, 20, 105, -19, -49, 94, -108, -109, 77}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{-20, 8, -97, 43, -37, -14, 35, -74, -117, 24, 27, 6, -44, 112, 119, -1, -39, 91, 34, -4, 74, -39, -44, 52, -40, -28, 31, 114, 78, 15, 75, -22, -82, -112, 22, 93, -3, 87, -121, -91, 114, -94, -112, -9, -15, 18, 56, 76}, new byte[]{37, 61, 59, -89, -21, -119, -13, -84, 69, -90, -20, 24, -32, 27, -52, -125}), AbstractC3234.m6206(new byte[]{12, -50, 40, 13, 96, 39, -18, -123, 2, -44, -40, -83, -60, -12, -124, -50, -119, -90, 93, -98, 27, 21, 46, 66, -22, -115, 25, -50, -84, 15, 47, -53, -86, 87, 36, -54, 85, 95, -6, -73, -81, -18, 9, -19, -56, -127, -25, -11, -14, -128, -27, -104, 38, 122, -17, 87, 117, -37, -63, -45, -6, -31, 85, -71, 49, 17, 108, 60, 16, -123, -8, -37, -5, 53, -103, 17, -37, -65, 24, 127}, new byte[]{42, 70, -57, -89, -84, 61, -5, 12, -64, -118, -13, 95, 0, -27, 17, -120}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{101, 100, -79, 70, 95, 69, -74, 124, -118, 95, 21, -2, -77, 100, 109, -2, 19, 104, -25, -19, 62, -128, -24, 46, -38, 113, -65, 19, -30, -17, 83, 49}, new byte[]{70, -77, 83, -104, 81, 63, 30, 14, -53, -95, 82, -69, -59, 105, 27, 108}), AbstractC3234.m6206(new byte[]{-94, -17, 50, 115, 32, 117, 97, 97, 16, -79, 32, -55, 8, -112, -22, 41, 2, 74, -75, 95, -53, -19, -116, 30, 114, 80, 62, -115, -78, 11, 21, 58, -14, 98, -31, 79, -86, 23, 113, -60, 65, 87, 2, 22, 62, -80, 22, 73, 72, 9, -113, 126, -30, -102, 93, 109, -31, -61, -126, -95, 56, -36, 38, -57}, new byte[]{113, 13, 114, 67, -55, 72, 111, 77, 3, 23, -61, 58, 104, -123, -6, -62}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{-2, -93, 55, 103, -54, 30, -60, -92, 17, 64, -128, -70, 91, 69, -6, 118, 9, -40, 24, -100, 51, 50, -37, -118, -42, 83, 90, -62, -71, -62, -43, 56}, new byte[]{11, 35, -68, 102, -42, 126, 22, -71, 123, 1, 103, 116, 10, -91, 86, -10}), AbstractC3234.m6206(new byte[]{-47, -87, -105, -98, 69, 109, 31, 110, -10, 127, -16, -23, -73, 37, -127, 79, 91, -19, -75, 75, 100, -14, -69, -4, 113, 8, -49, -118, 6, 64, 119, -62, -56, 41, -32, 4, -19, -25, -125, -46, 4, -113, 105, -86, -12, 23, -112, 63, 36, 92, -122, 51, 108, 27, -63, -30, 33, 49, -41, -54, 105, -25, -18, -98}, new byte[]{-92, -67, -21, -84, 89, 115, 96, 7, -101, 5, -58, 6, 56, 98, -7, 127}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{110, 72, 55, 109, 18, -48, -75, 1, -61, -128, -44, -77, -109, -76, 71, -12, -4, -59, -117, -27, -84, 13, -24, 121, 80, 3, -80, -52, 52, 52, -53, 42}, new byte[]{37, 99, 29, 54, -10, 80, -83, -69, 118, 44, 105, -109, -22, 28, 4, -96}), AbstractC3234.m6206(new byte[]{-51, 40, 29, -107, -56, -104, -120, -25, -119, 68, 52, -45, 12, 102, -57, -48, 127, -106, -13, -127, 13, 15, -31, 77, -115, -8, -46, 63, 22, 116, 42, -47, 53, -103, -49, 60, 2, -85, -67, -67, -20, 106, -107, -8, -97, 81, 43, -26, -101, -99, 119, -75, 61, -45, 26, 95, -124, -87, 62, -111, 80, -32, -96, -94}, new byte[]{-22, -14, 117, 32, -24, 42, 33, 109, -81, 4, -72, 100, -103, -23, 103, 122}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{-6, 81, -16, -8, -53, -108, -14, 45, -92, -98, 74, 110, 127, -79, 76, 57, 82, 50, -10, 88, -58, 112, -22, 9, -29, 117, 30, 11, 127, -14, -60, 36}, new byte[]{-56, -93, -112, -115, -99, -12, 37, -68, -41, -112, -106, -125, 12, -74, 17, 127}), AbstractC3234.m6206(new byte[]{53, -21, -101, 1, -86, 37, 93, -46, -33, 38, -60, -5, 2, 79, -10, -6, -114, -93, -10, -66, 104, -50, 94, -79, 50, 8, 29, -57, -9, 72, 108, -1, -121, 79, -3, 40, 29, -38, 15, 96, 14, 46, 98, 1, -35, 38, 60, -56}, new byte[]{88, 91, -50, -93, -17, 93, -22, 45, -70, 20, -110, -111, 10, 4, 53, 125}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{-58, 61, -31, -32, -86, -29, 70, -76, 109, -78, 103, -121, -43, 89, -17, 121, -127, -69, 32, -107, -123, 37, -97, -28, 39, 64, -10, -123, 77, -20, 110, 86}, new byte[]{75, -18, 98, -100, 98, 109, -114, 104, -114, 73, -1, 9, -39, 92, 110, -24}), AbstractC3234.m6206(new byte[]{-60, 43, 93, 97, -110, 10, 17, 63, 14, -54, -33, 31, 19, 38, -96, 126, -73, -121, 99, -38, 85, 73, 13, -122, 43, -19, 121, -77, 86, 65, 39, -123, 41, 66, 19, -55, -49, -88, 125, 125, 96, -24, 110, 15, -37, 60, 31, 55, -88, -60, 61, -88, 82, 85, -67, 70, 50, 99, 96, 58, 19, 35, 83, 92}, new byte[]{103, -47, -62, -4, -66, -74, 58, 69, 120, -28, 21, -76, -21, 84, -109, -4}), 0), new C2422(C1678.class, AbstractC3234.m6206(new byte[]{-109, -26, -29, -66, -15, 68, -75, 60, 51, -84, 24, -62, -23, -11, -54, 109, 18, 97, 79, -20, -12, 95, -98, 56, -44, 53, -14, 114, -19, -128, 88, -103}, new byte[]{120, -65, 43, -31, 86, -66, -107, 111, 58, 19, -64, 74, -1, -59, -45, -11}), AbstractC3234.m6206(new byte[]{33, 45, -87, -55, 40, -67, 108, -79, -64, -103, 27, -41, -123, 93, -123, -111, 46, -3, -126, -16, -83, 25, 92, 1, 109, 89, 18, 50, 126, -14, 12, -42, 104, -124, 71, 62, -72, 3, -78, -51, 47, 113, 27, 115, 79, 97, -15, -100}, new byte[]{-126, -37, -92, -122, -106, 54, 31, 49, 87, -56, -125, -114, -128, 28, 48, 42}), 0)};

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static final C1678 f6299 = new C1678();

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛱ, reason: contains not printable characters */
    public static final AtomicBoolean f6313 = new AtomicBoolean();

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛲ, reason: contains not printable characters */
    public static final HashMap f6314 = new HashMap();

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛳ, reason: contains not printable characters */
    public static final LinkedHashSet f6315 = new LinkedHashSet();

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛴ, reason: contains not printable characters */
    public static final HashMap f6316 = new HashMap();

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛵ, reason: contains not printable characters */
    public static final LinkedHashSet f6317 = new LinkedHashSet();

    static {
        int i = 3;
        int i2 = 4;
        f6301 = new C0102(i);
        f6302 = new C0102(i2);
        f6303 = new C0102(i);
        f6304 = new C0102(i2);
        f6305 = new C0102(i2);
        f6306 = new C0102(i);
        f6307 = new C0102(i);
        f6308 = new C0102(i);
        f6309 = new C0102(i);
        f6310 = new C0102(i2);
        f6311 = new C0102(i);
        f6312 = new C0102(i);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public static Method m3822(String str) {
        if (str == null) {
            return AbstractC2084.m4755(ContextWrapper.class, AbstractC3234.m6206(new byte[]{-20, -124, -71, -101, 34, -38, -70, -50, 7, -88, 75, -41, 24, -21, -109, -41, -15, 78, -20, 99, 123, 35, -75, -3, -20, 65, 41, -117, -95, 93, -107, 100, -55, 12, 7, 31, -20, -67, 76, 106, -57, 7, 63, 115, -128, -4, -126, 29}, new byte[]{20, 127, -55, -94, -51, -90, 88, -47, 21, -80, 54, -31, 41, -14, -94, -127}), Context.class);
        }
        Class clsM4784 = AbstractC2084.m4784(str);
        String strM6206 = AbstractC3234.m6206(new byte[]{-55, 83, 10, 58, 19, 100, 96, -104, -122, 102, 78, -118, -9, 13, -95, -60, -5, 17, -72, -16, -70, -128, -56, -43, 92, -49, 42, 74, -64, -5, -122, -126, 28, -46, 18, 17, -87, -14, 8, 117, -100, -78, 80, -6, -42, 77, -116, 115}, new byte[]{99, 46, 110, 68, 77, 58, 126, -8, -13, -117, 108, -2, 13, -25, 113, 122});
        AbstractC3234.m6206(new byte[]{126, 117, -100, 119, 64, 77, 9, 81, -91, 104, 22, 101, -23, -117, -64, 51, 13, 87, 103, -104, 61, -109, 125, 26, 117, -85, 94, -108, -29, -92, 119, -61}, new byte[]{-3, 38, 98, 43, 67, 44, 109, 77, 125, -83, 16, 101, 90, 110, -52, 23});
        AbstractC3234.m6206(new byte[]{121, -79, 48, 50, 65, 97, 26, -6, -85, 52, 60, 48, -54, 21, -48, 108, -81, 84, -99, 62, -127, -126, 73, -20, 7, 15, -49, 114, 92, -124, -65, -16}, new byte[]{51, -1, 79, -10, -52, -21, 95, 89, -18, -25, -54, 29, -114, 89, -26, -36});
        AbstractC3234.m6206(new byte[]{76, 84, -44, 76, 85, -17, -84, 51, 82, -109, -46, -69, 43, -37, 126, -65, 50, 20, -64, -17, 60, 94, -94, 26, 101, 31, -83, 13, -71, 61, 8, -95}, new byte[]{19, -80, -93, -102, -100, 63, -114, 107, -49, 124, -16, -109, -49, -128, -23, -118});
        C3684 c3684M3726 = AbstractC1584.m3726(clsM4784);
        c3684M3726.f12041 = strM6206;
        c3684M3726.m6779((Class[]) Arrays.copyOf(new Class[]{Context.class}, 1));
        return c3684M3726.m6773();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public static final String m3823() {
        String str = f6299.m3836().sourceDir;
        AbstractC3234.m6206(new byte[]{12, -9, 111, -89, -77, 3, 41, 90, -13, -85, 117, -105, 109, 107, -110, -58, 103, 70, 116, 35, -38, 85, -65, -75, -112, 13, 95, -72, 111, -66, -3, 8}, new byte[]{72, 69, -83, 99, 116, -56, 117, 127, 72, -69, -79, 100, 39, -66, 90, -16});
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public static C1030 m3824(C1678 c1678, AbstractC1583 abstractC1583, int i) {
        String strM3831 = m3831();
        if ((i & 2) != 0) {
            abstractC1583 = new C0963();
        }
        c1678.getClass();
        AbstractC3234.m6206(new byte[]{46, 73, 117, -23, 37, -43, -10, 112, -59, 29, -68, 111, 72, -111, -18, -127, 127, 121, 59, 101, 12, 104, -49, 30, 97, 17, -28, 80, -54, 49, 20, 58}, new byte[]{-108, -99, -65, 104, -40, -75, 78, -83, -81, -71, 74, -32, -83, -26, -109, -109});
        AbstractC3234.m6206(new byte[]{-46, -96, -99, -20, -19, -60, -18, 39, 13, -53, -58, 101, -75, -103, 8, -66, 120, -99, -127, -37, -13, -31, -58, 54, 32, 28, -88, -96, 111, 22, -37, -55}, new byte[]{-7, 14, -32, 10, 60, -111, -32, 4, -86, 96, 39, 21, -41, 122, -78, 78});
        if (!f6313.getAndSet(true)) {
            System.loadLibrary(AbstractC3234.m6206(new byte[]{-3, -78, -33, 58, -117, -128, -53, 29, 42, 124, -34, -37, 69, -12, -25, 90, -97, -3, 52, 39, 95, 51, -110, -118, 25, -40, 18, -12, 1, -98, -62, -119}, new byte[]{4, 111, 50, -128, 48, 49, -71, 7, -111, 51, -2, 104, 3, -6, 108, -68}));
        }
        if (abstractC1583 instanceof C0963) {
            String str = ((C0963) abstractC1583).f4407;
            AtomicReference atomicReference = AbstractC1034.f4437;
            str.getClass();
            AbstractC1034.m2667();
            Object obj = AbstractC0523.f2880;
            return AbstractC0523.m1827(strM3831, new C1032(strM3831, str));
        }
        if (!(abstractC1583 instanceof C0962)) {
            throw new C2457();
        }
        ClassLoader classLoader = ((C0962) abstractC1583).f4406;
        AtomicReference atomicReference2 = AbstractC1034.f4437;
        classLoader.getClass();
        AbstractC1034.m2667();
        Object obj2 = AbstractC0523.f2880;
        return AbstractC0523.m1827(strM3831, new C1033(strM3831, classLoader));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤞ, reason: contains not printable characters */
    public static final ClassLoader m3825() {
        ClassLoader classLoader;
        f6299.getClass();
        InterfaceC2005[] interfaceC2005Arr = f6300;
        Context context = (Context) f6304.m832(interfaceC2005Arr[3]);
        if (context != null && (classLoader = context.getClassLoader()) != null) {
            return classLoader;
        }
        Context context2 = (Context) f6305.m832(interfaceC2005Arr[4]);
        ClassLoader classLoader2 = context2 != null ? context2.getClassLoader() : null;
        return classLoader2 == null ? (ClassLoader) f6307.m832(interfaceC2005Arr[6]) : classLoader2;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲀ, reason: contains not printable characters */
    public static C0726 m3826() {
        return new C0726(AbstractC3234.m6206(new byte[]{46, -125, 24, -59, -127, 35, 31, -117, -118, 124, -4, -70, 36, -87, -26, 63, -29, -49, -9, 36, 28, -51, 56, -37, 101, 68, -110, -111, -121, -27, 37, -28}, new byte[]{-94, -39, -14, 112, -24, 88, -46, 42, 6, 37, -54, 83, 73, 80, 7, -71}), AbstractC3234.m6206(new byte[]{119, -69, -42, 58, 57, -47, 47, -1, -20, -42, -8, -8, -60, 37, -102, 45, -66, 52, -127, 31, 11, 120, -95, -61, -75, 96, 47, 106, 88, -21, -55, 16, 41, -71, -64, -39, 65, -95, 90, 0, 112, -73, 92, -118, 120, -81, 99, 25}, new byte[]{125, -4, 26, 82, -72, 25, -87, -15, 76, 57, -72, -74, 0, 25, -100, -79}));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲁ, reason: contains not printable characters */
    public static C0726 m3827(String str) {
        String str2;
        Object objM2143;
        AbstractC3234.m6206(new byte[]{76, -13, 62, -115, 53, 8, 89, -30, -102, -14, -14, 94, 26, 93, 45, 69, 89, -40, -14, 26, 13, 108, 100, 8, 119, 57, -1, -73, -64, -17, 80, -52}, new byte[]{-48, 115, 16, 79, 48, 48, -37, -76, -3, -124, 56, 88, -42, 15, -49, -73});
        str.getClass();
        String strConcat = "config.".concat(str);
        C0726 c0726M3826 = m3826();
        if (c0726M3826.m2149(strConcat)) {
            C0659 c0659M5836 = AbstractC2931.m5836(String.class);
            if (c0659M5836.equals(AbstractC2931.m5836(String.class))) {
                objM2143 = C0726.m2148(c0726M3826, strConcat);
            } else if (c0659M5836.equals(AbstractC2931.m5836(Boolean.TYPE))) {
                objM2143 = Boolean.valueOf(c0726M3826.m2150(strConcat, false));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Integer.TYPE))) {
                objM2143 = Integer.valueOf(C0726.m2146(c0726M3826, strConcat));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Double.TYPE))) {
                objM2143 = Double.valueOf(C0726.m2144(c0726M3826, strConcat));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Long.TYPE))) {
                objM2143 = Long.valueOf(C0726.m2147(c0726M3826, strConcat));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Float.TYPE))) {
                objM2143 = Float.valueOf(C0726.m2145(c0726M3826, strConcat));
            } else {
                objM2143 = c0659M5836.equals(AbstractC2931.m5836(byte[].class)) ? C0726.m2143(c0726M3826, strConcat) : c0726M3826.m2153(strConcat, String.class);
            }
            if (objM2143 == null) {
                C2378.m5283(AbstractC3234.m6206(new byte[]{121, 92, 104, -88, 117, -114, -100, -118, 67, -46, 85, 3, 41, -43, 74, 43, -101, -113, -71, -40, 79, 78, 43, -2, -81, -127, 15, -92, 40, -92, 112, 39, -69, -36, -17, 87, -60, 123, 121, -19, 31, -47, -39, 5, 32, 58, 110, 42, 33, -107, 89, 63, 69, -61, -71, -3, 107, 118, 80, 20, 55, -128, 16, -53, 42, -78, 29, -53, -99, 105, -102, 117, -91, 39, -77, -57, -93, 60, -63, -35}, new byte[]{4, 88, 3, 110, -77, -77, -32, 52, 44, 99, -10, -63, 61, -122, -83, -60}));
                return null;
            }
            str2 = (String) objM2143;
        } else {
            f6299.getClass();
            C2870.f9901.getClass();
            String strConcat2 = "HV.".concat(C2870.m5709(13));
            c0726M3826.m2154(strConcat, strConcat2);
            str2 = strConcat2;
        }
        return new C0726(strConcat, str2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲇ, reason: contains not printable characters */
    public static final Context m3828() {
        f6299.getClass();
        InterfaceC2005[] interfaceC2005Arr = f6300;
        Context context = (Context) f6304.m832(interfaceC2005Arr[3]);
        if (context != null) {
            return context;
        }
        Context context2 = (Context) f6305.m832(interfaceC2005Arr[4]);
        if (context2 != null) {
            return context2;
        }
        C2378.m5283(AbstractC3234.m6206(new byte[]{-122, -102, 96, 117, 94, -30, 97, -33, -57, -115, 123, -48, -16, -123, -81, -43, -41, -127, -82, 106, -118, -67, 74, 43, 69, 18, -2, 18, -40, 46, 77, 107}, new byte[]{-106, -41, -92, 97, 72, -48, 99, 105, 118, 67, -36, 69, -19, -90, -99, -102}));
        return null;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ, reason: contains not printable characters */
    public static final int m3829(String str, String str2) {
        AbstractC3234.m6206(new byte[]{127, -41, -71, 29, -61, -71, 74, -102, -85, 95, 68, 114, -39, 25, 2, -14, 91, -35, 110, 121, 46, 8, -110, 36, 127, 118, -10, -84, -33, 2, -103, -112}, new byte[]{14, -40, -33, 96, -35, 108, -106, 17, 90, 66, -62, 41, -21, 19, 117, -36});
        AbstractC3234.m6206(new byte[]{-12, -70, -70, -76, 23, 74, 102, -119, 60, -34, 108, -98, -12, -81, -17, -36, -27, 16, 123, 97, -40, -114, 42, -110, 61, -63, -99, -49, -63, 85, -25, -41}, new byte[]{76, -71, -115, -61, 118, 59, 15, 78, -42, -75, -85, 53, 59, 106, -70, -23});
        return m3830(str, str2, f6299.m3837());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛱ, reason: contains not printable characters */
    public static final int m3830(String str, String str2, String str3) {
        AbstractC3234.m6206(new byte[]{-7, -9, 108, -111, 1, 88, 7, 126, -40, -109, 85, 34, 58, -80, 87, -51, 24, -108, 52, -22, -101, -96, -32, 54, 41, -114, -85, -64, -23, 100, -34, 125}, new byte[]{-56, 75, 123, 9, 120, -27, 72, 16, 3, 36, -99, 15, -39, -113, 66, 108});
        AbstractC3234.m6206(new byte[]{-92, 84, -115, -71, 93, 22, -104, -73, -47, -26, 87, -95, -36, 73, -25, -6, 72, -18, 118, -53, -46, 50, 30, -69, -46, 55, -3, -38, 68, 34, -16, -59}, new byte[]{7, -18, 120, -97, 103, 6, -121, -3, 18, -59, 127, 73, -52, -28, 42, 11});
        AbstractC3234.m6206(new byte[]{114, -36, -51, -52, -117, 27, 40, -8, -78, 82, 41, -119, -10, 15, 35, -72, 119, -99, 86, -114, 74, 111, 112, -97, 14, -74, -96, -119, -27, 46, -128, 90}, new byte[]{-28, 117, 98, 32, -46, 3, -47, 81, 96, 23, -77, -84, -123, -104, -81, -84});
        str3.getClass();
        return m3828().getResources().getIdentifier(str, str2, str3);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛴ, reason: contains not printable characters */
    public static final String m3831() {
        String packageName;
        C1678 c1678 = f6299;
        c1678.getClass();
        InterfaceC2005[] interfaceC2005Arr = f6300;
        Context context = (Context) f6304.m832(interfaceC2005Arr[3]);
        if (context != null && (packageName = context.getPackageName()) != null) {
            return packageName;
        }
        Context context2 = (Context) f6305.m832(interfaceC2005Arr[4]);
        String packageName2 = context2 != null ? context2.getPackageName() : null;
        return packageName2 == null ? c1678.m3837() : packageName2;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛵ, reason: contains not printable characters */
    public static C2708 m3832(C1678 c1678) {
        String strM3837 = c1678.m3837();
        c1678.getClass();
        AbstractC3234.m6206(new byte[]{46, 70, 2, -113, 6, -47, -127, 21, 11, 5, -63, 13, -20, -31, -125, -33, -119, 80, -21, 96, 123, 55, 117, -29, -105, 95, -33, 109, 16, -119, -14, -35}, new byte[]{-77, 7, -90, 90, -125, -40, 106, 26, 55, 28, 38, -95, -31, -67, -20, -48});
        return (C2708) f6314.get(strM3837);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛷ, reason: contains not printable characters */
    public static void m3833() {
        f6314.put(AbstractC3234.m6206(new byte[]{-32, 51, 64, 53, -37, -20, -40, -65, -22, 123, -100, 21, -126, 22, -52, -118, 65, -65, -65, -62, -33, 91, 75, 62, -67, 124, -12, -56, -91, 9, -18, 22, 76, -59, 92, 47, -28, 23, 99, 10, -66, -68, 88, -121, 104, 110, -3, -34}, new byte[]{-40, 57, -94, 1, -62, -87, -22, 48, -21, 86, -44, 37, 8, 9, 40, -70}), new C2708(AbstractC3234.m6206(new byte[]{-41, 18, -111, -109, -46, -107, 118, 83, 10, -85, -66, 71, -111, -24, -15, 35, 37, 73, -65, 108, 86, -117, -37, -3, -111, 95, 105, 65, 109, -57, -44, -62, -73, 77, 38, -103, 12, -103, -96, 27, -77, -121, 61, 37, -49, -127, -12, -6, 90, -112, -101, -104, 4, -13, 93, 61, -69, 74, 96, -43, 36, 18, 87, 86}, new byte[]{48, -45, 118, 112, -36, 116, 26, -40, -98, -28, 89, 102, 62, 122, 93, -117}), AbstractC3234.m6206(new byte[]{-68, 39, -22, -16, -68, 64, 90, -119, 40, -29, -121, -72, 111, 5, 90, -116, -75, 9, -77, -115, 127, 41, 95, -59, 93, 124, -126, 7, 110, -11, -124, 4, -38, -37, -22, -43, 27, -34, -64, 106, 16, -39, 95, -78, -18, 91, 39, -102, -14, 35, 24, 104, 56, 97, -84, -51, -42, -113, 108, -5, -53, 43, 4, -92}, new byte[]{-113, 86, -100, 84, 20, -110, -112, 60, -116, -35, 24, -114, -99, 46, 79, -30})));
        String strM6206 = AbstractC3234.m6206(new byte[]{100, 36, 98, 108, 124, -118, -117, -126, -46, -16, -106, -50, -89, -47, 35, -68, -112, -122, -84, -81, -9, -100, 57, 54, -18, 118, -76, 120, -99, 40, 19, -25, 76, 82, -43, -18, 40, 39, -108, 120, 37, -50, 82, 48, -95, -120, -60, 100}, new byte[]{-49, 69, -34, -94, -114, 32, -62, 92, -119, 96, 26, 27, 92, -10, 110, -27});
        LinkedHashSet linkedHashSet = f6315;
        linkedHashSet.add(strM6206);
        linkedHashSet.add(AbstractC3234.m6206(new byte[]{45, 3, 31, 60, -67, -56, 34, -73, 46, 68, -8, 65, -128, 13, -74, 86, -4, 44, -10, 57, -97, 40, 98, -2, 58, 19, -62, 17, -59, -112, 33, -92, 63, 23, 124, -50, 52, 51, 106, 104, 114, 27, -48, -63, 90, 98, -103, -3}, new byte[]{-28, 72, 47, 117, 35, -30, 90, 1, 5, 61, -60, -103, -15, 53, -127, -47}));
        linkedHashSet.add(AbstractC3234.m6206(new byte[]{90, 68, -7, -44, -99, 7, 78, -108, -61, 78, -102, 114, -26, -44, 102, 107, -102, 18, -68, 3, 65, -39, -108, 2, 4, 89, 127, 69, -30, -95, 123, 62, -48, -108, -48, -27, 26, -54, 38, -48, 6, -8, 127, 26, -21, 127, -95, 24}, new byte[]{-37, -72, 64, -44, 87, 53, 80, -76, -111, -34, 97, -121, -126, 85, -48, 102}));
        linkedHashSet.add(AbstractC3234.m6206(new byte[]{-125, 37, -36, 25, 48, -95, 65, -94, -92, 126, -68, 118, 116, 32, 93, -114, 123, -25, 56, -78, -65, 111, -120, 60, -79, 15, 14, -114, 120, -88, 61, -89, -41, -110, -80, -116, 104, 8, -9, -62, -78, -89, 60, 60, 53, -57, -126, 60}, new byte[]{25, -93, 13, -87, -36, 72, 58, -126, -5, 51, 120, 117, 24, 119, 125, -28}));
        String strM6207 = AbstractC3234.m6206(new byte[]{20, -54, -9, 111, 66, -76, -59, 115, 5, -13, 38, 50, 34, -40, 52, -109, 126, 56, 19, -39, 118, -82, -54, -95, -104, -35, 49, -27, -94, 69, -57, 88, 117, 82, 60, -101, -22, -115, -77, -69, 101, 4, -59, 54, -40, -76, -121, 94}, new byte[]{-76, 50, -48, -54, 86, -63, -48, 102, 84, -96, -59, -72, 45, -124, 14, 100});
        C1555 c1555 = new C1555(3);
        HashMap map = f6316;
        map.put(strM6207, c1555);
        map.put(AbstractC3234.m6206(new byte[]{-117, 72, -55, 51, 56, -22, 42, -11, -98, 58, -69, 53, 79, 28, 78, 126, 28, -88, -44, 66, -101, -103, 125, 114, -29, -118, 24, 90, 9, -113, 92, 81}, new byte[]{125, 101, -92, -64, -102, -2, 12, -36, 28, -26, 106, -123, 19, 92, -70, -120}), new C1555(4));
        map.put(AbstractC3234.m6206(new byte[]{118, -40, -77, 44, -33, -103, -53, 42, 31, -76, -122, 85, 109, -89, 3, 9, 43, -95, 3, -38, 86, 46, 116, -13, -54, -43, 54, -89, 103, 109, 92, 78, -47, -110, 73, -82, -107, 73, 10, 51, -112, 36, -92, 116, 73, -17, -89, -125, -47, 88, -54, -29, -116, 39, 44, -58, 106, -23, -7, -103, 24, 74, -2, -102}, new byte[]{104, -30, -120, 53, 11, 23, 57, 33, -107, -38, -41, 42, 103, -89, -29, -124}), new C1555(5));
        map.put(AbstractC3234.m6206(new byte[]{-5, 5, 3, -102, 84, -28, -126, 66, 78, 60, -89, -53, -27, 95, -21, 13, -94, -108, 69, -76, -66, 117, -118, 119, 71, -122, 85, 91, -77, -69, -115, -109, -111, -31, -18, -80, -75, -48, -88, -61, -11, -12, 103, 87, -49, -78, 125, -41}, new byte[]{-55, 35, 103, -73, -34, 82, 115, -97, 18, -66, 75, -70, 81, 77, 84, 111}), new C1555(6));
        map.put(AbstractC3234.m6206(new byte[]{7, -104, 96, -92, -114, -111, 124, -118, 58, 15, 61, 125, -124, 13, -100, 63, -39, -96, -2, -91, -41, 43, 108, 98, -53, -51, -67, -72, 87, 51, -114, -25, -18, 22, 109, 104, -96, -128, 110, -90, -96, 30, 119, 26, 91, -25, 111, -104}, new byte[]{-41, 39, 23, 71, -110, 39, 47, 127, 98, -72, 116, 57, -34, -118, -21, 9}), new C1555(7));
        String strM6208 = AbstractC3234.m6206(new byte[]{7, 114, 20, 17, 98, -54, 123, -97, 55, 92, 92, 62, -19, 120, 72, -81, -32, 104, -44, -98, 29, -20, -117, -121, 6, -36, -100, 12, 108, -75, -49, -44, 96, 110, 22, 52, 12, -64, 33, -122, 111, -4, -10, 18, -100, -69, 36, 108, 96, 30, 4, 118, 35, -17, -83, 68, 39, 97, 44, -17, 30, 30, -127, 79}, new byte[]{-116, 71, -52, 102, 97, -38, -15, -88, -119, 117, 42, -126, -37, 115, -9, 126});
        LinkedHashSet linkedHashSet2 = f6317;
        linkedHashSet2.add(strM6208);
        linkedHashSet2.add(AbstractC3234.m6206(new byte[]{71, -39, -62, 101, -11, 0, -108, -79, 75, -26, 13, -127, 75, 40, 100, 3, 37, 114, 74, 86, -110, 70, -67, -44, -35, 42, -107, -69, -111, -98, 117, -68, -45, -92, -71, 82, -22, -60, 105, 126, -29, -41, -15, -66, 110, 82, -71, 28}, new byte[]{77, -125, -86, -15, 95, -42, 72, 108, 75, 7, -66, -15, -14, -115, 27, 89}));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᤝ, reason: contains not printable characters */
    public static final boolean m3834() {
        C1678 c1678 = f6299;
        c1678.getClass();
        return ((String) f6309.m832(f6300[8])).equals(c1678.m3837());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public final String m3835(String str) {
        AbstractC3234.m6206(new byte[]{-86, -5, -52, -32, 73, -19, 105, 69, 64, -70, 52, 35, 105, -76, -82, -37, -111, 58, -42, 25, 57, -71, 28, 55, -81, 15, -49, -110, -90, -89, 14, -100}, new byte[]{-117, -49, -116, 21, 77, 71, 88, 97, 107, 23, -123, -20, 14, -16, 84, 81});
        String str2 = String.format(str, Arrays.copyOf(new Object[]{(String) f6311.m832(f6300[10]), Integer.valueOf(m3838())}, 2));
        AbstractC3234.m6206(new byte[]{-50, -89, 96, -55, 83, 76, -42, -14, -40, 25, -3, -14, 18, -68, -121, -83, -66, -107, -99, 12, 21, -118, -128, 116, 37, -66, -89, 76, 79, -53, 116, 74}, new byte[]{118, 61, 62, -111, 84, 106, -49, -70, -3, -87, -77, 63, -105, 114, -53, -54});
        return str2;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public final ApplicationInfo m3836() {
        return (ApplicationInfo) f6306.m832(f6300[5]);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public final String m3837() {
        return (String) f6308.m832(f6300[7]);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ, reason: contains not printable characters */
    public final int m3838() {
        return ((Number) f6312.m832(f6300[11])).intValue();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public final Method m3839() {
        Object objM888;
        String str;
        try {
            Class clsM4786 = AbstractC2084.m4786(AbstractC3234.m6206(new byte[]{44, 10, 124, 114, 63, -49, 96, 38, -55, 85, -103, 13, 102, 63, -110, 23, -26, 69, 34, -118, 6, -36, 47, 87, -25, -4, 7, -40, -11, -82, 109, 27}, new byte[]{24, -26, -6, 102, 59, 45, -87, -124, -84, 79, -127, -102, -7, 105, 96, 78}));
            if (clsM4786 != null) {
                Object objM4726 = AbstractC2084.m4726(AbstractC3234.m6206(new byte[]{-42, 106, 47, 112, 119, -48, -96, 24, 68, 15, 51, 46, 49, 101, -28, 11, -75, -43, -52, -61, 91, -97, -41, -78, 64, -9, -2, 3, -88, 90, 73, 55}, new byte[]{127, 84, 115, 65, -28, -18, -7, 55, 124, 17, -37, 69, -47, 75, -37, 36}), AbstractC2084.m4705(clsM4786, new Object[0]));
                AbstractC2084.m4784((String) objM4726);
                str = (String) objM4726;
            } else {
                if (AbstractC2084.m4786(AbstractC3234.m6206(new byte[]{77, -79, -116, -71, -28, 85, 41, -67, 101, 4, -88, 114, 90, 32, 115, -31, -39, -114, -61, 47, 8, -61, -85, 58, 92, -113, -15, -3, -10, -48, -14, 84, -61, -59, -57, -93, -2, -58, -121, 27, -16, -45, 69, -95, -48, -89, 97, 39}, new byte[]{-72, 117, -94, -112, 81, 47, -85, 47, 38, 20, 68, 103, 57, -28, 93, 38})) == null) {
                    throw new RuntimeException();
                }
                Object objM4728 = AbstractC2084.m4728(AbstractC3234.m6206(new byte[]{-27, 14, -53, 36, 52, -35, 93, 100, 51, 1, 114, -21, -88, 68, -74, -61, 20, -24, 13, 57, 95, 116, 11, -36, 50, 90, 53, -68, -75, -8, 103, -36}, new byte[]{39, -79, 38, 21, 11, -5, -38, 110, -58, 47, 34, -42, -74, -14, 23, 100}), AbstractC2084.m4784(AbstractC3234.m6206(new byte[]{-64, -23, 22, -46, 11, -25, 27, 21, 19, -64, -28, -128, -30, 20, -94, -100, -48, 127, -4, -73, 56, -71, 75, -110, 25, 74, -90, 42, -7, 85, -94, -87, 53, 93, -82, 72, -18, -68, 61, -17, -87, -74, 96, 108, 116, 60, -41, -116}, new byte[]{90, -11, -29, -108, -116, 102, 70, -114, 7, -101, -56, -95, -66, -89, 112, 123})));
                AbstractC2084.m4784((String) objM4728);
                str = (String) objM4728;
            }
            objM888 = C3032.m5964constructorimpl(str);
        } catch (Throwable th) {
            objM888 = AbstractC0146.m888(th);
        }
        String str2 = m3836().name;
        if (C3032.m5969isFailureimpl(objM888)) {
            objM888 = str2;
        }
        f6299.getClass();
        return m3822((String) objM888);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public final Method m3840() {
        m3837();
        InterfaceC1524 interfaceC1524 = (InterfaceC1524) f6316.get(m3837());
        Method methodM3822 = null;
        Method method = interfaceC1524 != null ? (Method) interfaceC1524.invoke() : null;
        if (method != null) {
            return method;
        }
        C2708 c2708M3832 = m3832(this);
        if (c2708M3832 != null) {
            String str = (String) c2708M3832.getSecond();
            f6299.getClass();
            methodM3822 = m3822(str);
        }
        if (methodM3822 != null) {
            return methodM3822;
        }
        String strM3837 = m3837();
        AbstractC3234.m6206(new byte[]{12, 111, -65, 42, -121, -86, 116, 48, -103, -6, 99, -85, -75, -93, -6, -90, -57, 94, 43, 9, 38, -122, 83, 114, -122, 2, -118, -76, 87, -17, -113, -6}, new byte[]{-60, -17, 61, 37, 4, -76, 38, -110, -53, 75, 125, -106, -101, -21, 42, -113});
        return f6315.contains(strM3837) ? AbstractC2084.m4755(ContextWrapper.class, AbstractC3234.m6206(new byte[]{-92, -10, 127, 119, 37, -62, 33, 56, -37, -50, -14, -126, -125, 29, -118, 105, -5, -121, -6, 126, 18, 32, 11, 62, -56, 35, -88, 125, 118, -120, -87, 124, 79, -83, -35, 71, 66, -21, -94, -104, -89, 99, 88, -65, -73, 13, 113, -3}, new byte[]{-19, -45, -106, 41, -75, 89, -30, -120, 53, 64, 52, 79, -20, 115, 89, 105}), Context.class) : m3839();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛲ, reason: contains not printable characters */
    public final EnumC1674 m3841() {
        return (EnumC1674) f6301.m832(f6300[0]);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛳ, reason: contains not printable characters */
    public final XposedModule m3842() {
        return (XposedModule) f6303.m832(f6300[2]);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛶ, reason: contains not printable characters */
    public final C0726 m3843(String str) {
        String str2;
        Object objM2143;
        AbstractC3234.m6206(new byte[]{123, -76, 78, 3, -90, -122, 35, -127, -108, 78, 34, -27, -45, 14, -41, -101, -113, 15, -109, 29, 32, -21, 108, 71, 45, 6, 109, 73, 44, -22, -37, 106}, new byte[]{-53, 59, -38, -15, 9, 99, -29, 32, 30, 106, -65, 57, -79, 43, 71, 62});
        String strM3835 = m3835("ver.%s.%s.".concat(str));
        C0726 c0726M3826 = m3826();
        if (c0726M3826.m2149(strM3835)) {
            C0659 c0659M5836 = AbstractC2931.m5836(String.class);
            if (c0659M5836.equals(AbstractC2931.m5836(String.class))) {
                objM2143 = C0726.m2148(c0726M3826, strM3835);
            } else if (c0659M5836.equals(AbstractC2931.m5836(Boolean.TYPE))) {
                objM2143 = Boolean.valueOf(c0726M3826.m2150(strM3835, false));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Integer.TYPE))) {
                objM2143 = Integer.valueOf(C0726.m2146(c0726M3826, strM3835));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Double.TYPE))) {
                objM2143 = Double.valueOf(C0726.m2144(c0726M3826, strM3835));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Long.TYPE))) {
                objM2143 = Long.valueOf(C0726.m2147(c0726M3826, strM3835));
            } else if (c0659M5836.equals(AbstractC2931.m5836(Float.TYPE))) {
                objM2143 = Float.valueOf(C0726.m2145(c0726M3826, strM3835));
            } else {
                objM2143 = c0659M5836.equals(AbstractC2931.m5836(byte[].class)) ? C0726.m2143(c0726M3826, strM3835) : c0726M3826.m2153(strM3835, String.class);
            }
            if (objM2143 == null) {
                C2378.m5283(AbstractC3234.m6206(new byte[]{32, 34, -103, -69, -41, -62, -64, 65, -77, -27, -105, -123, 125, 83, 36, -54, -27, 115, -22, 90, -5, -16, 29, -96, -87, -72, -86, -75, -14, -92, -60, 49, 36, 47, -87, -121, -28, -40, 92, 1, 21, -19, -1, -117, -73, -30, 77, 19, -69, -33, 16, -28, -48, 40, -99, -26, 88, -67, -8, -35, -32, 35, 0, 28, 7, -27, 85, -44, -116, 12, 115, 75, 85, 113, -22, 17, -110, -74, 111, 26}, new byte[]{63, -3, -98, -110, -43, 80, -84, -34, 2, 48, 94, -49, 52, -89, -67, 50}));
                return null;
            }
            str2 = (String) objM2143;
        } else {
            f6299.getClass();
            C2870.f9901.getClass();
            String strConcat = "HV.".concat(C2870.m5709(13));
            c0726M3826.m2154(strM3835, strConcat);
            str2 = strConcat;
        }
        return new C0726(strM3835, str2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛸ, reason: contains not printable characters */
    public final void m3844(Context context) {
        String string;
        String str;
        int i;
        AbstractC3234.m6206(new byte[]{-119, -7, -55, -116, -53, -126, 75, -72, -93, -11, -53, -39, -46, 85, -72, 49, 117, -101, -47, -76, -77, 84, -69, 109, -125, 88, -23, 27, -18, -42, 49, 94}, new byte[]{96, -122, -106, 63, 30, 102, 121, 40, -61, 47, -59, 106, -107, 31, 101, 58});
        C0726.f3481 = context.getFilesDir().getAbsolutePath() + "/NewHookVip";
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        AbstractC3234.m6206(new byte[]{-19, 53, -102, 79, 47, -73, 83, 68, -92, 83, 12, 35, -20, -127, -78, 118, -62, -40, -36, -14, 106, 67, 94, 16, -63, 113, -71, 73, -106, 25, 127, 110, 117, 41, -6, 3, 72, 6, 31, -15, -42, -44, 70, -31, 107, 2, -76, -93}, new byte[]{-71, -127, 95, -72, 71, 0, -76, 99, 15, -99, 114, 90, 68, -111, -78, 122});
        applicationInfo.getClass();
        m3846(applicationInfo);
        ClassLoader classLoader = context.getClassLoader();
        AbstractC3234.m6206(new byte[]{52, -91, -1, -46, 23, 89, 68, 118, -12, -79, 123, 98, 67, -67, -108, 23, -88, -27, 101, -38, -59, 108, -9, -5, 56, -110, 52, 105, 63, 27, -112, 44, 47, 121, -35, 121, 53, -115, 107, 49, -63, 3, 96, 20, 13, -101, 27, -4}, new byte[]{-13, 86, -3, 19, -84, 58, -69, -116, 79, 86, -61, 25, 83, -76, -47, 18});
        classLoader.getClass();
        m3847(classLoader);
        String packageName = context.getPackageName();
        AbstractC3234.m6206(new byte[]{112, -80, 26, 106, -47, -128, -26, -79, -51, 37, 57, -12, -21, -16, -29, -79, -8, -7, -74, -22, 61, -28, 62, -27, 97, -5, -61, -81, 49, 36, 56, -122, -125, 0, -113, -114, -5, -2, -74, -112, -27, -73, -120, 16, 7, 0, -53, -83}, new byte[]{-53, 127, -1, 102, -42, -65, -75, 95, 84, -127, 14, -49, 29, 102, -21, -27});
        packageName.getClass();
        m3848(packageName);
        try {
            string = context.getString(context.getApplicationInfo().labelRes);
        } catch (Exception e) {
            e.printStackTrace();
            string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
        }
        InterfaceC2005[] interfaceC2005Arr = f6300;
        f6310.m833(interfaceC2005Arr[9], string);
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "";
        }
        AbstractC3234.m6206(new byte[]{-93, -59, -125, 96, -24, 0, 24, -92, -127, 123, 114, -58, -126, -16, 8, -101, 104, 104, 7, 62, -66, -74, 62, -13, 63, 85, -95, -50, 100, 74, 93, -93, 61, 40, -57, 84, -82, -12, -108, -31, 57, 51, -19, 99, 15, -18, 14, -124}, new byte[]{-93, 105, -77, 37, 69, -66, -99, -12, 35, 93, 58, -42, 122, 94, 0, -4});
        str.getClass();
        AbstractC3234.m6206(new byte[]{-51, -86, -43, 60, -96, 67, 105, -28, -28, -119, 85, 30, -122, 59, -3, -25, 87, 124, -103, 117, 96, 54, 119, 91, 18, -38, -63, 38, -124, 60, 111, -30}, new byte[]{106, 99, 68, 104, -99, -123, -78, -51, 17, -33, -22, -33, 13, -44, -42, 12});
        InterfaceC2005 interfaceC2005 = interfaceC2005Arr[10];
        C0102 c0102 = f6311;
        c0102.m833(interfaceC2005, str);
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused2) {
            i = -1;
        }
        f6312.m833(interfaceC2005Arr[11], Integer.valueOf(i));
        C2143 c2143 = C2143.f7556;
        c2143.f7562 = (String) c0102.m832(interfaceC2005Arr[10]);
        c2143.f7563 = m3838();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᤞ, reason: contains not printable characters */
    public final void m3845(Object obj) {
        AbstractC3234.m6206(new byte[]{-14, -28, -69, -81, -12, -124, 107, -3, 16, -84, -22, -112, -78, 104, -110, 107, -79, -8, 55, 30, 63, -61, 17, 97, -4, 32, 42, -83, -20, 31, -89, -35}, new byte[]{-32, -35, 44, -75, -125, -62, -24, -127, -44, -82, -122, -78, -81, -81, 37, 24});
        obj.getClass();
        if (obj instanceof XC_LoadPackage.LoadPackageParam) {
            XC_LoadPackage.LoadPackageParam loadPackageParam = (XC_LoadPackage.LoadPackageParam) obj;
            String str = loadPackageParam.packageName;
            AbstractC3234.m6206(new byte[]{-24, -20, -91, -109, -61, -10, -111, -30, 13, 63, 41, 115, -4, 2, -128, 94, 97, -24, 5, 72, -94, -76, 25, -86, 81, -14, 88, 111, -31, -82, 59, 108}, new byte[]{126, 3, -104, -84, 85, 53, 80, 101, 40, 65, 20, 25, 81, 123, -31, 60});
            str.getClass();
            m3848(str);
            ClassLoader classLoader = loadPackageParam.classLoader;
            AbstractC3234.m6206(new byte[]{29, -95, -45, -29, 125, -43, 15, -13, 85, 79, 105, 88, -7, -108, 106, 5, 38, -112, 38, -8, -24, -79, -92, 66, -24, 69, -20, -55, 112, -60, 97, -95}, new byte[]{85, -46, -70, 110, -98, -88, 85, -79, -62, -114, -13, 16, 121, 61, 62, 19});
            classLoader.getClass();
            m3847(classLoader);
            ApplicationInfo applicationInfo = loadPackageParam.appInfo;
            AbstractC3234.m6206(new byte[]{93, 121, -87, -75, 52, -102, -15, -85, -106, 122, 63, -4, 7, -53, -123, -18, 63, 20, -83, -41, 42, 86, 103, 83, 16, 45, -96, -85, -115, -101, 1, 78}, new byte[]{-36, -90, -59, -35, 43, 74, 17, -67, 10, 55, -18, 78, 82, 115, 65, 27});
            applicationInfo.getClass();
            m3846(applicationInfo);
            String str2 = loadPackageParam.processName;
            AbstractC3234.m6206(new byte[]{80, -37, 44, -6, -109, -115, -26, -117, 49, -120, -73, 98, -55, -123, 77, 80, -34, 0, 60, -81, 14, 43, -68, 82, 20, 77, 28, 14, -97, 101, -87, -73}, new byte[]{-98, -82, 63, 4, -1, 24, -113, 10, 60, -29, -123, -101, -24, 17, 93, -112});
            str2.getClass();
            m3849(str2);
        }
        if (obj instanceof XposedModuleInterface.PackageReadyParam) {
            XposedModuleInterface.PackageReadyParam packageReadyParam = (XposedModuleInterface.PackageReadyParam) obj;
            String packageName = packageReadyParam.getPackageName();
            AbstractC3234.m6206(new byte[]{-9, -87, -116, 42, 86, 79, 41, 69, -42, -121, -69, 34, -89, 34, -74, 22, 4, 30, 82, 52, 1, 68, 21, -40, -50, -36, 25, -71, -35, -126, 37, 43, 15, 21, -47, 54, 103, 91, 16, -71, -7, -50, 92, 67, -97, 5, -18, -126}, new byte[]{-121, -111, -38, -102, -73, 57, -99, 19, 79, 76, 109, -63, -87, 2, 39, -117});
            packageName.getClass();
            m3848(packageName);
            ClassLoader classLoader2 = packageReadyParam.getClassLoader();
            AbstractC3234.m6206(new byte[]{2, -36, -128, 56, 95, 85, 30, 25, -15, 64, 70, -85, 119, -112, -6, 1, -8, -9, 95, 93, 45, -68, 64, -69, 44, -109, -86, -66, 80, 26, -63, 77, 39, 110, -17, 58, -36, -82, -70, -43, 80, -46, -76, -31, 25, -100, -59, 47}, new byte[]{40, -45, 18, -68, 124, -85, -128, -71, 117, -12, 47, -113, -52, 91, 28, 114});
            classLoader2.getClass();
            m3847(classLoader2);
            ApplicationInfo applicationInfo2 = packageReadyParam.getApplicationInfo();
            AbstractC3234.m6206(new byte[]{-99, -128, 108, -89, 60, 31, -20, 71, 95, -35, -39, -36, 74, 46, 108, 95, 41, -33, -118, 55, 70, -103, 66, -103, 91, -50, 28, 95, -25, -101, -9, 67, -122, -54, -13, 80, 24, 34, 0, -113, 11, 106, -5, -106, 97, -101, 122, 113}, new byte[]{46, -49, 59, 7, -40, 80, 96, 122, 4, 96, 116, 25, 92, -30, -70, 68});
            applicationInfo2.getClass();
            m3846(applicationInfo2);
        }
        C0966 c0966 = C0966.f4409;
        AtomicReference atomicReference = AbstractC1034.f4437;
        while (!atomicReference.compareAndSet(null, c0966)) {
            if (atomicReference.get() != null) {
                C2479.m5392("DexKitCacheBridge.init(cache) can only be called once");
                return;
            }
        }
        m3833();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲀ, reason: contains not printable characters */
    public final void m3846(ApplicationInfo applicationInfo) {
        AbstractC3234.m6206(new byte[]{-71, -63, -57, 73, 83, 17, -70, -119, 43, 21, -60, -64, -19, -24, -9, 45, 102, 97, 76, 100, 8, 118, -83, -55, 100, 84, 106, 84, -101, 112, -59, -29}, new byte[]{-76, -65, -97, 92, 57, -13, -113, 30, 97, 11, 121, 124, 45, -119, 23, -111});
        f6306.m833(f6300[5], applicationInfo);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲁ, reason: contains not printable characters */
    public final void m3847(ClassLoader classLoader) {
        AbstractC3234.m6206(new byte[]{-14, -11, -12, -19, 46, -40, 85, -43, -74, -10, 94, -70, -114, -65, -107, -43, 43, -71, -111, -98, -73, -92, -30, -111, 29, 84, 36, 103, 3, -92, -29, -79}, new byte[]{-10, -20, -6, -57, -110, 81, 67, 63, 62, -57, -31, -21, -111, 25, -31, -72});
        f6307.m833(f6300[6], classLoader);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲇ, reason: contains not printable characters */
    public final void m3848(String str) {
        AbstractC3234.m6206(new byte[]{-91, -23, 23, -86, -2, -118, -126, 114, -27, 14, 127, 74, 47, -12, -88, 70, 88, -56, -96, 10, 16, -42, 101, -53, -117, 97, 20, 84, 79, 90, -109, 103}, new byte[]{-61, -75, -123, -86, -39, -14, -64, 25, -123, 93, 103, -63, 16, 109, 96, 45});
        f6308.m833(f6300[7], str);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲈ, reason: contains not printable characters */
    public final void m3849(String str) {
        AbstractC3234.m6206(new byte[]{-70, -90, 25, -22, -113, 93, -55, -96, 50, -59, -43, 28, 85, 113, -56, 12, 64, 22, -14, 70, 29, -105, 58, 37, -27, -95, 117, -56, -99, 67, -127, 126}, new byte[]{116, 110, -44, 27, 100, 35, 114, 10, -22, -34, 58, -78, 86, 96, 104, 62});
        f6309.m833(f6300[8], str);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛱ, reason: contains not printable characters */
    public final void m3850(Context context) {
        AbstractC3234.m6206(new byte[]{-89, -8, 21, -11, 11, -98, 98, 94, -28, -95, -39, -116, -83, -6, 127, -55, 117, -54, -16, 13, 54, -9, -106, -14, 23, 16, -87, 93, -58, 75, 3, -10}, new byte[]{61, 70, -121, 94, 65, 4, 61, 10, 81, 56, -100, -13, 5, 103, -82, -119});
        f6305.m833(f6300[4], context);
        m3844(context);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛲ, reason: contains not printable characters */
    public final void m3851(Context context) {
        AbstractC3234.m6206(new byte[]{-1, 37, -16, -93, 42, -128, 48, 40, 17, -95, 4, -66, 107, -52, -88, 41, 114, -5, 36, 3, 127, 1, -82, 10, 78, 5, -94, 112, 8, 41, -27, -84}, new byte[]{124, 43, -105, -2, -86, -78, -62, -110, 82, 0, 79, 97, -110, 19, -66, -82});
        f6304.m833(f6300[3], context);
        m3844(context);
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(C2390.m5290(), 128);
        Context contextCreatePackageContext = null;
        if (packageArchiveInfo != null) {
            try {
                contextCreatePackageContext = context.createPackageContext(packageArchiveInfo.packageName, 3);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        C2390.f8233.m833(C2390.f8231[1], contextCreatePackageContext);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛳ, reason: contains not printable characters */
    public final void m3852(EnumC1674 enumC1674) {
        AbstractC3234.m6206(new byte[]{-104, -61, -47, 28, 87, 41, -104, -39, 65, 123, 74, -117, -63, -43, -25, -91, 26, 6, -106, 64, 122, 59, 124, -62, -119, -4, -75, 10, 67, 50, -44, 30}, new byte[]{77, 127, -115, 118, -53, -47, -43, -84, 67, -67, 55, -14, 75, 79, 44, -119});
        enumC1674.getClass();
        f6301.m833(f6300[0], enumC1674);
    }
}
