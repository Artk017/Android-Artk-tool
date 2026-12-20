package top.hookvip.pro;

import android.content.Context;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.IXposedHookZygoteInit;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import top.hookvip.pro.core.AbstractC0344;
import top.hookvip.pro.core.AbstractC0387;
import top.hookvip.pro.core.AbstractC0830;
import top.hookvip.pro.core.AbstractC0882;
import top.hookvip.pro.core.AbstractC0957;
import top.hookvip.pro.core.AbstractC1583;
import top.hookvip.pro.core.AbstractC1758;
import top.hookvip.pro.core.AbstractC1821;
import top.hookvip.pro.core.AbstractC3134;
import top.hookvip.pro.core.AbstractC3234;
import top.hookvip.pro.core.AbstractC3683;
import top.hookvip.pro.core.C0828;
import top.hookvip.pro.core.C1678;
import top.hookvip.pro.core.C2143;
import top.hookvip.pro.core.C2390;
import top.hookvip.pro.core.EnumC1674;

/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public final class InjectAPI89 extends XC_MethodHook implements IXposedHookLoadPackage, IXposedHookZygoteInit, Consumer<AbstractC0387> {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public static final AtomicBoolean f1283 = new AtomicBoolean();

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤞ, reason: contains not printable characters */
    public static final AtomicBoolean f1284 = new AtomicBoolean();

    @Override // java.util.function.Consumer
    public final void accept(AbstractC0387 abstractC0387) {
        AbstractC0387 abstractC0388 = abstractC0387;
        AbstractC3234.m6206(new byte[]{-9, 14, -96, 68, 49, -112, -4, 61, -23, 97, 40, -86, 122, -98, -72, 102, 12, 113, 57, 88, 24, -103, -90, 109, -41, 53, 79, -39, -95, -94, 120, 54}, new byte[]{-19, -29, 3, -67, -41, -26, 116, 26, 29, 18, 92, -50, 22, 118, -79, 63});
        abstractC0388.getClass();
        EnumC1674[] enumC1674ArrMo1466 = abstractC0388.mo1466();
        AbstractC3234.m6206(new byte[]{-10, -3, -127, -109, -66, -65, 45, 98, 117, -6, -105, -106, -104, 29, -98, -100, 112, -111, 20, 40, -100, 7, -3, -62, -37, -92, 91, -48, 113, -110, -46, -51, 25, 19, 98, 18, -10, -8, -72, -96, 67, 22, -12, 15, -127, 15, 66, -117}, new byte[]{-115, 15, -91, 77, 39, 118, 61, -66, 25, -61, -128, -124, 11, 59, 17, -82});
        if (AbstractC0344.m1329(enumC1674ArrMo1466, C1678.f6299.m3841()) && abstractC0388.mo1467() == 500 && abstractC0388.mo1469()) {
            if (!AbstractC1821.m4109(abstractC0388.mo668(), C1678.m3831())) {
                C1678.m3828();
                if (!abstractC0388.mo1470()) {
                    return;
                }
            }
            C2143.f7556.f7564.add((AbstractC0830) abstractC0388);
        }
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        AbstractC3234.m6206(new byte[]{78, 71, 117, -33, -87, 97, -71, 14, 49, -81, 82, -121, -120, 124, -98, -71, -64, 77, 41, 75, -42, 34, -41, 122, 67, -47, -20, -116, 114, -120, -18, 14}, new byte[]{83, -89, 1, -125, -43, -39, 7, -1, 8, 124, -99, -57, -16, -105, -96, 14});
        methodHookParam.getClass();
        super.afterHookedMethod(methodHookParam);
        if (f1284.getAndSet(true)) {
            return;
        }
        Object obj = methodHookParam.thisObject;
        if (obj != null && (obj instanceof Context)) {
            Member member = methodHookParam.method;
            C1678 c1678 = C1678.f6299;
            if (AbstractC1821.m4109(member, c1678.m3839())) {
                c1678.m3851((Context) obj);
            } else {
                c1678.m3850((Context) obj);
            }
        }
        if (AbstractC0957.m2615(C2390.m5290(), true) != 1060815648) {
            AbstractC3683.m6770(false);
            return;
        }
        AbstractC0882.m2487().parallelStream().forEach(this);
        if (C1678.m3834()) {
            AbstractC1583.m3698(AbstractC3234.m6206(new byte[]{1, 19, -50, 108, 75, -124, 89, 27, -35, -107, -92, -113, 56, 103, 66, -121, 2, -24, -79, 53, -20, -42, 10, 11, -64, 21, -91, 20, 94, -81, -10, -116}, new byte[]{63, 70, -22, 100, -60, 87, -119, -15, 90, -18, -86, -53, 81, -124, 24, 95}), C2390.m5289());
        }
        C2143.f7556.getClass();
        C2143.m4906();
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        AbstractC3234.m6206(new byte[]{42, -82, 48, 7, -102, 81, 108, -116, -65, -6, 97, -67, -38, 81, 1, 107, -86, -109, 71, -107, 5, 24, -33, -127, 15, 115, 73, -84, -11, 109, 112, -24}, new byte[]{-1, 98, -47, 84, -34, 106, -127, -13, -3, 0, -53, 85, -23, -21, 9, 8});
        methodHookParam.getClass();
        super.beforeHookedMethod(methodHookParam);
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        AbstractC3234.m6206(new byte[]{-79, -5, 120, 64, 10, -75, -100, 86, -59, 80, -59, -99, -122, -37, 85, 113, -63, -53, -50, 74, 74, -12, -55, -50, -71, 44, -110, -123, -62, 1, -16, -44, 2, 113, 9, 55, 125, -92, 114, -47, 93, 66, 13, 13, 55, -59, -54, -92}, new byte[]{-93, -87, -62, 2, 14, 19, 94, -19, -122, 77, 68, -74, -71, -93, 4, -65});
        loadPackageParam.getClass();
        if (!loadPackageParam.isFirstApplication || AbstractC3134.m6070(loadPackageParam.packageName) || f1283.getAndSet(true)) {
            return;
        }
        C1678 c1678 = C1678.f6299;
        c1678.m3845(loadPackageParam);
        Method methodM3840 = c1678.m3840();
        C2143.f7556.f7559 = methodM3840;
        AbstractC1758.m4029(methodM3840, this);
        if (c1678.m3840().equals(c1678.m3839())) {
            return;
        }
        AbstractC3683.m6759(c1678.m3839(), new C0828(26, this));
    }

    public void initZygote(IXposedHookZygoteInit.StartupParam startupParam) throws Throwable {
        AbstractC3234.m6206(new byte[]{-13, 112, 54, -79, -35, 25, 17, -41, 118, -56, 89, -120, -15, -116, 10, 86, -38, -34, 17, 8, 10, -102, -36, -27, -47, -106, 41, -121, -91, 90, 72, 122}, new byte[]{-85, 120, -112, -97, 12, 91, 88, 51, 98, -91, 48, 22, -28, -9, -88, -18});
        startupParam.getClass();
        AbstractC3683.m6770(true);
        C1678.f6299.m3852(EnumC1674.API89);
        String str = startupParam.modulePath;
        AbstractC3234.m6206(new byte[]{90, 56, -91, 119, -109, -125, -105, 69, 61, 59, -102, 47, 47, 108, -66, 121, -2, 54, 8, -49, 20, -69, 45, -119, 60, -122, -108, 11, 2, 45, 125, -106}, new byte[]{66, 5, 36, -16, 110, 70, 11, 123, -89, -103, 25, -47, 104, 96, 47, -83});
        str.getClass();
        C2390.m5291(str);
    }
}
