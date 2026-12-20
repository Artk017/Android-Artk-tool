package top.hookvip.pro.core;

import java.util.ArrayList;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.luckypray.dexkit.DexKitBridge;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᛵᲁᛶ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public final class C0972 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public static final /* synthetic */ int f4418 = 0;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public final EnumC0973 f4419;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public final ClassLoader f4420;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public final String f4421;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public final C3276 f4422;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public DexKitBridge f4423;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ, reason: contains not printable characters */
    public Timer f4424;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public final long f4425;

    static {
        if (new AtomicBoolean().getAndSet(true)) {
            return;
        }
        System.loadLibrary(AbstractC3234.m6206(new byte[]{-95, -57, 56, -122, -62, -102, 41, 67, -35, 79, -70, 105, 27, -33, 56, -96, -13, 53, 57, -32, 15, -110, 76, -12, 73, 127, -17, -29, -97, 90, 94, -86}, new byte[]{117, -75, 12, -100, 73, 117, 100, 113, -5, 59, -33, -126, 46, 47, 4, 52}));
    }

    public C0972(ClassLoader classLoader, EnumC0973 enumC0973) {
        AbstractC3234.m6206(new byte[]{11, -9, -114, -103, 0, -96, 109, 69, -8, 36, -8, 55, -82, -93, -20, -65, 111, -21, 110, -54, -105, -31, 51, -22, -106, -29, 64, -23, -67, 104, 82, 121}, new byte[]{18, -32, -61, -32, -22, -4, 88, -53, 5, -11, 61, 89, -82, -29, 58, 120});
        AbstractC3234.m6206(new byte[]{83, -71, -40, 105, -80, 16, -117, 122, -85, 29, 77, -76, 42, 79, -68, 30, 76, -9, 34, 116, 80, -62, 29, -87, -28, 2, 115, -52, -113, -109, 123, -79}, new byte[]{0, -115, 18, -55, 110, -66, -44, -85, 27, 74, 44, 112, -25, -41, -114, 90});
        enumC0973.getClass();
        this.f4422 = AbstractC1583.m3709(new C2027(21));
        this.f4425 = 30000L;
        this.f4420 = classLoader;
        this.f4419 = enumC0973;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static C0726 m2647() {
        return C1678.f6299.m3843(AbstractC3234.m6206(new byte[]{56, -69, 58, 10, 89, -88, 54, 108, 79, -79, -106, -1, -8, -103, 95, 112, 70, -56, 78, 125, -44, -103, 79, -71, 127, -100, 56, 79, -96, 33, 91, -113}, new byte[]{-108, 98, -125, -35, 127, 67, -102, 22, -58, 78, -7, 90, 87, 74, 8, 70}));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public final C0646 m2648() {
        C3276 c3276 = C1047.f4465;
        AbstractC3234.m6206(new byte[]{-77, -87, -112, -61, 28, -118, 28, -104, -122, 97, -50, 16, 94, 80, 115, -57, -76, 125, -34, -4, 5, 29, -20, 15, 100, -77, 117, 76, -30, -1, 63, 54}, new byte[]{-4, 10, -2, -82, 114, 113, -124, 14, 42, 50, -86, 15, -110, -120, -93, 62});
        AbstractC3234.m6206(new byte[]{106, -81, 83, 0, -66, 101, 102, -120, 112, -32, 114, -4, -70, 57, 9, -51, -58, -38, -63, 36, -36, 67, 83, 45, 27, -7, 81, 24, -72, 44, -125, 64}, new byte[]{83, 29, -41, -16, 79, -36, -58, -27, -54, 95, 21, -42, 84, -22, -61, 16});
        C0646 c0646 = new C0646();
        c0646.f3255 = this;
        c0646.f3256 = new ArrayList();
        c0646.f3257 = AbstractC1583.m3709(new C0546(3, c0646));
        c0646.f3258 = (C0726) this.f4422.getValue();
        return c0646;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public final C0646 m2649(InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{-104, 18, -61, 53, 96, -99, 111, 42, -124, -44, 23, -120, -91, -34, 92, 107, 64, 56, 109, 77, 112, 18, 3, 51, -116, -37, -49, -58, -122, -11, -85, -73}, new byte[]{77, -89, -114, -13, 17, 32, 6, -106, 70, -123, -91, 28, -47, -15, -6, 58});
        C0646 c0646M2648 = m2648();
        AbstractC3234.m6206(new byte[]{-116, -3, -76, -42, 93, 28, -72, -62, 47, -24, 14, 68, 103, 88, -123, -95, 86, 122, 74, -21, 79, 78, -88, -83, -123, 8, 26, -51, 9, -16, -94, 13}, new byte[]{-16, -10, -5, -59, -33, 116, -16, 107, 25, -69, 95, 108, -21, -36, -128, 30});
        ArrayList arrayList = (ArrayList) c0646M2648.f3256;
        if (!arrayList.isEmpty() && !(AbstractC0683.m2096(arrayList) instanceof C1431)) {
            throw new RuntimeException("DexkitCache can not add ClassFinder after ".concat(AbstractC0683.m2096(arrayList) instanceof C1433 ? AbstractC3234.m6206(new byte[]{86, -121, -115, 78, -97, -46, -87, 67, -72, -72, -104, -108, 72, -78, 99, 73, 66, 48, 0, 42, -78, -118, -37, -51, -87, -32, 11, 26, 1, 51, -106, 95}, new byte[]{118, 95, 25, 48, 17, 49, 80, -23, 43, 90, -120, -5, 119, 65, -108, 63}) : AbstractC3234.m6206(new byte[]{-39, 127, -100, 3, 7, -98, -31, -59, 91, -69, 91, -120, 80, -71, 49, 58, -74, 47, 99, 96, 122, -121, -45, -44, -31, -122, 62, -89, 94, -66, -42, 10}, new byte[]{-114, 19, -7, -36, 121, -118, -47, -86, 35, 103, 5, -10, -68, 24, 80, 76})));
        }
        C1431 c1431 = new C1431();
        interfaceC1535.invoke(c1431);
        arrayList.add(c1431);
        return c0646M2648;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public final C0646 m2650(InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{43, -10, -38, -120, -15, 87, 75, -23, -92, 52, -18, 64, -100, 78, 9, -34, 88, 37, 89, -88, -1, -71, 126, 69, 47, -27, -39, 126, 98, -109, -16, -14}, new byte[]{-95, -81, -66, 96, 44, -98, -6, -70, 7, -37, -22, 49, -115, 44, -87, 99});
        C0646 c0646M2648 = m2648();
        c0646M2648.m2024(interfaceC1535);
        return c0646M2648;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public final DexKitBridge m2651() {
        long j = this.f4425;
        if (j > 0) {
            Timer timer = this.f4424;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            this.f4424 = timer2;
            timer2.schedule(new C0971(this), j);
        }
        DexKitBridge dexKitBridge = this.f4423;
        if (dexKitBridge != null) {
            return dexKitBridge;
        }
        int i = AbstractC0970.f4416[this.f4419.ordinal()];
        if (i == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = this.f4421;
            if (str == null) {
                AbstractC1821.m4131(AbstractC3234.m6206(new byte[]{-24, -121, 34, 120, -9, -107, 77, -6, -76, 16, 92, -110, -61, -126, -124, 28, 73, 127, 66, -122, -65, 57, -36, -6, -1, 12, 81, -28, -47, -45, 24, -106}, new byte[]{37, 10, 56, -77, -107, 113, 127, 94, 113, 78, -116, 59, 95, 99, 88, -76}));
                throw null;
            }
            this.f4423 = new DexKitBridge(str);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AbstractC1583.m3698(AbstractC3234.m6206(new byte[]{-39, -52, 23, 27, -61, 82, -116, -124, -125, 15, 80, 89, -124, 127, -15, 16, 81, -106, -68, 0, 60, 116, -71, 63, -67, 2, -45, -59, -9, 86, -68, -3}, new byte[]{-46, -84, 64, -79, 112, -12, 32, -87, 82, 9, 78, 29, 81, -116, -107, -34}), "通过ApkPath构建bridge(" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms)");
            return this.f4423;
        }
        if (i != 2) {
            throw new C2457();
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        ClassLoader classLoader = this.f4420;
        if (classLoader == null) {
            AbstractC1821.m4131(AbstractC3234.m6206(new byte[]{14, -18, -41, -15, -63, 72, 70, -88, 124, 39, -49, -92, 3, 82, 20, -56, 14, 122, 104, 127, -68, -66, -65, -25, 12, -105, 72, 60, -113, 53, -128, 125}, new byte[]{71, 41, -84, -10, 33, -128, 81, -125, 106, 114, 39, -46, 84, -79, -68, 84}));
            throw null;
        }
        try {
            if (!Class.forName("dalvik.system.BaseDexClassLoader").isInstance(classLoader)) {
                C2479.m5392("classLoader must be a BaseDexClassLoader (e.g. PathClassLoader/DexClassLoader)");
                return null;
            }
            this.f4423 = new DexKitBridge(classLoader);
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            AbstractC1583.m3698(AbstractC3234.m6206(new byte[]{20, 103, -106, 53, -99, -41, 112, -11, -37, 35, 58, -31, 11, -23, 12, 50, 30, -91, 36, -70, -69, 97, 102, 14, 73, 20, 3, 80, 62, -55, -21, 94}, new byte[]{34, -110, -72, -1, -29, 103, -115, 3, -30, 38, 29, 95, 89, -86, 20, 118}), "通过Classloader构建bridge(" + (jCurrentTimeMillis4 - jCurrentTimeMillis3) + "ms)");
            return this.f4423;
        } catch (ClassNotFoundException unused) {
            C2479.m5392("This method requires Android runtime");
            return null;
        }
    }

    public C0972(String str, EnumC0973 enumC0973) {
        AbstractC3234.m6206(new byte[]{33, 92, 10, 37, -51, -122, 58, 55, 42, 59, -39, 73, 68, 95, -64, 42, 99, -62, 68, 80, -71, -12, -72, -100, -80, 125, 100, -118, 100, 105, 71, -50}, new byte[]{-86, 53, -98, 57, 99, 53, -104, -38, -3, -60, -4, 31, -8, 110, -20, -18});
        AbstractC3234.m6206(new byte[]{3, -37, 114, -83, 58, 107, 8, 16, -25, 119, -53, 53, 30, -52, 7, 43, 36, -69, -51, 83, -11, 107, -122, 78, -87, 28, -106, 56, -57, -5, -10, 25}, new byte[]{-18, 37, -113, 58, 91, 38, -102, -83, -26, -74, 112, -21, 114, 15, -84, -69});
        enumC0973.getClass();
        this.f4422 = AbstractC1583.m3709(new C2027(21));
        this.f4425 = 30000L;
        this.f4421 = str;
        this.f4419 = enumC0973;
    }
}
