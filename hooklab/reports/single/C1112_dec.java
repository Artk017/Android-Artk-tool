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
        return AbstractC3234."适配版本：全版本通杀";
    }

    @Override // top.hookvip.pro.core.AbstractC0387
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ */
    public final String mo667() {
        return AbstractC3234."解锁会员/去广告";
    }

    @Override // top.hookvip.pro.core.AbstractC0387
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲇ */
    public String mo668() {
        return AbstractC3234."com.dragon.read";
    }

    @Override // top.hookvip.pro.core.AbstractC0387
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ */
    public String mo669() {
        return AbstractC3234."番茄免费小说";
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
            Constructor<?>[] constructors = AbstractC2084.m4784(AbstractC3234."com.dragon.read.user.model.VipInfoModel").getConstructors();
            AbstractC3234."getConstructors(...)";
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
                            XposedBridge.class.getDeclaredMethod(AbstractC3234."deoptimizeMethod", Member.class).invoke(null, method2);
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
