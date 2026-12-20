package com.pantanal.server.content.scan.updater;

import androidx.window.embedding.t1;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.pantanal.server.common.utils.h1;
import com.pantanal.server.common.utils.i0;
import com.pantanal.server.repository.db.local_respository_db.entity.ServiceInfo;
import et.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.m0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.h0;
import zs.o;

/* JADX INFO: loaded from: classes.dex */
@d(c = "com.pantanal.server.content.scan.updater.ServiceInfoUpdater$loadAssetsConfig$1", f = "ServiceInfoUpdater.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
final class ServiceInfoUpdater$loadAssetsConfig$1 extends SuspendLambda implements Function2<h0, dt.b<? super o>, Object> {
    final /* synthetic */ Function0<o> $onFinish;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceInfoUpdater$loadAssetsConfig$1(Function0<o> function0, dt.b<? super ServiceInfoUpdater$loadAssetsConfig$1> bVar) {
        super(2, bVar);
        this.$onFinish = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final dt.b<o> create(Object obj, dt.b<?> bVar) {
        return new ServiceInfoUpdater$loadAssetsConfig$1(this.$onFinish, bVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(h0 h0Var, dt.b<? super o> bVar) {
        return ((ServiceInfoUpdater$loadAssetsConfig$1) create(h0Var, bVar)).invokeSuspend(o.f52816a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean zC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        ServiceInfoUpdater serviceInfoUpdater = ServiceInfoUpdater.f34094a;
        if (!ServiceInfoUpdater.c()) {
            i0.l("ServiceInfoUpdater", "loadAssetsConfig failed");
            wl.b.f51439a.b();
            List<ServiceInfo> listA = new com.pantanal.server.repository.support.d().f35025a.a();
            if (listA.isEmpty()) {
                i0.l("ServiceInfoUpdater", "checkAssertUpdate localServiceInfos isEmpty");
                zC = ServiceInfoUpdater.c();
                t1.a("checkAssertUpdate recheck result:", zC, "ServiceInfoUpdater");
            } else {
                i0.l("ServiceInfoUpdater", "checkAssertUpdate use last datas");
                ServiceInfoUpdater.k(listA);
                zC = true;
            }
            h1.a(ql.a.f48252g.a(), "static_manager_error", m0.i(new Pair(UTraceSQLiteHelperKt.COL_INFO, String.valueOf(zC)), new Pair("reason", "loadAssetsConfig error")));
        }
        this.$onFinish.invoke();
        return o.f52816a;
    }
}
