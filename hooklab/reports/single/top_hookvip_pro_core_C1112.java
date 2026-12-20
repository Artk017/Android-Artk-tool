package top.hookvip.pro.core;

import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᛶᛸᛶ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public class C1112 extends AbstractC0830 {
    @Override // top.hookvip.pro.core.AbstractC0387
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ */
    public final String mo666() {
        return AbstractC3234.m6206(new byte[]{3, 65, 83, -107, -47, -3, 23, 91, 109, -101, 84, -3, 114, -67, -91, -28, -27, -25, 51, -33, 62, -41, 37, -116, 17, -1, -22, -109, 118, -10, -112, -126, -71, 60, 108, -42, 77, -41, 82, -93, 65, 117, -8, 78, -61, 34, 22, -121}, new byte[]{-22, -34, 81, 3, 41, 47, 54, -117, 13, 24, -45, 94, -65, -109, -108, 49});
    }

    @Override // top.hookvip.pro.core.AbstractC0387
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ */
    public final String mo667() {
        return AbstractC3234.m6206(new byte[]{117, 43, 68, 29, -92, 99, -122, -119, 123, 33, -97, 32, -15, 89, 49, 19, -115, 3, 118, 68, -25, 92, 77, 15, -46, -62, -14, -107, 73, 19, 99, -23, -24, 21, 16, -16, -30, -78, -46, -85, -9, -14, 76, 75, 35, -89, -92, -49}, new byte[]{-41, -98, -117, 79, 73, -58, -68, 61, 70, -48, -65, 92, 6, -116, -126, 101});
    }

    @Override // top.hookvip.pro.core.AbstractC0387
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲇ */
    public String mo668() {
        return AbstractC3234.m6206(new byte[]{-2, -76, -100, -68, -53, 125, 43, 122, 31, -27, 88, -40, -35, 33, -84, 108, 55, 24, 103, 41, -111, -50, -6, 10, -95, -11, -24, 22, -99, -51, -64, -44}, new byte[]{10, -92, 102, -107, 76, 101, 41, -14, 32, -45, -87, -30, 77, -79, 36, 19});
    }

    @Override // top.hookvip.pro.core.AbstractC0387
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ */
    public String mo669() {
        return AbstractC3234.m6206(new byte[]{-6, 15, 33, 20, -2, 24, 67, -12, 118, 114, -81, -17, -3, -94, -84, 121, 37, -91, -74, 100, 104, 76, 62, 52, -68, 68, 115, -39, -82, 23, -16, -73, 107, -95, -104, 35, -41, 72, 21, -75, 101, -63, -48, 39, 60, -10, -27, 114}, new byte[]{90, -84, -105, -100, 100, -37, 127, -12, 108, -24, -16, 88, 37, -113, -30, -117});
    }

    @Override // top.hookvip.pro.core.AbstractC0830
    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛵ */
    public final void mo670() {
        if (C1678.m3834()) {
            int i = C0972.f4418;
            C0972 c0972M3723 = AbstractC1584.m3723(C1678.m3823());
            Iterator it = c0972M3723.m2650(new C0855(9)).m2022(Method.class).iterator();
            int i2 = 0;
            boolean z = false;
            Object obj = null;
            while (true) {
                if (!it.hasNext()) {
                    if (z) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    Object next = it.next();
                    if (!Modifier.isAbstract(((Method) next).getModifiers())) {
                        if (!z) {
                            obj = next;
                            z = true;
                        }
                    }
                }
                obj = null;
                break;
            }
            Method method = (Method) obj;
            if (method != null) {
                AbstractC2084.m4770(method, Boolean.FALSE);
            }
            Constructor<?>[] constructors = AbstractC2084.m4784(AbstractC3234.m6206(new byte[]{13, 116, -102, -25, -98, -112, -47, 100, -92, 54, -11, 126, -75, 92, 40, -122, 88, -38, -119, 42, 66, -29, 21, -94, 50, 6, 127, -122, 28, 102, -122, 68, 102, 20, -6, 16, 98, -74, 108, -84, 5, 123, 23, -2, -70, -126, 12, -73, -70, 118, 121, -28, -24, -54, 1, -103, -108, 46, 78, 75, 23, 7, -39, -49}, new byte[]{17, -65, -45, 19, 53, 118, -79, 97, 109, 56, -7, 21, -52, 122, 79, -12})).getConstructors();
            AbstractC3234.m6206(new byte[]{88, -105, 8, 69, -128, 12, 71, -67, -57, 64, -85, -21, -57, -121, 89, -56, 101, 43, -69, -58, 59, -106, 21, 61, 127, 110, 127, -26, -98, 38, 51, -9, -71, -14, 117, 127, -113, 95, -116, -51, -92, -76, -114, -101, 103, -5, 93, 57}, new byte[]{19, 42, -13, -12, -114, 39, -23, -9, -89, 46, -60, 22, 34, 34, -20, -31});
            constructors.getClass();
            for (Constructor<?> constructor : constructors) {
                constructor.getClass();
                for (Method method2 : c0972M3723.m2650(new C1111(constructor, i2)).m2022(Method.class)) {
                    String str = AbstractC1758.f6596;
                    int[] iArr = AbstractC1756.f6594;
                    C1678 c1678 = C1678.f6299;
                    int i3 = iArr[c1678.m3841().ordinal()];
                    if (i3 == 1) {
                        try {
                            XposedBridge.class.getDeclaredMethod(AbstractC3234.m6206(new byte[]{58, 51, -115, -5, -22, -10, -7, 9, 56, 77, -43, 51, 113, 17, -20, -6, -37, -66, -74, 96, -48, -83, 83, -90, 11, -11, -58, -94, 116, -112, 44, -78, -113, 91, -128, -5, -70, 117, -58, 13, 76, 97, 42, 25, -126, 68, -31, 12}, new byte[]{112, 59, 17, 52, 58, -35, -128, 1, -59, -49, 88, -88, -19, -78, -24, 23}), Member.class).invoke(null, method2);
                        } catch (Throwable th) {
                            C1199.m2954(th);
                            return;
                        }
                    } else if (i3 == 2 && method2 != null) {
                        c1678.m3842().deoptimize(method2);
                    }
                }
                AbstractC2084.m4741(constructor, 50, new C0609(22));
            }
            AbstractC2084.m4741((Member) AbstractC0683.m2098(c0972M3723.m2650(new C0855(8)).m2022(Method.class)), 50, new C0609(23));
            List listM2022 = c0972M3723.m2650(new C0855(12)).m2022(Method.class);
            listM2022.getClass();
            Method method3 = (Method) (listM2022.size() == 1 ? listM2022.get(0) : null);
            if (method3 != null) {
                AbstractC2084.m4741(method3, 50, new C0609(24));
            }
        }
    }
}
