package com.oplus.systemui.plugins.seedling.state;

import com.oplus.systemui.plugins.r8.AbstractC0448p8;
import com.oplus.systemui.plugins.r8.R2;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c extends R2 {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e g = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(11);
    public static c h;
    public Pair c;
    public com.oplus.systemui.plugins.baseservice.common.d d;
    public Object e = EmptySet.b;
    public final com.heytap.log.brd.a f = new com.heytap.log.brd.a(this);

    public final void g(LinkedHashSet linkedHashSet) {
        if (Intrinsics.areEqual(this.e, linkedHashSet)) {
            com.oplus.systemui.plugins.common.util.q.d("Base", "AppFrontManager", "ignore front tasks changed  " + linkedHashSet, null, 8);
        } else {
            com.oplus.systemui.plugins.common.util.q.d("Base", "AppFrontManager", "front tasks changed  " + linkedHashSet + " ", null, 8);
            this.e = linkedHashSet;
            f(AbstractC0448p8.e(new Pair("SCENE", "FRONT_TASK")));
        }
    }
}
