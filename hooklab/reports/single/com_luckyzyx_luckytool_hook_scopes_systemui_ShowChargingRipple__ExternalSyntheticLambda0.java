package com.luckyzyx.luckytool.hook.scopes.systemui;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment$$ExternalSyntheticLambda18;
import com.google.flatbuffers.Utf8Safe;
import com.highcapable.kavaref.KavaRef;
import com.highcapable.kavaref.condition.FieldCondition;
import com.highcapable.kavaref.condition.MethodCondition;
import com.highcapable.kavaref.resolver.FieldResolver;
import com.highcapable.kavaref.resolver.MethodResolver;
import com.highcapable.yukihookapi.hook.log.YLog;
import com.highcapable.yukihookapi.hook.param.HookChain;
import com.highcapable.yukihookapi.hook.param.HookParam;
import com.highcapable.yukihookapi.hook.param.PackageParam;
import com.itos.coui.navigation.NavigationBarKt$$ExternalSyntheticLambda15;
import com.materialkolor.ktx.ColorSchemeKt$$ExternalSyntheticOutline0;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-1fb74056e19a1b970e29d08caaf20ddb5f6506987239818f1ffccbfbfeb3fd6c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShowChargingRipple$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ShowManualLockButtonPowerMenu showManualLockButtonPowerMenu;
        Boolean manuallyLockedStatus;
        ShowManualLockButtonPowerMenu showManualLockButtonPowerMenu2;
        Boolean manuallyLockedStatus2;
        ShowManualLockButtonPowerMenu showManualLockButtonPowerMenu3;
        Boolean manuallyLockedStatus3;
        ShowManualLockButtonPowerMenu showManualLockButtonPowerMenu4;
        Boolean manuallyLockedStatus4;
        Object failure;
        Object obj2 = null;
        switch (this.$r8$classId) {
            case 0:
                ((HookChain) obj).getClass();
                return Boolean.TRUE;
            case 1:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(str, "isZoom", false));
            case 2:
                ((HookChain) obj).getClass();
                return Boolean.TRUE;
            case 3:
                ((HookChain) obj).getClass();
                return Boolean.TRUE;
            case 4:
                ((HookChain) obj).getClass();
                return null;
            case 5:
                ((HookChain) obj).getClass();
                return null;
            case 6:
                ((HookChain) obj).getClass();
                return null;
            case 7:
                HookParam hookParam = (HookParam) obj;
                hookParam.getClass();
                hookParam.firstArg().set(Boolean.FALSE);
                return Unit.INSTANCE;
            case 8:
                HookParam hookParam2 = (HookParam) obj;
                hookParam2.getClass();
                ((View) hookParam2.getInstance()).setVisibility(8);
                return Unit.INSTANCE;
            case 9:
                String str2 = (String) obj;
                return ColorSchemeKt$$ExternalSyntheticOutline0.m(str2, str2, "onUsbConnected", false);
            case 10:
            case 11:
                String str3 = (String) obj;
                return ColorSchemeKt$$ExternalSyntheticOutline0.m(str3, str3, "NeedShowUsbDialog", true);
            case 12:
                Unit unit = Unit.INSTANCE;
                ((HookParam) obj).getClass();
                ClassLoader hostClassLoader = ShowManualLockButtonPowerMenu.ManualLockButton.INSTANCE.getHostClassLoader();
                hostClassLoader.getClass();
                Class clsCreate$default = BundleKt.create$default("com.oplusos.systemui.common.feature.FlavorOneFeatureOption", hostClassLoader, 2);
                int i = KavaRef.$r8$clinit;
                MethodCondition methodConditionMethod = Utf8Safe.resolveClass(clsCreate$default).method();
                methodConditionMethod.name = "isFlavorOneDevice";
                MethodResolver methodResolver = (MethodResolver) CollectionsKt.first(methodConditionMethod.build());
                if (Build.VERSION.SDK_INT >= 34) {
                    FieldCondition fieldConditionField = Utf8Safe.resolveClass(clsCreate$default).field();
                    fieldConditionField.name = "INSTANCE";
                    obj2 = ((FieldResolver) CollectionsKt.first(fieldConditionField.build())).get();
                }
                methodResolver.checkAndSetInstance(obj2);
                if (!Intrinsics.areEqual((Boolean) methodResolver.invoke(Arrays.copyOf(new Object[0], 0)), Boolean.TRUE) && (manuallyLockedStatus = (showManualLockButtonPowerMenu = ShowManualLockButtonPowerMenu.INSTANCE).getManuallyLockedStatus()) != null && manuallyLockedStatus.booleanValue()) {
                    showManualLockButtonPowerMenu.setManuallyLockedStatus();
                }
                return unit;
            case 13:
                HookParam hookParam3 = (HookParam) obj;
                Unit unit2 = Unit.INSTANCE;
                hookParam3.getClass();
                ClassLoader hostClassLoader2 = ShowManualLockButtonPowerMenu.ManualLockButton.INSTANCE.getHostClassLoader();
                hostClassLoader2.getClass();
                Class clsCreate$default2 = BundleKt.create$default("com.oplusos.systemui.common.feature.FlavorOneFeatureOption", hostClassLoader2, 2);
                int i2 = KavaRef.$r8$clinit;
                MethodCondition methodConditionMethod2 = Utf8Safe.resolveClass(clsCreate$default2).method();
                methodConditionMethod2.name = "isFlavorOneDevice";
                MethodResolver methodResolver2 = (MethodResolver) CollectionsKt.first(methodConditionMethod2.build());
                if (Build.VERSION.SDK_INT >= 34) {
                    FieldCondition fieldConditionField2 = Utf8Safe.resolveClass(clsCreate$default2).field();
                    fieldConditionField2.name = "INSTANCE";
                    obj2 = ((FieldResolver) CollectionsKt.first(fieldConditionField2.build())).get();
                }
                methodResolver2.checkAndSetInstance(obj2);
                if (!Intrinsics.areEqual((Boolean) methodResolver2.invoke(Arrays.copyOf(new Object[0], 0)), Boolean.TRUE) && (manuallyLockedStatus2 = (showManualLockButtonPowerMenu2 = ShowManualLockButtonPowerMenu.INSTANCE).getManuallyLockedStatus()) != null) {
                    boolean zBooleanValue = manuallyLockedStatus2.booleanValue();
                    Boolean bool = (Boolean) hookParam3.firstArg().get();
                    if ((bool != null ? bool.booleanValue() : false) && zBooleanValue) {
                        showManualLockButtonPowerMenu2.setManuallyLockedStatus();
                    }
                }
                return unit2;
            case 14:
                Unit unit3 = Unit.INSTANCE;
                ((HookParam) obj).getClass();
                ClassLoader hostClassLoader3 = ShowManualLockButtonPowerMenu.ManualLockButtonV14.INSTANCE.getHostClassLoader();
                hostClassLoader3.getClass();
                Class clsCreate$default3 = BundleKt.create$default("com.oplusos.systemui.common.feature.FlavorOneFeatureOption", hostClassLoader3, 2);
                int i3 = KavaRef.$r8$clinit;
                MethodCondition methodConditionMethod3 = Utf8Safe.resolveClass(clsCreate$default3).method();
                methodConditionMethod3.name = "isFlavorOneDevice";
                MethodResolver methodResolver3 = (MethodResolver) CollectionsKt.first(methodConditionMethod3.build());
                if (Build.VERSION.SDK_INT >= 34) {
                    FieldCondition fieldConditionField3 = Utf8Safe.resolveClass(clsCreate$default3).field();
                    fieldConditionField3.name = "INSTANCE";
                    obj2 = ((FieldResolver) CollectionsKt.first(fieldConditionField3.build())).get();
                }
                methodResolver3.checkAndSetInstance(obj2);
                if (!Intrinsics.areEqual((Boolean) methodResolver3.invoke(Arrays.copyOf(new Object[0], 0)), Boolean.TRUE) && (manuallyLockedStatus3 = (showManualLockButtonPowerMenu3 = ShowManualLockButtonPowerMenu.INSTANCE).getManuallyLockedStatus()) != null && manuallyLockedStatus3.booleanValue()) {
                    showManualLockButtonPowerMenu3.setManuallyLockedStatus();
                }
                return unit3;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                HookParam hookParam4 = (HookParam) obj;
                Unit unit4 = Unit.INSTANCE;
                hookParam4.getClass();
                ClassLoader hostClassLoader4 = ShowManualLockButtonPowerMenu.ManualLockButtonV14.INSTANCE.getHostClassLoader();
                hostClassLoader4.getClass();
                Class clsCreate$default4 = BundleKt.create$default("com.oplusos.systemui.common.feature.FlavorOneFeatureOption", hostClassLoader4, 2);
                int i4 = KavaRef.$r8$clinit;
                MethodCondition methodConditionMethod4 = Utf8Safe.resolveClass(clsCreate$default4).method();
                methodConditionMethod4.name = "isFlavorOneDevice";
                MethodResolver methodResolver4 = (MethodResolver) CollectionsKt.first(methodConditionMethod4.build());
                if (Build.VERSION.SDK_INT >= 34) {
                    FieldCondition fieldConditionField4 = Utf8Safe.resolveClass(clsCreate$default4).field();
                    fieldConditionField4.name = "INSTANCE";
                    obj2 = ((FieldResolver) CollectionsKt.first(fieldConditionField4.build())).get();
                }
                methodResolver4.checkAndSetInstance(obj2);
                if (!Intrinsics.areEqual((Boolean) methodResolver4.invoke(Arrays.copyOf(new Object[0], 0)), Boolean.TRUE) && (manuallyLockedStatus4 = (showManualLockButtonPowerMenu4 = ShowManualLockButtonPowerMenu.INSTANCE).getManuallyLockedStatus()) != null) {
                    boolean zBooleanValue2 = manuallyLockedStatus4.booleanValue();
                    Boolean bool2 = (Boolean) hookParam4.firstArg().get();
                    if ((bool2 != null ? bool2.booleanValue() : false) && zBooleanValue2) {
                        showManualLockButtonPowerMenu4.setManuallyLockedStatus();
                    }
                }
                return unit4;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                String str4 = (String) obj;
                str4.getClass();
                StatusBarBatteryInfoNotify.displayMode = str4;
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify.getClass();
                statusBarBatteryInfoNotify.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 17:
                StatusBarBatteryInfoNotify.showChargerInfo = ((Boolean) obj).booleanValue();
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify2 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify2.getClass();
                statusBarBatteryInfoNotify2.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 18:
                StatusBarBatteryInfoNotify.showUpdateTime = ((Boolean) obj).booleanValue();
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify3 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify3.getClass();
                statusBarBatteryInfoNotify3.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 19:
                String str5 = (String) obj;
                str5.getClass();
                StatusBarBatteryInfoNotify.showVolMode = str5;
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify4 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify4.getClass();
                statusBarBatteryInfoNotify4.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 20:
                StatusBarBatteryInfoNotify.isHealth = ((Boolean) obj).booleanValue();
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify5 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify5.getClass();
                statusBarBatteryInfoNotify5.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 21:
                StatusBarBatteryInfoNotify.isPositive = ((Boolean) obj).booleanValue();
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify6 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify6.getClass();
                statusBarBatteryInfoNotify6.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 22:
                StatusBarBatteryInfoNotify.isSimple = ((Boolean) obj).booleanValue();
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify7 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify7.getClass();
                statusBarBatteryInfoNotify7.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 23:
                StatusBarBatteryInfoNotify.fontSize = ((Integer) obj).intValue();
                StatusBarBatteryInfoNotify statusBarBatteryInfoNotify8 = StatusBarBatteryInfoNotify.INSTANCE;
                statusBarBatteryInfoNotify8.getClass();
                statusBarBatteryInfoNotify8.initSend(PackageParam.getHostApplication());
                return Unit.INSTANCE;
            case 24:
                PackageParam.AppLifecycle appLifecycle = (PackageParam.AppLifecycle) obj;
                appLifecycle.getClass();
                PackageParam.AppLifecycle.registerReceiver$default(appLifecycle, new String[]{"android.intent.action.BATTERY_CHANGED"}, new NavigationBarKt$$ExternalSyntheticLambda15((byte) 12));
                PackageParam.AppLifecycle.registerReceiver$default(appLifecycle, new String[]{"android.intent.action.ADDITIONAL_BATTERY_CHANGED"}, new NavigationBarKt$$ExternalSyntheticLambda15((byte) 11));
                return Unit.INSTANCE;
            case 25:
                String str6 = (String) obj;
                str6.getClass();
                return Boolean.valueOf(ArraysKt.toSet(new String[]{"bind$initView", "updateText", "bind$updateOldHorizontal", "bind$updateOldHorizontalViewContent", "bind$updatePercentOutView", "bind$updateBatteryIconStyle"}).contains(str6));
            case 26:
                HookParam hookParam5 = (HookParam) obj;
                hookParam5.getClass();
                StatusBarIconOrder.iconController = hookParam5.getInstance();
                return Unit.INSTANCE;
            case 27:
                HookParam hookParam6 = (HookParam) obj;
                hookParam6.getClass();
                StatusBarIconOrder.iconController = hookParam6.getInstance();
                return Unit.INSTANCE;
            case 28:
                HookParam hookParam7 = (HookParam) obj;
                hookParam7.getClass();
                Object snapshotFlowManagerImpl = hookParam7.getInstance();
                StatusBarIconOrder.iconList = snapshotFlowManagerImpl;
                StatusBarIconOrder.INSTANCE.getClass();
                StatusBarIconOrder.defaultOrder = StatusBarIconOrder.namesOf(snapshotFlowManagerImpl);
                StatusBarIconOrder.applyOrder(snapshotFlowManagerImpl);
                return Unit.INSTANCE;
            default:
                HookParam hookParam8 = (HookParam) obj;
                Unit unit5 = Unit.INSTANCE;
                hookParam8.getClass();
                StatusBarIconOrder.statusBarView = (View) hookParam8.getInstance();
                try {
                    StatusBarIconOrder.INSTANCE.applyZones(false);
                    failure = unit5;
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                Throwable thM1077exceptionOrNullimpl = Result.m1077exceptionOrNullimpl(failure);
                if (thM1077exceptionOrNullimpl != null) {
                    List list = YLog.inMemoryData;
                    YLog.debug$default("StatusBarIconOrder: layout apply failed -> " + thM1077exceptionOrNullimpl, 14, null);
                }
                new Handler(Looper.getMainLooper()).post(new Fragment$$ExternalSyntheticLambda18((byte) 9));
                return unit5;
        }
    }
}
