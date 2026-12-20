package com.oplus.systemui.plugins.seedling.plugin.process;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.heytap.log.a;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.baseservice.common.d;
import com.oplus.systemui.plugins.baseservice.launcher.b;
import com.oplus.systemui.plugins.baseservice.launcher.c;
import com.oplus.systemui.plugins.common.util.p;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.g;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.Jc;
import com.oplus.systemui.plugins.r8.Ui;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0748b;
import com.oplus.systemui.plugins.seedling.base.j;
import com.oplus.systemui.plugins.seedling.base.l;
import com.oplus.systemui.plugins.seedling.capsule.k;
import com.oplus.systemui.plugins.seedling.capsule.m;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.F;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q;
import com.oplus.systemui.plugins.seedling.card.window.f;
import com.oplus.systemui.plugins.seedling.state.n;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import com.oplus.utrace.lib.PackageNames;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class StateChangeHandler extends HandlerBase {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_AOD_UI_STATE_CHANGE = "onAODUiStateChanged";
    private static final String KEY_APP_SWITCH_EXIT_PKG = "app_switch_exit_pkg";
    private static final String KEY_APP_SWITCH_RESUME_PKG_ID = "app_switch_resume_pkg_user_id";
    private static final String KEY_APP_SWITCH_TRANSIENT_HIDE = "isTransientHide";
    private static final String KEY_ON_EXPAND_FRACTION_NO_ANIM_AFTER = "onExpandFractionNoAnimAfter";
    private static final String KEY_ON_EXPAND_FRACTION_NO_ANIM_BEFORE = "onExpandFractionNoAnimBefore";
    private static final String KEY_ON_PANEL_EXPAND_FRACTION_CHANGE = "onPanelExpandFractionChange";
    private static final String KEY_ON_SEAMLESS_COLLAPSE_END = "onSeamlessCollapseEnd";
    private static final String KEY_ON_SEAMLESS_EXPAND_START = "onSeamlessExpandStart";
    private static final String KEY_PANORAMIC_AOD_STATE_CHANGE = "panoramicAodStateChange";
    private static final String KEY_STATE_ON_OVERVIEW_PROXY_SERVICE_INIT = "onOverviewProxyServiceInit";
    private static final String KEY_STATE_ON_WINDOW_VISIBLE_STATE_CHANGED = "onWindowVisibleStateChanged";
    private static final String PARAM_PANEL_EXPAND_FRACTION = "expandFraction";
    private static final String PARAM_PANEL_EXPAND_FROM = "expandFrom";
    private static final String PARAM_WINDOW_VISIBLE_STATE = "windowVisibleState";
    public static final String TAG = "StateChangeHandler";
    private static final String VALUE_AOD_UI_STATE = "aodUiState";
    private static final String VALUE_NORMAL_AOD_STATE = "normalAodState";
    private static final String VALUE_PANORAMIC_AOD_STATE = "panoramicAodState";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void handleAodUIStateChange(Bundle bundle) {
        boolean z = bundle.getBoolean(VALUE_AOD_UI_STATE, true);
        a.u("handleAodStateChange: aodUiState=", z, "Base", TAG, null);
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            q qVarP = q.z.p(pluginContext);
            qVarP.r = z;
            if (z) {
                return;
            }
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = i.a;
            if (Intrinsics.areEqual(i.b(), "INSTANT_CARD_STATE") && com.oplus.systemui.plugins.seedling.state.q.i.B().c()) {
                qVarP.d.f(qVarP.h, false);
                qVarP.h = EmptyList.b;
                f fVar = ((com.oplus.systemui.plugins.seedling.card.window.i) qVarP.e.getValue()).h;
                if (fVar != null) {
                    fVar.r.o();
                    fVar.j();
                    com.oplus.systemui.plugins.seedling.card.window.i.o.r(qVarP.a, null).e();
                    com.oplus.systemui.plugins.common.util.q.d("CapsuleCard", "CardRootViewModel", "after close, remove view.", null, 8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHoleRectChanged(Bundle bundle) {
        RectF rect = (RectF) bundle.getParcelable("rect", RectF.class);
        if (rect == null) {
            rect = new RectF();
        }
        l lVar = (l) l.b.getValue();
        lVar.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (Intrinsics.areEqual(lVar.a, rect)) {
            return;
        }
        lVar.a = new RectF(rect);
        Iterator<T> it = lVar.getCallbacks().iterator();
        while (it.hasNext()) {
            ((j) it.next()).a(new RectF(lVar.a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNotifyAppTransition(Bundle bundle) {
        c cVar = (c) ((b) com.heytap.log.strategy.f.o(b.class));
        cVar.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = bundle.getBundle("notifyAppTransition");
        synchronized (cVar.a) {
            try {
                ArrayList arrayList = cVar.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((k) obj).a(bundle2);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleOnAodRegister(Bundle bundle) {
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            com.oplus.systemui.plugins.seedling.aod.c cVarT = com.oplus.systemui.plugins.seedling.aod.c.g.t(pluginContext);
            SeedlingPlugin.IStub iStub = cVarT.d;
            Object proxy = iStub != null ? iStub.getProxy("aodPlugin") : null;
            cVarT.c = proxy;
            if (proxy == null) {
                com.oplus.systemui.plugins.common.util.q.j("Aod", "AodViewModel", "aodPlugin is null", 8);
                return;
            }
            com.oplus.systemui.plugins.common.util.q.t("Aod", "AodViewModel", "registerAod, aodPlugin:" + proxy, null);
            com.oplus.systemui.plugins.seedling.aod.b bVar = new com.oplus.systemui.plugins.seedling.aod.b(0, cVarT);
            cVarT.e = bVar;
            cVarT.b.d(EntryType.ENTRY_AOD, bVar, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleOnAodUnregister(Bundle bundle) {
        com.oplus.systemui.plugins.seedling.aod.b bVar;
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            com.oplus.systemui.plugins.seedling.aod.c cVarT = com.oplus.systemui.plugins.seedling.aod.c.g.t(pluginContext);
            com.oplus.systemui.plugins.common.util.q.t("Aod", "AodViewModel", "unregisterAod, aodPlugin:" + cVarT.c, null);
            if (cVarT.c == null || (bVar = cVarT.e) == null) {
                return;
            }
            EntryType entryType = EntryType.ENTRY_AOD;
            com.oplus.systemui.plugins.seedling.data.interactor.l lVar = cVarT.b;
            lVar.g(entryType, bVar);
            com.oplus.systemui.plugins.seedling.data.interactor.l lVar2 = lVar != null ? lVar : null;
            if (lVar2 != null) {
                List list = (List) lVar2.h.get(entryType);
                if (list != null) {
                    list.clear();
                }
                List list2 = (List) lVar2.g.get(entryType);
                if (list2 != null) {
                    list2.clear();
                }
                List list3 = (List) lVar2.f.get(entryType);
                if (list3 != null) {
                    list3.clear();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    public final void handleOnFrontAppSwitch(Bundle bundle) {
        d dVar;
        long j;
        String string = bundle.getString(KEY_APP_SWITCH_EXIT_PKG);
        String string2 = bundle.getString("app_switch_resume_pkg");
        int i = bundle.getInt(KEY_APP_SWITCH_RESUME_PKG_ID);
        int i2 = 0;
        boolean z = bundle.getBoolean(KEY_APP_SWITCH_TRANSIENT_HIDE, false);
        if (string2 != null) {
            e eVar = com.oplus.systemui.plugins.seedling.state.c.g;
            com.oplus.systemui.plugins.seedling.state.c cVarX = eVar.x();
            Pair frontApp = new Pair(string2, Integer.valueOf(i));
            Intrinsics.checkNotNullParameter(frontApp, "frontApp");
            if (z && Intrinsics.areEqual(PackageNames.LAUNCHER, frontApp.c())) {
                d dVar2 = cVarX.d;
                if (dVar2 != null) {
                    com.oplus.systemui.plugins.seedling.capsule.l lVar = (com.oplus.systemui.plugins.seedling.capsule.l) dVar2.c;
                    CopyOnWriteArrayList copyOnWriteArrayList = lVar.a;
                    Pair pair = eVar.x().c;
                    if (!copyOnWriteArrayList.contains(pair != null ? (String) pair.c() : null) || lVar.c) {
                        j = 0;
                    } else {
                        j = 850;
                    }
                } else {
                    j = 0;
                }
            } else if (Intrinsics.areEqual("com.android.settings", frontApp.c())) {
                j = 300;
            } else if (Intrinsics.areEqual("com.truecaller", frontApp.c()) && Intrinsics.areEqual("com.google.android.dialer", string) && (dVar = cVarX.d) != null) {
                Intrinsics.checkNotNullParameter("com.google.android.dialer", "callStylePkg");
                if (((com.oplus.systemui.plugins.seedling.capsule.l) dVar.c).a.contains("com.google.android.dialer")) {
                    j = 100;
                } else {
                    j = 0;
                }
            } else {
                j = 0;
            }
            Handler handler = p.a;
            com.heytap.log.brd.a runnable = cVarX.f;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Handler handler2 = p.a;
            handler2.removeCallbacks(runnable);
            runnable.d = frontApp;
            if (j <= 0) {
                p.a(new com.oplus.systemui.plugins.seedling.state.a(cVarX, i2));
            } else {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                handler2.postDelayed(runnable, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleOnOverviewProxyServiceInit(Bundle bundle) {
        c cVar = (c) ((b) com.heytap.log.strategy.f.o(b.class));
        synchronized (cVar.a) {
            try {
                ArrayList arrayList = cVar.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    com.oplus.systemui.plugins.seedling.capsule.l lVar = ((k) obj).a;
                    lVar.getClass();
                    com.oplus.systemui.plugins.seedling.capsule.l.a(lVar);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleOnShowHeadsUpNotification(Bundle bundle) {
        boolean z = bundle.getBoolean("onShowHeadsUpNotification");
        String string = bundle.getString("headsUpNotificationPackage");
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            q qVarP = q.z.p(pluginContext);
            com.oplus.systemui.plugins.common.util.q.t("CapsuleCard", "CardRootViewModel", "handleOnShowHeadsUpNotification: " + z + " packageName: " + string, null);
            p.a.removeCallbacksAndMessages("showCard");
            if (z) {
                qVarP.o(string, true);
            } else {
                p.b("showCard", 0L, "CardRootViewModel", new com.oplus.systemui.livealert.classic.source.d(17, qVarP, string));
            }
        }
        com.oplus.systemui.plugins.baseservice.notification.c cVar = (com.oplus.systemui.plugins.baseservice.notification.c) ((com.oplus.systemui.plugins.baseservice.notification.a) com.heytap.log.strategy.f.o(com.oplus.systemui.plugins.baseservice.notification.a.class));
        cVar.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z2 = bundle.getBoolean("onShowHeadsUpNotification");
        if (((StatusBarNotification) bundle.getParcelable("sbn", StatusBarNotification.class)) != null) {
            Iterator it = cVar.b.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                if (!z2) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleOnUseridChanged(Bundle bundle) {
        int i = bundle.getInt("onUserIdChanged", 0);
        com.oplus.systemui.plugins.common.util.q.t("Base", TAG, "handleOnUseridChanged: userId=" + i, null);
        Context hostContext = getHostContext();
        if (hostContext != null) {
            com.oplus.systemui.plugins.baseservice.i.h.p(hostContext).b(i);
            e eVar = com.oplus.systemui.plugins.seedling.data.interactor.p.c;
            LinkedHashMap linkedHashMap = eVar.t().a;
            Pair pair = (Pair) linkedHashMap.get(SourceType.SOURCE_SEEDLING);
            if (pair != null) {
                ((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).detach();
                com.oplus.systemui.plugins.seedling.data.interactor.l lVar = com.oplus.systemui.plugins.seedling.data.interactor.l.o;
                g builder = ((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).getLiveAlertViewBuilder();
                lVar.getClass();
                Intrinsics.checkNotNullParameter(builder, "builder");
                lVar.c.remove(builder.getSourceType());
                lVar.h(((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).getLiveAlertRepository());
                linkedHashMap.put(((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).getSourceType(), new Pair(pair.c(), Boolean.FALSE));
            }
            eVar.t().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePanoramicAodDisplayModeChange(Bundle bundle) {
        int i = bundle.getInt(VALUE_PANORAMIC_AOD_STATE, -1);
        int i2 = bundle.getInt(VALUE_NORMAL_AOD_STATE, -1);
        com.oplus.systemui.plugins.common.util.q.t("Base", TAG, Ui.g(i, i2, "handlePanoramicAodDisplayModeChange: panoramicAodState=", " normalAodState="), null);
        if (i == -1 && i2 == -1) {
            return;
        }
        com.oplus.systemui.plugins.seedling.state.q qVarB = com.oplus.systemui.plugins.seedling.state.q.i.B();
        n nVar = qVarB.b;
        if (i != -1 && i != nVar.l) {
            nVar.l = i;
            Iterator it = qVarB.e.iterator();
            while (it.hasNext()) {
                ((com.oplus.systemui.plugins.seedling.state.f) it.next()).b(i);
            }
        }
        if (i2 == -1 || i2 == nVar.m) {
            return;
        }
        nVar.m = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleProcessDied(Bundle bundle) {
        int i = bundle.getInt("pid", -1);
        int i2 = bundle.getInt("uid", -1);
        String string = bundle.getString("pkgName", "");
        Iterator it = com.oplus.systemui.plugins.seedling.data.interactor.p.c.t().a.entrySet().iterator();
        while (it.hasNext()) {
            ((com.oplus.systemui.plugins.livealert.lib.e) ((Pair) ((Map.Entry) it.next()).getValue()).c()).notifyProcessDied(i, i2, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExpandFractionNoAnimAfter(Bundle bundle) {
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            F.N.w(pluginContext).p = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExpandFractionNoAnimBefore(Bundle bundle) {
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            F.N.w(pluginContext).p = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPanelExpandFractionChange(Bundle bundle) {
        final float f = bundle.getFloat(PARAM_PANEL_EXPAND_FRACTION, 0.0f);
        int i = bundle.getInt(PARAM_PANEL_EXPAND_FROM, 0);
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            Intrinsics.checkNotNullParameter("Base", "tag");
            Intrinsics.checkNotNullParameter(TAG, "subTag");
            if (com.oplus.systemui.plugins.common.config.b.d.q().c && F2.Q(com.oplus.systemui.plugins.common.util.q.b, "Base")) {
                Log.d("PluginSeedling--".concat("Base"), TAG + "-->" + onPanelExpandFractionChange$lambda$7$lambda$6(f));
            }
            final F fW = F.N.w(pluginContext);
            if (AbstractC0748b.a()) {
                Float f2 = (Float) ((Map) fW.c.getValue()).get(Integer.valueOf(i));
                if (f2 != null) {
                    float fFloatValue = f2.floatValue();
                    boolean z = fW.n;
                    boolean z2 = f >= fFloatValue;
                    fW.n = z2;
                    if (!z2 || z) {
                        if (!z2 && z && !A.s()) {
                            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = i.a;
                            String strB = i.b();
                            if (!Intrinsics.areEqual(strB, "CARD_STATE_AUTO") && !Intrinsics.areEqual(strB, "INSTANT_CARD_STATE")) {
                                if (fW.u()) {
                                    com.oplus.systemui.plugins.common.util.q.D("Capsule", "BaseCapsuleContainerViewModel", "disallowShrink: capsule is shown, no need to shrink!", 8);
                                } else {
                                    fW.C();
                                }
                            }
                        }
                    } else if (A.s()) {
                        com.oplus.systemui.plugins.common.util.q.d("Capsule", "BaseCapsuleContainerViewModel", "disallowExpand by keyguard show", null, 8);
                    } else {
                        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = i.a;
                        final String strB2 = i.b();
                        com.oplus.systemui.plugins.common.util.q.C("Capsule", "BaseCapsuleContainerViewModel", new com.oplus.systemui.plugins.common.util.e() { // from class: com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.j
                            @Override // com.oplus.systemui.plugins.common.util.e
                            public final String B() {
                                F f3 = fW;
                                return "isPanelExpandFractionNoAnim=" + f3.p + " lastFraction=" + f3.o + " expandFraction=" + f + " currentState=" + strB2;
                            }
                        });
                        if (!fW.p || fW.o > 0.001f || f != 1.0f || !Intrinsics.areEqual(strB2, "CARD_STATE_AUTO")) {
                            fW.B();
                        }
                    }
                    fW.o = f;
                } else {
                    com.oplus.systemui.plugins.common.util.q.D("Capsule", "BaseCapsuleContainerViewModel", "onPanelExpandFractionChange: wrong branch! " + f + " " + i, 8);
                }
            }
            com.oplus.systemui.plugins.seedling.state.q.i.B().c.d = Jc.d(f, 0.0f, 1.0f);
        }
    }

    private static final String onPanelExpandFractionChange$lambda$7$lambda$6(float f) {
        return "onPanelExpandFractionChange: fraction=" + f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeamlessCollapseEnd(Bundle bundle) {
        Context pluginContext = getPluginContext();
        if (pluginContext != null) {
            F.N.w(pluginContext);
            Object obj = m.c;
            m mVarW = com.heytap.log.strategy.f.w();
            if (mVarW != null) {
                mVarW.a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeamlessExpandStart(Bundle bundle) {
        Context pluginContext = getPluginContext();
        if (pluginContext == null || F.N.w(pluginContext).t()) {
            return;
        }
        Object obj = m.c;
        m mVarW = com.heytap.log.strategy.f.w();
        if (mVarW != null) {
            mVarW.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWindowVisibleStateChanged(Bundle bundle) {
        int i = bundle.getInt(PARAM_WINDOW_VISIBLE_STATE, -1);
        com.oplus.systemui.plugins.common.util.q.d("Base", TAG, Ui.h(i, "onWindowVisibleStateChanged: windowVisibleState="), null, 8);
        if (i != -1) {
            com.oplus.systemui.plugins.seedling.state.q qVarB = com.oplus.systemui.plugins.seedling.state.q.i.B();
            com.oplus.systemui.plugins.common.util.q.d("Base", "SysUiStateHelper", Ui.h(i, "onStatusBarWindowStateChanged: windowVisibleState "), null, 8);
            com.oplus.systemui.plugins.baseservice.g gVar = qVarB.c;
            if (i != gVar.g) {
                gVar.g = i;
                Iterator it = qVarB.e.iterator();
                while (it.hasNext()) {
                    ((com.oplus.systemui.plugins.seedling.state.f) it.next()).f(i);
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void dump(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("StateChangeHandler  state: ");
        pw.println("\tprocessors: " + getProcessors());
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public String getProcessorKey() {
        return StatisticsTrackUtil.KEY_STATE;
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public HandlerBase init(Context hostContext, Context pluginContext) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        setPluginAvailable(new PluginCheckAvailable(TAG));
        return super.init(hostContext, pluginContext);
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void register() {
        HashMap<String, Function1<Bundle, Object>> processors = getProcessors();
        processors.put("onShowHeadsUpNotification", new StateChangeHandler$register$1$1(this));
        processors.put("onFrontAppSwitched", new StateChangeHandler$register$1$2(this));
        processors.put("onAodRegister", new StateChangeHandler$register$1$3(this));
        processors.put("onAodUnRegister", new StateChangeHandler$register$1$4(this));
        processors.put("onProcessDied", new StateChangeHandler$register$1$5(this));
        processors.put(KEY_STATE_ON_OVERVIEW_PROXY_SERVICE_INIT, new StateChangeHandler$register$1$6(this));
        processors.put("notifyAppTransition", new StateChangeHandler$register$1$7(this));
        processors.put("onHoleRectChanged", new StateChangeHandler$register$1$8(this));
        processors.put("onUserIdChanged", new StateChangeHandler$register$1$9(this));
        processors.put(KEY_STATE_ON_WINDOW_VISIBLE_STATE_CHANGED, new StateChangeHandler$register$1$10(this));
        processors.put(KEY_AOD_UI_STATE_CHANGE, new StateChangeHandler$register$1$11(this));
        processors.put(KEY_PANORAMIC_AOD_STATE_CHANGE, new StateChangeHandler$register$1$12(this));
        processors.put(KEY_ON_PANEL_EXPAND_FRACTION_CHANGE, new StateChangeHandler$register$1$13(this));
        processors.put(KEY_ON_EXPAND_FRACTION_NO_ANIM_BEFORE, new StateChangeHandler$register$1$14(this));
        processors.put(KEY_ON_EXPAND_FRACTION_NO_ANIM_AFTER, new StateChangeHandler$register$1$15(this));
        processors.put(KEY_ON_SEAMLESS_EXPAND_START, new StateChangeHandler$register$1$16(this));
        processors.put(KEY_ON_SEAMLESS_COLLAPSE_END, new StateChangeHandler$register$1$17(this));
    }
}
