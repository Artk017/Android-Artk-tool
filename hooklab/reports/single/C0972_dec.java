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
        System.loadLibrary(AbstractC3234."dexkit");
    }

    public C0972(ClassLoader classLoader, EnumC0973 enumC0973) {
        AbstractC3234."classLoader";
        AbstractC3234."loadType";
        enumC0973.getClass();
        this.f4422 = AbstractC1583.m3709(new C2027(21));
        this.f4425 = 30000L;
        this.f4420 = classLoader;
        this.f4419 = enumC0973;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static C0726 m2647() {
        return C1678.f6299.m3843(AbstractC3234."config");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public final C0646 m2648() {
        C3276 c3276 = C1047.f4465;
        AbstractC3234."dexFinder";
        AbstractC3234."dexFinder";
        C0646 c0646 = new C0646();
        c0646.f3255 = this;
        c0646.f3256 = new ArrayList();
        c0646.f3257 = AbstractC1583.m3709(new C0546(3, c0646));
        c0646.f3258 = (C0726) this.f4422.getValue();
        return c0646;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public final C0646 m2649(InterfaceC1535 interfaceC1535) {
        AbstractC3234."finder";
        C0646 c0646M2648 = m2648();
        AbstractC3234."finder";
        ArrayList arrayList = (ArrayList) c0646M2648.f3256;
        if (!arrayList.isEmpty() && !(AbstractC0683.m2096(arrayList) instanceof C1431)) {
            throw new RuntimeException("DexkitCache can not add ClassFinder after ".concat(AbstractC0683.m2096(arrayList) instanceof C1433 ? AbstractC3234."MethodFinder" : AbstractC3234."FieldFinder"));
        }
        C1431 c1431 = new C1431();
        interfaceC1535.invoke(c1431);
        arrayList.add(c1431);
        return c0646M2648;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public final C0646 m2650(InterfaceC1535 interfaceC1535) {
        AbstractC3234."finder";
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
                AbstractC1821.m4131(AbstractC3234."apkPath");
                throw null;
            }
            this.f4423 = new DexKitBridge(str);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AbstractC1583.m3698(AbstractC3234."DexFinder", "通过ApkPath构建bridge(" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms)");
            return this.f4423;
        }
        if (i != 2) {
            throw new C2457();
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        ClassLoader classLoader = this.f4420;
        if (classLoader == null) {
            AbstractC1821.m4131(AbstractC3234."classLoader");
            throw null;
        }
        try {
            if (!Class.forName("dalvik.system.BaseDexClassLoader").isInstance(classLoader)) {
                C2479.m5392("classLoader must be a BaseDexClassLoader (e.g. PathClassLoader/DexClassLoader)");
                return null;
            }
            this.f4423 = new DexKitBridge(classLoader);
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            AbstractC1583.m3698(AbstractC3234."DexFinder", "通过Classloader构建bridge(" + (jCurrentTimeMillis4 - jCurrentTimeMillis3) + "ms)");
            return this.f4423;
        } catch (ClassNotFoundException unused) {
            C2479.m5392("This method requires Android runtime");
            return null;
        }
    }

    public C0972(String str, EnumC0973 enumC0973) {
        AbstractC3234."apkPath";
        AbstractC3234."loadType";
        enumC0973.getClass();
        this.f4422 = AbstractC1583.m3709(new C2027(21));
        this.f4425 = 30000L;
        this.f4421 = str;
        this.f4419 = enumC0973;
    }
}
