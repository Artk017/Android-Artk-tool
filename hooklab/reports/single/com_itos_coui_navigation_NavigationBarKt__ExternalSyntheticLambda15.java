package com.itos.coui.navigation;

import android.app.StatusBarManager;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.TabKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.tracing.Trace;
import com.drake.net.scope.AndroidScope;
import com.google.flatbuffers.Utf8Safe;
import com.highcapable.kavaref.KavaRef;
import com.highcapable.kavaref.condition.MethodCondition;
import com.highcapable.kavaref.platform.MethodAccessor;
import com.highcapable.kavaref.resolver.MethodResolver;
import com.highcapable.yukihookapi.hook.log.YLog;
import com.itos.coui.topappbar.CouiCollapsingAppBarState;
import com.luckyzyx.luckytool.R;
import com.luckyzyx.luckytool.data.AppInfo;
import com.luckyzyx.luckytool.hook.hookers.HookSystemUIAutoStart;
import com.luckyzyx.luckytool.hook.scopes.systemui.LockScreenChargingComponent;
import com.luckyzyx.luckytool.hook.scopes.systemui.StatusBarBatteryInfoNotify;
import com.luckyzyx.luckytool.ui.compose.FunctionRow;
import com.luckyzyx.luckytool.ui.compose.components.ChoiceRowModel;
import com.luckyzyx.luckytool.ui.compose.components.PrefRowsKt;
import com.materialkolor.score.Score;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.time.DurationUnitKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-1fb74056e19a1b970e29d08caaf20ddb5f6506987239818f1ffccbfbfeb3fd6c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NavigationBarKt$$ExternalSyntheticLambda15 implements Function2 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ NavigationBarKt$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = (byte) 19;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x03eb  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        boolean z = true;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                GapComposer gapComposer = (GapComposer) composer;
                if (gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gapComposer.startReplaceGroup(-1765566633);
                    gapComposer.end(false);
                } else {
                    gapComposer.skipToGroupEnd();
                }
                return unit;
            case 1:
                if (((MethodAccessor) obj2).method.isDefault() != ((Boolean) obj).booleanValue()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                if (((MethodAccessor) obj2).method.isDefault() == ((Boolean) obj).booleanValue()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gapComposer2.skipToGroupEnd();
                }
                return unit;
            case 4:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                GapComposer gapComposer3 = (GapComposer) composer3;
                if (!gapComposer3.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    gapComposer3.skipToGroupEnd();
                }
                return unit;
            case 5:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                GapComposer gapComposer4 = (GapComposer) composer4;
                if (!gapComposer4.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    gapComposer4.skipToGroupEnd();
                }
                return unit;
            case 6:
                CouiCollapsingAppBarState couiCollapsingAppBarState = (CouiCollapsingAppBarState) obj2;
                ((SaveableHolder) obj).getClass();
                couiCollapsingAppBarState.getClass();
                float f = couiCollapsingAppBarState.logicalOffset;
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = couiCollapsingAppBarState.rangePx$delegate;
                return DurationUnitKt.listOf((Object[]) new Float[]{Float.valueOf(f / parcelableSnapshotMutableFloatState.getFloatValue()), Float.valueOf(couiCollapsingAppBarState.restoreOffset / parcelableSnapshotMutableFloatState.getFloatValue()), Float.valueOf(couiCollapsingAppBarState.searching ? 1.0f : 0.0f)});
            case 7:
                ((Context) obj).getClass();
                ((Intent) obj2).getClass();
                HookSystemUIAutoStart.INSTANCE.getClass();
                HookSystemUIAutoStart.startAutoStartController();
                return unit;
            case 8:
                Context context = (Context) obj;
                context.getClass();
                ((Intent) obj2).getClass();
                Class<StatusBarManager> javaPrimitiveType = JvmClassMappingKt.getJavaPrimitiveType(Reflection.getOrCreateKotlinClass(StatusBarManager.class));
                StatusBarManager statusBarManager = (StatusBarManager) context.getSystemService(javaPrimitiveType != null ? javaPrimitiveType : StatusBarManager.class);
                int i = KavaRef.$r8$clinit;
                MethodCondition methodConditionMethod = Utf8Safe.resolveObject(statusBarManager).method();
                methodConditionMethod.name = "collapsePanels";
                ((MethodResolver) CollectionsKt.first(methodConditionMethod.build())).invoke(new Object[0]);
                return unit;
            case 9:
                Throwable th = (Throwable) obj2;
                ((AndroidScope) obj).getClass();
                th.getClass();
                List list = YLog.inMemoryData;
                YLog.debug$default("AutoStartService scope throw", 12, th);
                return unit;
            case 10:
                Intent intent = (Intent) obj2;
                ((Context) obj).getClass();
                intent.getClass();
                LockScreenChargingComponent.ChargingComponent.INSTANCE.getClass();
                LockScreenChargingComponent.ChargingComponent.cachedCpaWattage = intent.getIntExtra("cpa_charge_wattage", -1);
                LockScreenChargingComponent.ChargingComponent.cachedWattage = intent.getIntExtra("chargewattage", -1);
                TextView textView = (TextView) LockScreenChargingComponent.ChargingComponent.currentWattageView.get();
                if (textView != null) {
                    TextView textView2 = textView.isAttachedToWindow() ? textView : null;
                    if (textView2 != null) {
                        String strResolveWattageText = LockScreenChargingComponent.ChargingComponent.resolveWattageText(LockScreenChargingComponent.ChargingComponent.lastCpaWattage, LockScreenChargingComponent.ChargingComponent.lastWattage);
                        if (strResolveWattageText.length() > 0) {
                            textView2.setVisibility(0);
                        }
                        textView2.setText(strResolveWattageText);
                    }
                }
                return unit;
            case 11:
                Context context2 = (Context) obj;
                Intent intent2 = (Intent) obj2;
                context2.getClass();
                intent2.getClass();
                StatusBarBatteryInfoNotify.chargerTechnology = intent2.getIntExtra("chargertechnology", 0);
                StatusBarBatteryInfoNotify.chargeWattage = intent2.getIntExtra("chargewattage", 0);
                StatusBarBatteryInfoNotify.ppsMode = intent2.getIntExtra("pps_chg_mode", 0);
                StatusBarBatteryInfoNotify.chargerWattageCpa = intent2.getIntExtra("cpa_charge_wattage", 0);
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify.initInfo();
                statusBarBatteryInfoNotify.initSend(context2);
                return unit;
            case 12:
                Context context3 = (Context) obj;
                context3.getClass();
                ((Intent) obj2).getClass();
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify2 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify2.initInfo();
                statusBarBatteryInfoNotify2.initSend(context3);
                return unit;
            case 13:
                ((AndroidScope) obj).getClass();
                ((Throwable) obj2).getClass();
                return unit;
            case 14:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                GapComposer gapComposer5 = (GapComposer) composer5;
                if (gapComposer5.shouldExecute(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    PrefRowsKt.PrefRowChevron(0, gapComposer5);
                } else {
                    gapComposer5.skipToGroupEnd();
                }
                return unit;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                ((Integer) obj).getClass();
                FunctionRow functionRow = (FunctionRow) obj2;
                functionRow.getClass();
                return functionRow.pageKey;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                ((Integer) obj).getClass();
                AppInfo appInfo = (AppInfo) obj2;
                appInfo.getClass();
                return appInfo.packageName;
            case 17:
                ((Integer) obj).getClass();
                AppInfo appInfo2 = (AppInfo) obj2;
                appInfo2.getClass();
                return appInfo2.packageName;
            case 18:
                ((Integer) obj).intValue();
                ChoiceRowModel choiceRowModel = (ChoiceRowModel) obj2;
                choiceRowModel.getClass();
                return choiceRowModel.item.key;
            case 19:
                ((Integer) obj2).getClass();
                PrefRowsKt.ChoicePlaceholder(Stack.updateChangedFlags(7), (Composer) obj);
                return unit;
            case 20:
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                GapComposer gapComposer6 = (GapComposer) composer6;
                if (gapComposer6.shouldExecute(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    PrefRowsKt.m972Progress$defaultBAq54LU(null, PrefRowsKt.currentPrefStyle(gapComposer6), gapComposer6, 6, 2);
                } else {
                    gapComposer6.skipToGroupEnd();
                }
                return unit;
            case 21:
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                GapComposer gapComposer7 = (GapComposer) composer7;
                if (gapComposer7.shouldExecute(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    PrefRowsKt.m969PrefNoteB9Ufvwk(Trace.stringResource(R.string._0_resource_name_obfuscated_res_0x641000b6, gapComposer7), null, null, null, gapComposer7, 0, 14);
                } else {
                    gapComposer7.skipToGroupEnd();
                }
                return unit;
            case 22:
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                GapComposer gapComposer8 = (GapComposer) composer8;
                if (gapComposer8.shouldExecute(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    PrefRowsKt.m969PrefNoteB9Ufvwk(Trace.stringResource(R.string._0_resource_name_obfuscated_res_0x64100125, gapComposer8), null, null, null, gapComposer8, 0, 14);
                } else {
                    gapComposer8.skipToGroupEnd();
                }
                return unit;
            case 23:
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                GapComposer gapComposer9 = (GapComposer) composer9;
                if (gapComposer9.shouldExecute(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    PrefRowsKt.PrefRowChevron(0, gapComposer9);
                } else {
                    gapComposer9.skipToGroupEnd();
                }
                return unit;
            case 24:
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                GapComposer gapComposer10 = (GapComposer) composer10;
                if (gapComposer10.shouldExecute(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    PrefRowsKt.PrefRowChevron(0, gapComposer10);
                } else {
                    gapComposer10.skipToGroupEnd();
                }
                return unit;
            case 25:
                Composer composer11 = (Composer) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                GapComposer gapComposer11 = (GapComposer) composer11;
                if (!gapComposer11.shouldExecute(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    gapComposer11.skipToGroupEnd();
                }
                return unit;
            case 26:
                Composer composer12 = (Composer) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                GapComposer gapComposer12 = (GapComposer) composer12;
                if (gapComposer12.shouldExecute(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    Score.CouiBadge(null, 1, gapComposer12, 48);
                } else {
                    gapComposer12.skipToGroupEnd();
                }
                return unit;
            case 27:
                Composer composer13 = (Composer) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                GapComposer gapComposer13 = (GapComposer) composer13;
                if (!gapComposer13.shouldExecute(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    gapComposer13.skipToGroupEnd();
                }
                return unit;
            case 28:
                Composer composer14 = (Composer) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                GapComposer gapComposer14 = (GapComposer) composer14;
                if (!gapComposer14.shouldExecute(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    gapComposer14.skipToGroupEnd();
                }
                return unit;
            default:
                Composer composer15 = (Composer) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                GapComposer gapComposer15 = (GapComposer) composer15;
                if (gapComposer15.shouldExecute(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                    TabKt.m364BadgeeopBjH0(null, ((MaterialTheme$Values) gapComposer15.consume(staticProvidableCompositionLocal)).colorScheme.primary, ((MaterialTheme$Values) gapComposer15.consume(staticProvidableCompositionLocal)).colorScheme.onPrimary, PrefRowsKt.f16lambda$1909183016, gapComposer15, 3072);
                } else {
                    gapComposer15.skipToGroupEnd();
                }
                return unit;
        }
    }

    public /* synthetic */ NavigationBarKt$$ExternalSyntheticLambda15(byte b) {
        this.$r8$classId = b;
    }
}
