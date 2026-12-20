package com.luckyzyx.luckytool.hook.hookers;

import android.os.Build;
import com.highcapable.yukihookapi.hook.entity.YukiBaseHooker;
import com.highcapable.yukihookapi.hook.param.PackageParam;
import com.itos.coui.menu.MenuKt$$ExternalSyntheticLambda7;
import com.luckyzyx.luckytool.hook.globals.HookGlobalFeatureConfig;
import com.luckyzyx.luckytool.hook.scopes.battery.DisplayModuleCalculatesBatteryHealthData;
import com.luckyzyx.luckytool.hook.scopes.battery.KeepGoogleServicesNetwork;
import java.io.IOException;
import kotlin.io.CloseableKt;
import org.luckypray.dexkit.DexKitBridge;

/* JADX INFO: compiled from: r8-map-id-1fb74056e19a1b970e29d08caaf20ddb5f6506987239818f1ffccbfbfeb3fd6c */
/* JADX INFO: loaded from: classes.dex */
public final class HookBattery extends YukiBaseHooker {
    public static final HookBattery INSTANCE = new HookBattery();

    @Override // com.highcapable.yukihookapi.hook.entity.YukiBaseHooker
    public final void onHook() throws IOException {
        HookGlobalFeatureConfig.INSTANCE.bindTo$yukihook_core(this);
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            try {
                String str = getAppInfo().sourceDir;
                str.getClass();
                System.loadLibrary("dexkit");
                new DexKitBridge(str).close();
            } catch (UnsatisfiedLinkError unused) {
                return;
            }
        }
        String str2 = getAppInfo().sourceDir;
        str2.getClass();
        MenuKt$$ExternalSyntheticLambda7 menuKt$$ExternalSyntheticLambda7 = new MenuKt$$ExternalSyntheticLambda7((byte) 21);
        System.loadLibrary("dexkit");
        DexKitBridge dexKitBridge = new DexKitBridge(str2);
        try {
            menuKt$$ExternalSyntheticLambda7.invoke(dexKitBridge);
            dexKitBridge.close();
            if (PackageParam.preferences("ModulePrefs").getBoolean("keep_google_services_network", false)) {
                KeepGoogleServicesNetwork.INSTANCE.bindTo$yukihook_core(this);
            }
            if (!PackageParam.preferences("ModulePrefs").getBoolean("open_battery_health", false) || i < 33) {
                return;
            }
            DisplayModuleCalculatesBatteryHealthData.INSTANCE.bindTo$yukihook_core(this);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(dexKitBridge, th);
                throw th2;
            }
        }
    }
}
