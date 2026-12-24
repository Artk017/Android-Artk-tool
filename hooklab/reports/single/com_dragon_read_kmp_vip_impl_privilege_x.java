package com.dragon.read.kmp.vip.impl.privilege;

import com.bytedance.covode.number.Covode;
import com.bytedance.kmp.spi.KmpServiceManager;
import com.dragon.read.component.biz.api.NsVipApi;
import com.dragon.read.component.biz.api.kmp.vip.IKmpPrivilegeManager;
import com.dragon.read.kmp.service.v0;
import com.dragon.read.rpc.model.VipCommonSubType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpeV2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f305743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy<v> f305744b;

    public static final class a {
        static {
            Covode.recordClassIndex(645777);
        }
    }

    static {
        Covode.recordClassIndex(645776);
        f305743a = new a();
        f305744b = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.dragon.read.kmp.vip.impl.privilege.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new v();
            }
        });
    }

    @Override // zz3.a
    public final boolean isVip() {
        KmpPrivilegeManager.f305641a.getClass();
        if (KmpPrivilegeManager.c()) {
            return privilegeManager().isVip();
        }
        wj6.b.f531980a.getClass();
        return wj6.b.b();
    }

    @Override // zz3.a
    public final IKmpPrivilegeManager privilegeManager() {
        Object objM1266constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            objM1266constructorimpl = Result.m1266constructorimpl((IKmpPrivilegeManager) KmpServiceManager.INSTANCE.get(Reflection.getOrCreateKotlinClass(IKmpPrivilegeManager.class)));
        } catch (Throwable th9) {
            Result.Companion companion2 = Result.Companion;
            objM1266constructorimpl = Result.m1266constructorimpl(ResultKt.createFailure(th9));
        }
        if (Result.m1272isFailureimpl(objM1266constructorimpl)) {
            objM1266constructorimpl = null;
        }
        IKmpPrivilegeManager iKmpPrivilegeManager = (IKmpPrivilegeManager) objM1266constructorimpl;
        if (iKmpPrivilegeManager == null) {
            f305743a.getClass();
            return f305744b.getValue();
        }
        return iKmpPrivilegeManager;
    }

    @Override // zz3.a
    public final boolean isAnyVip() {
        Object objM1266constructorimpl;
        KmpPrivilegeManager.f305641a.getClass();
        if (KmpPrivilegeManager.c()) {
            return privilegeManager().isAnyVip();
        }
        try {
            Result.Companion companion = Result.Companion;
            objM1266constructorimpl = Result.m1266constructorimpl(Boolean.valueOf(NsVipApi.IMPL.isAnyVip()));
        } catch (Throwable th9) {
            Result.Companion companion2 = Result.Companion;
            objM1266constructorimpl = Result.m1266constructorimpl(ResultKt.createFailure(th9));
        }
        if (Result.m1272isFailureimpl(objM1266constructorimpl)) {
            objM1266constructorimpl = null;
        }
        Boolean bool = (Boolean) objM1266constructorimpl;
        if (bool != null) {
            return bool.booleanValue();
        }
        wj6.b.f531980a.getClass();
        if (wj6.b.a()) {
            KmpPrivilegeManager.f305641a.getClass();
            return KmpPrivilegeManager.a();
        }
        List<se6.f> listTa = v0.f298646a.ta();
        if (listTa != null) {
            Iterator<se6.f> it9 = listTa.iterator();
            while (it9.hasNext()) {
                if (Intrinsics.areEqual("1", it9.next().f500246a)) {
                    return true;
                }
            }
        }
        return wj6.b.b();
    }

    @Override // zz3.a
    public final boolean isVip(VipCommonSubType vipCommonSubType) {
        int iIntValue;
        boolean zB = false;
        CheckNpeV2.throwNpe1(vipCommonSubType, 0);
        KmpPrivilegeManager.f305641a.getClass();
        if (KmpPrivilegeManager.c()) {
            return privilegeManager().De(vipCommonSubType.getValue());
        }
        CheckNpeV2.throwNpe1(vipCommonSubType, 0);
        wj6.b.f531980a.getClass();
        if (wj6.b.a()) {
            if (vipCommonSubType != null && KmpPrivilegeManager.e(vipCommonSubType.getValue())) {
                zB = true;
            }
        } else {
            List<se6.f> listTa = v0.f298646a.ta();
            if (listTa != null) {
                for (se6.f fVar : listTa) {
                    VipCommonSubType.a aVar = VipCommonSubType.Companion;
                    Integer num = fVar.f500255j;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    aVar.getClass();
                    if (VipCommonSubType.a.a(iIntValue) == vipCommonSubType) {
                        zB = Intrinsics.areEqual("1", fVar.f500246a);
                        break;
                    }
                }
            } else {
                zB = wj6.b.b();
            }
        }
        return zB;
    }
}
