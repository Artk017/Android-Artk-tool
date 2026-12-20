package com.dragon.read.ug.kmp.goldcoinbox.ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.material.y6;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import com.bytedance.covode.number.Covode;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import com.bytedance.kmp.klay.ui.Visibility;
import com.bytedance.kmp.spi.KmpServiceManager;
import com.dragon.read.kmp.utils.StringUtilsKt;
import com.dragon.read.ug.kmp.goldcoinbox.viewmodel.GoldCoinBoxViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpeV2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.compose.resources.DrawableResource;

/* JADX INFO: loaded from: D:\download\Artk Projects\Android Artk tool\hooklab\reports\fanqie_dex\classes11.dex */
public final class w6 {
    static {
        Covode.recordClassIndex(681002);
    }

    public static final class a extends com.bytedance.kmp.klay.vm.g<com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1> {
        public final /* synthetic */ Function0 a;

        /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.klay.vm.c, com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1] */
        public final com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1 a() {
            return (com.bytedance.kmp.klay.vm.c) this.a.invoke();
        }

        public a(Function0 function0) {
            this.a = function0;
        }
    }

    public static final class b extends com.bytedance.kmp.klay.vm.g<com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1> {
        public final /* synthetic */ Function0 a;

        /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.klay.vm.c, com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1] */
        public final com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1 a() {
            return (com.bytedance.kmp.klay.vm.c) this.a.invoke();
        }

        public b(Function0 function0) {
            this.a = function0;
        }
    }

    public static final void b(Composer composer, final int i) {
        boolean z;
        Composer composer2;
        com.bytedance.kmp.klay.ui.b bVar;
        boolean z2;
        Composer composerStartRestartGroup = composer.startRestartGroup(396362400);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(396362400, i, -1, "com.dragon.read.ug.kmp.goldcoinbox.ui.goldCoinBoxTopNavigationRightContent (GoldCoinBoxTopTitleView.kt:199)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.dragon.read.ug.kmp.goldcoinbox.ui.u6
                    public final Object invoke() {
                        return new com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(953113748);
            com.bytedance.kmp.klay.vm.j.b bVar2 = com.bytedance.kmp.klay.vm.j.b.a;
            com.bytedance.kmp.klay.ui.d dVar = (com.bytedance.kmp.klay.ui.d) composerStartRestartGroup.consume(KlayModuleKt.a);
            if (dVar != null) {
                bVar = dVar.a;
            } else {
                bVar = null;
            }
            if (function0 == null) {
                composerStartRestartGroup.startReplaceGroup(183119760);
                com.bytedance.kmp.klay.vm.d.a(Reflection.getOrCreateKotlinClass(com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1.class), bVar2, (com.bytedance.kmp.klay.vm.g) null, composerStartRestartGroup, 384);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(183194191);
                composerStartRestartGroup.startReplaceGroup(655565057);
                boolean zChanged = composerStartRestartGroup.changed(bVar);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new b(function0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                com.bytedance.kmp.klay.vm.d.a(Reflection.getOrCreateKotlinClass(com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1.class), bVar2, (b) objRememberedValue2, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier.a aVar = Modifier.Companion;
            Modifier modifierD = androidx.compose.foundation.layout.u.d(aVar);
            androidx.compose.ui.e.a.getClass();
            androidx.compose.ui.g.b bVar3 = androidx.compose.ui.e.a.l;
            androidx.compose.foundation.layout.b.a.getClass();
            androidx.compose.foundation.layout.s sVarA = androidx.compose.foundation.layout.r.a(androidx.compose.foundation.layout.b.c, bVar3, composerStartRestartGroup, 54);
            long jB = androidx.compose.runtime.i.b(composerStartRestartGroup);
            int i2 = (int) (jB ^ (jB >>> 32));
            androidx.compose.runtime.e0 currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierD2 = ComposedModifierKt.d(composerStartRestartGroup, modifierD);
            ComposeUiNode.k0.getClass();
            Function0 function1 = ComposeUiNode.Companion.b;
            if (composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.d) {
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(function1);
                } else {
                    composerStartRestartGroup.useNode();
                }
                int i3 = androidx.compose.runtime.d5.a;
                androidx.compose.runtime.d5.a(composerStartRestartGroup, sVarA, ComposeUiNode.Companion.f);
                androidx.compose.runtime.d5.a(composerStartRestartGroup, currentCompositionLocalMap, ComposeUiNode.Companion.e);
                Function2 function2 = ComposeUiNode.Companion.g;
                if (composerStartRestartGroup.getInserting() || !Intrinsics.areEqual(composerStartRestartGroup.rememberedValue(), Integer.valueOf(i2))) {
                    composerStartRestartGroup.updateRememberedValue(Integer.valueOf(i2));
                    composerStartRestartGroup.apply(Integer.valueOf(i2), function2);
                }
                androidx.compose.runtime.d5.a(composerStartRestartGroup, modifierD2, ComposeUiNode.Companion.d);
                k.g2 g2Var = k.g2.b;
                do7.a.a.getClass();
                fm7.b bVar4 = (fm7.b) KmpServiceManager.INSTANCE.get(Reflection.getOrCreateKotlinClass(fm7.b.class));
                if (bVar4 != null) {
                    z2 = bVar4.getBoolean("kmp_box_need_title_jump_icon");
                } else {
                    z2 = false;
                }
                composerStartRestartGroup.startReplaceGroup(-501646611);
                if (z2) {
                    xo4.v6 v6Var = xo4.v6.a;
                    Lazy lazy = xo4.w2.a;
                    CheckNpeV2.throwNpe1(v6Var, 0);
                    androidx.compose.ui.graphics.h1 h1VarA = ix8.d.a((DrawableResource) xo4.w2.W.getValue(), composerStartRestartGroup, 0);
                    float f = 18;
                    d1.i.a aVar2 = d1.i.b;
                    androidx.compose.foundation.y0.c(h1VarA, (String) null, androidx.compose.foundation.layout.u.t(aVar, f, f), (androidx.compose.ui.g) null, (androidx.compose.ui.layout.e) null, (androidx.compose.ui.graphics.n0) null, 0, composerStartRestartGroup, 432, 248);
                    k.j2.a(androidx.compose.foundation.layout.u.w(aVar, 4), composerStartRestartGroup, 6);
                }
                composerStartRestartGroup.endReplaceGroup();
                androidx.compose.ui.text.font.h0.b.getClass();
                androidx.compose.ui.text.font.h0 h0Var = androidx.compose.ui.text.font.h0.k;
                long jF = d1.x.f(14);
                x26.b.a.getClass();
                composer2 = composerStartRestartGroup;
                y6.b("去赚更多", (Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.d0) null, (androidx.compose.ui.text.font.h0) null, (androidx.compose.ui.text.font.p) null, 0L, (c1.j) null, (c1.i) null, 0L, 0, false, 0, 0, (Function1) null, new androidx.compose.ui.text.a0(x26.b.f(composerStartRestartGroup, 0).l1(), jF, h0Var, (androidx.compose.ui.text.font.d0) null, (androidx.compose.ui.text.font.e0) null, (androidx.compose.ui.text.font.p) null, (String) null, 0L, (c1.a) null, (c1.j) null, (androidx.compose.ui.graphics.i2) null, 0, 0L, (t0.w) null, (c1.h) null, 0, 16777208), composer2, 6, 0, 65534);
                composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                androidx.compose.runtime.i.d();
                throw null;
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        androidx.compose.runtime.m3 m3VarEndRestartGroup = composer2.endRestartGroup();
        if (m3VarEndRestartGroup != null) {
            m3VarEndRestartGroup.a(new Function2() { // from class: com.dragon.read.ug.kmp.goldcoinbox.ui.v6
                public final Object invoke(Object obj, Object obj2) {
                    int i4 = i;
                    ((Integer) obj2).intValue();
                    w6.b((Composer) obj, androidx.compose.runtime.r2.a(i4 | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void d(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        int i3;
        boolean z = false;
        CheckNpeV2.throwNpe1(function0, 0);
        Composer composerStartRestartGroup = composer.startRestartGroup(-1116629181);
        if ((i & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2) {
            z = true;
        }
        if (composerStartRestartGroup.shouldExecute(z, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1116629181, i2, -1, "com.dragon.read.ug.kmp.goldcoinbox.ui.klayGoldCoinBoxTopTitleView (GoldCoinBoxTopTitleView.kt:49)");
            }
            KlayModuleKt.a(zn7.p.a, (Modifier) null, (androidx.compose.ui.e) null, (Visibility) null, a0.s.c(-1962449950, new c(function0), composerStartRestartGroup), composerStartRestartGroup, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        androidx.compose.runtime.m3 m3VarEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (m3VarEndRestartGroup != null) {
            m3VarEndRestartGroup.a(new Function2() { // from class: com.dragon.read.ug.kmp.goldcoinbox.ui.t6
                public final Object invoke(Object obj, Object obj2) {
                    Function0 function1 = function0;
                    int i4 = i;
                    ((Integer) obj2).intValue();
                    w6.d(function1, (Composer) obj, androidx.compose.runtime.r2.a(i4 | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final class c implements Function3<k.n, Composer, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> a;

        public c(Function0<Unit> function0) {
            this.a = function0;
        }

        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean z;
            boolean z2;
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            CheckNpeV2.throwNpe1((k.n) obj, 0);
            if ((iIntValue & 17) != 16) {
                z = true;
            } else {
                z = false;
            }
            if (composer.shouldExecute(z, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1962449950, iIntValue, -1, "com.dragon.read.ug.kmp.goldcoinbox.ui.klayGoldCoinBoxTopTitleView.<anonymous> (GoldCoinBoxTopTitleView.kt:51)");
                }
                com.bytedance.kmp.klay.vm.j.e eVar = new com.bytedance.kmp.klay.vm.j.e(zn7.k.a);
                composer.startReplaceGroup(953113748);
                composer.startReplaceGroup(183119760);
                bo7.e0 e0Var = null;
                Lazy lazyA = com.bytedance.kmp.klay.vm.d.a(Reflection.getOrCreateKotlinClass(GoldCoinBoxViewModel.class), eVar, (com.bytedance.kmp.klay.vm.g) null, composer, 384);
                composer.endReplaceGroup();
                composer.endReplaceGroup();
                bo7.o oVar = (bo7.o) androidx.lifecycle.compose.a.b(((GoldCoinBoxViewModel) lazyA.getValue()).l, composer, 0).getValue();
                if (oVar != null) {
                    e0Var = oVar.a;
                }
                if (e0Var != null) {
                    composer.startReplaceGroup(-251378335);
                    w6.c(0, 0, composer, oVar.a.b, this.a);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-251213725);
                    do7.a.a.getClass();
                    fm7.b bVar = (fm7.b) KmpServiceManager.INSTANCE.get(Reflection.getOrCreateKotlinClass(fm7.b.class));
                    if (bVar != null) {
                        z2 = bVar.getBoolean("kmp_box_need_title_jump");
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        w6.a(this.a, composer, 0);
                    }
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    public static final void a(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        boolean z;
        Composer composer2;
        com.bytedance.kmp.klay.ui.b bVar;
        Lazy lazyA;
        DrawableResource drawableResourceF;
        boolean z2;
        int i3;
        CheckNpeV2.throwNpe1(function0, 0);
        Composer composerStartRestartGroup = composer.startRestartGroup(1874584372);
        if ((i & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1874584372, i2, -1, "com.dragon.read.ug.kmp.goldcoinbox.ui.goldCoinBoxTopJumpTileView (GoldCoinBoxTopTitleView.kt:140)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.dragon.read.ug.kmp.goldcoinbox.ui.q6
                    public final Object invoke() {
                        return new com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function1 = (Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(953113748);
            com.bytedance.kmp.klay.vm.j.b bVar2 = com.bytedance.kmp.klay.vm.j.b.a;
            com.bytedance.kmp.klay.ui.d dVar = (com.bytedance.kmp.klay.ui.d) composerStartRestartGroup.consume(KlayModuleKt.a);
            if (dVar != null) {
                bVar = dVar.a;
            } else {
                bVar = null;
            }
            if (function1 == null) {
                composerStartRestartGroup.startReplaceGroup(183119760);
                lazyA = com.bytedance.kmp.klay.vm.d.a(Reflection.getOrCreateKotlinClass(com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1.class), bVar2, (com.bytedance.kmp.klay.vm.g) null, composerStartRestartGroup, 384);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(183194191);
                composerStartRestartGroup.startReplaceGroup(655565057);
                boolean zChanged = composerStartRestartGroup.changed(bVar);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new a(function1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                lazyA = com.bytedance.kmp.klay.vm.d.a(Reflection.getOrCreateKotlinClass(com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1.class), bVar2, (a) objRememberedValue2, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            }
            final Lazy lazy = lazyA;
            float fY3 = yn7.l.b.Y3();
            d1.i.a aVar = d1.i.b;
            Modifier.a aVar2 = Modifier.Companion;
            Modifier modifierH = androidx.compose.foundation.layout.u.h(androidx.compose.foundation.layout.u.i(aVar2, 48));
            androidx.compose.ui.e.a.getClass();
            androidx.compose.ui.g.b bVar3 = androidx.compose.ui.e.a.l;
            androidx.compose.foundation.layout.b.a.getClass();
            androidx.compose.foundation.layout.s sVarA = androidx.compose.foundation.layout.r.a(androidx.compose.foundation.layout.b.h, bVar3, composerStartRestartGroup, 54);
            long jB = androidx.compose.runtime.i.b(composerStartRestartGroup);
            int i4 = (int) (jB ^ (jB >>> 32));
            androidx.compose.runtime.e0 currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierD = ComposedModifierKt.d(composerStartRestartGroup, modifierH);
            ComposeUiNode.k0.getClass();
            Function0 function2 = ComposeUiNode.Companion.b;
            if (composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.d) {
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(function2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                int i5 = androidx.compose.runtime.d5.a;
                androidx.compose.runtime.d5.a(composerStartRestartGroup, sVarA, ComposeUiNode.Companion.f);
                androidx.compose.runtime.d5.a(composerStartRestartGroup, currentCompositionLocalMap, ComposeUiNode.Companion.e);
                Function2 function3 = ComposeUiNode.Companion.g;
                if (composerStartRestartGroup.getInserting() || !Intrinsics.areEqual(composerStartRestartGroup.rememberedValue(), Integer.valueOf(i4))) {
                    composerStartRestartGroup.updateRememberedValue(Integer.valueOf(i4));
                    composerStartRestartGroup.apply(Integer.valueOf(i4), function3);
                }
                androidx.compose.runtime.d5.a(composerStartRestartGroup, modifierD, ComposeUiNode.Companion.d);
                k.g2 g2Var = k.g2.b;
                float f = 24;
                Modifier modifier = ClickableKt.clickable-oSLSa3U$default(androidx.compose.foundation.layout.u.s(androidx.compose.foundation.layout.q.m(aVar2, fY3, 0.0f, 0.0f, 0.0f, 14), f), false, (String) null, (Role) null, (androidx.compose.foundation.interaction.m) null, function0, 15, (Object) null);
                androidx.compose.ui.layout.n0 n0VarC = k.i.c(androidx.compose.ui.e.a.f, false);
                long jB2 = androidx.compose.runtime.i.b(composerStartRestartGroup);
                int i6 = (int) (jB2 ^ (jB2 >>> 32));
                androidx.compose.runtime.e0 currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierD2 = ComposedModifierKt.d(composerStartRestartGroup, modifier);
                if (composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.d) {
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(function2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.d5.a(composerStartRestartGroup, n0VarC, ComposeUiNode.Companion.f);
                    androidx.compose.runtime.d5.a(composerStartRestartGroup, currentCompositionLocalMap2, ComposeUiNode.Companion.e);
                    Function2 function4 = ComposeUiNode.Companion.g;
                    if (composerStartRestartGroup.getInserting() || !Intrinsics.areEqual(composerStartRestartGroup.rememberedValue(), Integer.valueOf(i6))) {
                        composerStartRestartGroup.updateRememberedValue(Integer.valueOf(i6));
                        composerStartRestartGroup.apply(Integer.valueOf(i6), function4);
                    }
                    androidx.compose.runtime.d5.a(composerStartRestartGroup, modifierD2, ComposeUiNode.Companion.d);
                    androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.d.a;
                    x26.b.a.getClass();
                    if (com.dragon.read.kmp.service.c3.f(x26.b.c(composerStartRestartGroup, 0))) {
                        drawableResourceF = xo4.w2.e(xo4.v6.a);
                    } else {
                        drawableResourceF = xo4.w2.f(xo4.v6.a);
                    }
                    androidx.compose.foundation.y0.c(ix8.d.a(drawableResourceF, composerStartRestartGroup, 0), (String) null, androidx.compose.foundation.layout.u.s(aVar2, f), (androidx.compose.ui.g) null, (androidx.compose.ui.layout.e) null, (androidx.compose.ui.graphics.n0) null, 0, composerStartRestartGroup, 432, 248);
                    composerStartRestartGroup.endNode();
                    Modifier modifierM = androidx.compose.foundation.layout.q.m(aVar2, 0.0f, 0.0f, fY3, 0.0f, 11);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(lazy);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.dragon.read.ug.kmp.goldcoinbox.ui.r6
                            public final Object invoke() {
                                ((com.dragon.read.ug.kmp.goldcoinbox.viewmodel.h1) lazy.getValue()).b3();
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifier2 = ClickableKt.clickable-oSLSa3U$default(modifierM, false, (String) null, (Role) null, (androidx.compose.foundation.interaction.m) null, (Function0) objRememberedValue3, 15, (Object) null);
                    androidx.compose.foundation.layout.s sVarA2 = androidx.compose.foundation.layout.r.a(androidx.compose.foundation.layout.b.c, bVar3, composerStartRestartGroup, 54);
                    long jB3 = androidx.compose.runtime.i.b(composerStartRestartGroup);
                    int i7 = (int) (jB3 ^ (jB3 >>> 32));
                    androidx.compose.runtime.e0 currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierD3 = ComposedModifierKt.d(composerStartRestartGroup, modifier2);
                    if (composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.d) {
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(function2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.d5.a(composerStartRestartGroup, sVarA2, ComposeUiNode.Companion.f);
                        androidx.compose.runtime.d5.a(composerStartRestartGroup, currentCompositionLocalMap3, ComposeUiNode.Companion.e);
                        Function2 function5 = ComposeUiNode.Companion.g;
                        if (composerStartRestartGroup.getInserting() || !Intrinsics.areEqual(composerStartRestartGroup.rememberedValue(), Integer.valueOf(i7))) {
                            composerStartRestartGroup.updateRememberedValue(Integer.valueOf(i7));
                            composerStartRestartGroup.apply(Integer.valueOf(i7), function5);
                        }
                        androidx.compose.runtime.d5.a(composerStartRestartGroup, modifierD3, ComposeUiNode.Companion.d);
                        do7.a.a.getClass();
                        fm7.b bVar4 = (fm7.b) KmpServiceManager.INSTANCE.get(Reflection.getOrCreateKotlinClass(fm7.b.class));
                        if (bVar4 != null) {
                            z2 = bVar4.getBoolean("kmp_box_need_title_jump_icon");
                        } else {
                            z2 = false;
                        }
                        composerStartRestartGroup.startReplaceGroup(-894184115);
                        if (z2) {
                            CheckNpeV2.throwNpe1(xo4.v6.a, 0);
                            float f2 = 18;
                            composer2 = composerStartRestartGroup;
                            androidx.compose.foundation.y0.c(ix8.d.a((DrawableResource) xo4.w2.W.getValue(), composerStartRestartGroup, 0), (String) null, androidx.compose.foundation.layout.u.t(aVar2, f2, f2), (androidx.compose.ui.g) null, (androidx.compose.ui.layout.e) null, (androidx.compose.ui.graphics.n0) null, 0, composer2, 432, 248);
                            k.j2.a(androidx.compose.foundation.layout.u.w(aVar2, 4), composer2, 6);
                        } else {
                            composer2 = composerStartRestartGroup;
                        }
                        composer2.endReplaceGroup();
                        androidx.compose.ui.text.font.h0.b.getClass();
                        y6.b("去赚更多", (Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.d0) null, (androidx.compose.ui.text.font.h0) null, (androidx.compose.ui.text.font.p) null, 0L, (c1.j) null, (c1.i) null, 0L, 0, false, 0, 0, (Function1) null, new androidx.compose.ui.text.a0(x26.b.f(composer2, 0).l1(), d1.x.f(14), androidx.compose.ui.text.font.h0.k, (androidx.compose.ui.text.font.d0) null, (androidx.compose.ui.text.font.e0) null, (androidx.compose.ui.text.font.p) null, (String) null, 0L, (c1.a) null, (c1.j) null, (androidx.compose.ui.graphics.i2) null, 0, 0L, (t0.w) null, (c1.h) null, 0, 16777208), composer2, 6, 0, 65534);
                        composer2.endNode();
                        composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        androidx.compose.runtime.i.d();
                        throw null;
                    }
                } else {
                    androidx.compose.runtime.i.d();
                    throw null;
                }
            } else {
                androidx.compose.runtime.i.d();
                throw null;
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        androidx.compose.runtime.m3 m3VarEndRestartGroup = composer2.endRestartGroup();
        if (m3VarEndRestartGroup != null) {
            m3VarEndRestartGroup.a(new Function2() { // from class: com.dragon.read.ug.kmp.goldcoinbox.ui.s6
                public final Object invoke(Object obj, Object obj2) {
                    Function0 function6 = function0;
                    int i8 = i;
                    ((Integer) obj2).intValue();
                    w6.a(function6, (Composer) obj, androidx.compose.runtime.r2.a(i8 | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x037c  */
    public static final void c(final int i, final int i2, Composer composer, String str, final Function0 function0) {
        final String str2;
        int i3;
        int i4;
        int i5;
        boolean z;
        Composer composer2;
        String str3;
        boolean z2;
        int i6;
        int i7;
        boolean z3;
        CheckNpeV2.throwNpe1(function0, 0);
        Composer composerStartRestartGroup = composer.startRestartGroup(-1384178115);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            if (composerStartRestartGroup.changed(str2)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i9 = i3;
        if ((i9 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i9 & 1)) {
            if (i8 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1384178115, i9, -1, "com.dragon.read.ug.kmp.goldcoinbox.ui.goldCoinBoxTopTitleView (GoldCoinBoxTopTitleView.kt:74)");
            }
            do7.a.a.getClass();
            KmpServiceManager kmpServiceManager = KmpServiceManager.INSTANCE;
            fm7.b bVar = (fm7.b) kmpServiceManager.get(Reflection.getOrCreateKotlinClass(fm7.b.class));
            if (bVar != null) {
                z2 = bVar.getBoolean("kmp_box_need_title_jump");
            } else {
                z2 = false;
            }
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(-69017876);
                a(function0, composerStartRestartGroup, (i9 >> 3) & 14);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                if (StringUtilsKt.isNotNullOrEmpty(str3)) {
                    composerStartRestartGroup.startReplaceGroup(-68886529);
                    Modifier.a aVar = Modifier.Companion;
                    d1.i.a aVar2 = d1.i.b;
                    Modifier modifierI = androidx.compose.foundation.layout.u.i(androidx.compose.foundation.layout.u.h(aVar), 48);
                    androidx.compose.ui.e.a.getClass();
                    androidx.compose.ui.layout.n0 n0VarC = k.i.c(androidx.compose.ui.e.a.b, false);
                    long jB = androidx.compose.runtime.i.b(composerStartRestartGroup);
                    int i10 = (int) (jB ^ (jB >>> 32));
                    androidx.compose.runtime.e0 currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierD = ComposedModifierKt.d(composerStartRestartGroup, modifierI);
                    ComposeUiNode.k0.getClass();
                    Function0 function1 = ComposeUiNode.Companion.b;
                    if (composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.d) {
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(function1);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        int i11 = androidx.compose.runtime.d5.a;
                        androidx.compose.runtime.d5.a(composerStartRestartGroup, n0VarC, ComposeUiNode.Companion.f);
                        androidx.compose.runtime.d5.a(composerStartRestartGroup, currentCompositionLocalMap, ComposeUiNode.Companion.e);
                        Function2 function2 = ComposeUiNode.Companion.g;
                        if (composerStartRestartGroup.getInserting() || !Intrinsics.areEqual(composerStartRestartGroup.rememberedValue(), Integer.valueOf(i10))) {
                            composerStartRestartGroup.updateRememberedValue(Integer.valueOf(i10));
                            composerStartRestartGroup.apply(Integer.valueOf(i10), function2);
                        }
                        androidx.compose.runtime.d5.a(composerStartRestartGroup, modifierD, ComposeUiNode.Companion.d);
                        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.d.a;
                        yn7.l.b.qo(function0, composerStartRestartGroup, (i9 >> 3) & 14);
                        float f = 16;
                        Modifier modifierE = androidx.compose.foundation.layout.u.E(androidx.compose.foundation.layout.u.h(androidx.compose.foundation.layout.q.m(aVar, 0.0f, f, 0.0f, 0.0f, 13)), androidx.compose.ui.e.a.o, false, 2);
                        androidx.compose.ui.g.b bVar2 = androidx.compose.ui.e.a.l;
                        androidx.compose.foundation.layout.b.a.getClass();
                        androidx.compose.foundation.layout.s sVarA = androidx.compose.foundation.layout.r.a(androidx.compose.foundation.layout.b.b, bVar2, composerStartRestartGroup, 48);
                        long jB2 = androidx.compose.runtime.i.b(composerStartRestartGroup);
                        int i12 = (int) (jB2 ^ (jB2 >>> 32));
                        androidx.compose.runtime.e0 currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierD2 = ComposedModifierKt.d(composerStartRestartGroup, modifierE);
                        if (composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.d) {
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(function1);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.d5.a(composerStartRestartGroup, sVarA, ComposeUiNode.Companion.f);
                            androidx.compose.runtime.d5.a(composerStartRestartGroup, currentCompositionLocalMap2, ComposeUiNode.Companion.e);
                            Function2 function3 = ComposeUiNode.Companion.g;
                            if (composerStartRestartGroup.getInserting() || !Intrinsics.areEqual(composerStartRestartGroup.rememberedValue(), Integer.valueOf(i12))) {
                                composerStartRestartGroup.updateRememberedValue(Integer.valueOf(i12));
                                composerStartRestartGroup.apply(Integer.valueOf(i12), function3);
                            }
                            androidx.compose.runtime.d5.a(composerStartRestartGroup, modifierD2, ComposeUiNode.Companion.d);
                            k.g2 g2Var = k.g2.b;
                            androidx.compose.ui.text.font.h0.b.getClass();
                            androidx.compose.ui.text.font.h0 h0Var = androidx.compose.ui.text.font.h0.e;
                            long jF = d1.x.f(16);
                            x26.b.a.getClass();
                            y6.b(str3, (Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.d0) null, (androidx.compose.ui.text.font.h0) null, (androidx.compose.ui.text.font.p) null, 0L, (c1.j) null, (c1.i) null, 0L, 0, false, 0, 0, (Function1) null, new androidx.compose.ui.text.a0(x26.b.f(composerStartRestartGroup, 0).l1(), jF, h0Var, (androidx.compose.ui.text.font.d0) null, (androidx.compose.ui.text.font.e0) null, (androidx.compose.ui.text.font.p) null, (String) null, 0L, (c1.a) null, (c1.j) null, (androidx.compose.ui.graphics.i2) null, 0, 0L, (t0.w) null, (c1.h) null, 0, 16777208), composerStartRestartGroup, i9 & 14, 0, 65534);
                            rn7.f fVar = (rn7.f) kmpServiceManager.get(Reflection.getOrCreateKotlinClass(rn7.f.class));
                            if (fVar != null && fVar.o0()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            composer2 = composerStartRestartGroup;
                            composer2.startReplaceGroup(157560357);
                            if (!z3) {
                                xo4.v6 v6Var = xo4.v6.a;
                                Lazy lazy = xo4.w2.a;
                                CheckNpeV2.throwNpe1(v6Var, 0);
                                androidx.compose.foundation.y0.c(ix8.d.a((DrawableResource) xo4.w2.e0.getValue(), composer2, 0), (String) null, androidx.compose.foundation.layout.u.t(androidx.compose.foundation.layout.q.m(aVar, 4, 0.0f, 0.0f, 0.0f, 14), f, f), (androidx.compose.ui.g) null, (androidx.compose.ui.layout.e) null, (androidx.compose.ui.graphics.n0) null, 0, composer2, 432, 248);
                            }
                            composer2.endReplaceGroup();
                            composer2.endNode();
                            composer2.endNode();
                            composer2.endReplaceGroup();
                        } else {
                            androidx.compose.runtime.i.d();
                            throw null;
                        }
                    } else {
                        androidx.compose.runtime.i.d();
                        throw null;
                    }
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-67597394);
                    Modifier.a aVar3 = Modifier.Companion;
                    d1.i.a aVar4 = d1.i.b;
                    Modifier modifierH = androidx.compose.foundation.layout.u.h(androidx.compose.foundation.layout.u.i(aVar3, 20));
                    androidx.compose.ui.e.a.getClass();
                    androidx.compose.ui.layout.n0 n0VarC2 = k.i.c(androidx.compose.ui.e.a.f, false);
                    long jB3 = androidx.compose.runtime.i.b(composer2);
                    int i13 = (int) (jB3 ^ (jB3 >>> 32));
                    androidx.compose.runtime.e0 currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierD3 = ComposedModifierKt.d(composer2, modifierH);
                    ComposeUiNode.k0.getClass();
                    Function0 function4 = ComposeUiNode.Companion.b;
                    if (composer2.getApplier() instanceof androidx.compose.runtime.d) {
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(function4);
                        } else {
                            composer2.useNode();
                        }
                        int i14 = androidx.compose.runtime.d5.a;
                        androidx.compose.runtime.d5.a(composer2, n0VarC2, ComposeUiNode.Companion.f);
                        androidx.compose.runtime.d5.a(composer2, currentCompositionLocalMap3, ComposeUiNode.Companion.e);
                        Function2 function5 = ComposeUiNode.Companion.g;
                        if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(i13))) {
                            composer2.updateRememberedValue(Integer.valueOf(i13));
                            composer2.apply(Integer.valueOf(i13), function5);
                        }
                        androidx.compose.runtime.d5.a(composer2, modifierD3, ComposeUiNode.Companion.d);
                        androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.d.a;
                        Modifier modifierT = androidx.compose.foundation.layout.u.t(aVar3, 36, 4);
                        x26.b.a.getClass();
                        k.i.a(androidx.compose.foundation.f.c(modifierT, x26.b.f(composer2, 0).i(), n.k.b(2)), composer2, 0);
                        composer2.endNode();
                        i6 = 8;
                        Modifier modifierI2 = androidx.compose.foundation.layout.u.i(aVar3, 8);
                        i7 = 6;
                        k.j2.a(modifierI2, composer2, 6);
                        composer2.endReplaceGroup();
                    } else {
                        androidx.compose.runtime.i.d();
                        throw null;
                    }
                }
                d1.i.a aVar5 = d1.i.b;
                k.j2.a(androidx.compose.foundation.layout.u.i(Modifier.Companion, i6), composer2, i7);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str2 = str3;
            }
            i6 = 8;
            i7 = 6;
            d1.i.a aVar6 = d1.i.b;
            k.j2.a(androidx.compose.foundation.layout.u.i(Modifier.Companion, i6), composer2, i7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str2 = str3;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        androidx.compose.runtime.m3 m3VarEndRestartGroup = composer2.endRestartGroup();
        if (m3VarEndRestartGroup != null) {
            m3VarEndRestartGroup.a(new Function2() { // from class: com.dragon.read.ug.kmp.goldcoinbox.ui.p6
                public final Object invoke(Object obj, Object obj2) {
                    String str4 = str2;
                    Function0 function6 = function0;
                    int i15 = i;
                    ((Integer) obj2).intValue();
                    w6.c(androidx.compose.runtime.r2.a(i15 | 1), i2, (Composer) obj, str4, function6);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
