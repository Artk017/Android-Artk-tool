package com.oplus.pantanal.seedling.bean;

import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.utrace.lib.PackageNames;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes3.dex */
public enum SeedlingHostEnum {
    Unknown(-1, "未知的，无效的入口", ""),
    Assistant(1, "负一屏", "com.coloros.assistantscreen"),
    Launcher(2, "桌面", "com.android.launcher"),
    AOD(4, "息屏显示", "com.oplus.aod"),
    StatusBar(8, "状态栏", "com.android.systemui"),
    Notification(16, "通知中心", "com.android.systemui"),
    LockScreen(64, "锁屏", "com.android.systemui"),
    Voice(128, "语音播报", "com.oplus.pantanal.ums"),
    SecondaryLockScreen(256, "副屏-锁屏", PackageNames.SECONDARY_HOME),
    SecondaryNotification(512, "副屏-通知中心", PackageNames.SECONDARY_HOME),
    SecondaryLauncher(1024, "副屏-桌面", PackageNames.SECONDARY_HOME),
    Watch(2048, "手表", "com.heytap.health"),
    CarLauncher(4096, "车机桌面", "com.oplus.ocar"),
    Calendar(8192, "日历", "com.coloros.calendar"),
    SpeechAssistant(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, "小布助手", "com.heytap.speechassist"),
    FullSearch(32768, "全局搜索", "com.heytap.quicksearchbox"),
    AIFlow(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, "AI简报", "com.oplus.pantanal.ums"),
    SeedlingHostAPP(Integer.MIN_VALUE, "模拟入口", Constants.PKG_NAME_SEEDLING_HOST_APP);

    private final String desc;
    private final int hostId;
    private final String pkg;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SeedlingHostEnum.values().length];
            try {
                iArr[SeedlingHostEnum.AOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SeedlingHostEnum.StatusBar.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SeedlingHostEnum.Notification.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SeedlingHostEnum.LockScreen.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SeedlingHostEnum.Assistant.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SeedlingHostEnum.Launcher.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SeedlingHostEnum.SecondaryLockScreen.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SeedlingHostEnum.SecondaryNotification.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SeedlingHostEnum.FullSearch.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SeedlingHostEnum.AIFlow.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SeedlingHostEnum.SeedlingHostAPP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    SeedlingHostEnum(int i, String str, String str2) {
        this.hostId = i;
        this.desc = str;
        this.pkg = str2;
    }

    public static final SeedlingHostEnum create(int i) {
        return Companion.create(i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getHostId() {
        return this.hostId;
    }

    public final String getHostPkgName$seedling_support_manualRelease() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return "com.android.systemui";
            case 5:
                return "com.coloros.assistantscreen";
            case 6:
                return "com.android.systemui";
            case 7:
            case 8:
                return Constants.PROVIDER_AUTHORITY_SECONDARY_HOME;
            case 9:
                return "com.heytap.quicksearchbox";
            case 10:
                return "com.oplus.pantanal.ums";
            case 11:
                return Constants.PKG_NAME_SEEDLING_HOST_APP;
            default:
                return "";
        }
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getProviderAuthority$seedling_support_manualRelease() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return Constants.PROVIDER_AUTHORITY_SYSTEM_UI;
            case 5:
                return Constants.PROVIDER_AUTHORITY_ASSISTANT_SCREEN;
            case 6:
                return Constants.PROVIDER_AUTHORITY_LAUNCHER;
            case 7:
            case 8:
                return Constants.PROVIDER_AUTHORITY_SECONDARY_HOME;
            case 9:
                return Constants.PROVIDER_AUTHORITY_FULL_SEARCH;
            case 10:
                return Constants.PROVIDER_AUTHORITY_AI_FLOW;
            case 11:
                return Constants.PROVIDER_AUTHORITY_SEEDLING_HOST_APP;
            default:
                return "";
        }
    }

    public final boolean isSupportHost() {
        return Unknown != this;
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SeedlingHostEnum create(int i) {
            SeedlingHostEnum seedlingHostEnum = SeedlingHostEnum.Assistant;
            if (i == seedlingHostEnum.getHostId()) {
                return seedlingHostEnum;
            }
            SeedlingHostEnum seedlingHostEnum2 = SeedlingHostEnum.Launcher;
            if (i == seedlingHostEnum2.getHostId()) {
                return seedlingHostEnum2;
            }
            SeedlingHostEnum seedlingHostEnum3 = SeedlingHostEnum.AOD;
            if (i == seedlingHostEnum3.getHostId()) {
                return seedlingHostEnum3;
            }
            SeedlingHostEnum seedlingHostEnum4 = SeedlingHostEnum.Notification;
            if (i == seedlingHostEnum4.getHostId()) {
                return seedlingHostEnum4;
            }
            SeedlingHostEnum seedlingHostEnum5 = SeedlingHostEnum.StatusBar;
            if (i == seedlingHostEnum5.getHostId()) {
                return seedlingHostEnum5;
            }
            SeedlingHostEnum seedlingHostEnum6 = SeedlingHostEnum.LockScreen;
            if (i == seedlingHostEnum6.getHostId()) {
                return seedlingHostEnum6;
            }
            SeedlingHostEnum seedlingHostEnum7 = SeedlingHostEnum.Voice;
            if (i == seedlingHostEnum7.getHostId()) {
                return seedlingHostEnum7;
            }
            SeedlingHostEnum seedlingHostEnum8 = SeedlingHostEnum.SecondaryLockScreen;
            if (i == seedlingHostEnum8.getHostId()) {
                return seedlingHostEnum8;
            }
            SeedlingHostEnum seedlingHostEnum9 = SeedlingHostEnum.SecondaryNotification;
            if (i == seedlingHostEnum9.getHostId()) {
                return seedlingHostEnum9;
            }
            SeedlingHostEnum seedlingHostEnum10 = SeedlingHostEnum.SecondaryLauncher;
            if (i == seedlingHostEnum10.getHostId()) {
                return seedlingHostEnum10;
            }
            SeedlingHostEnum seedlingHostEnum11 = SeedlingHostEnum.Watch;
            if (i == seedlingHostEnum11.getHostId()) {
                return seedlingHostEnum11;
            }
            SeedlingHostEnum seedlingHostEnum12 = SeedlingHostEnum.CarLauncher;
            if (i == seedlingHostEnum12.getHostId()) {
                return seedlingHostEnum12;
            }
            SeedlingHostEnum seedlingHostEnum13 = SeedlingHostEnum.Calendar;
            if (i == seedlingHostEnum13.getHostId()) {
                return seedlingHostEnum13;
            }
            SeedlingHostEnum seedlingHostEnum14 = SeedlingHostEnum.SpeechAssistant;
            if (i == seedlingHostEnum14.getHostId()) {
                return seedlingHostEnum14;
            }
            SeedlingHostEnum seedlingHostEnum15 = SeedlingHostEnum.FullSearch;
            if (i == seedlingHostEnum15.getHostId()) {
                return seedlingHostEnum15;
            }
            SeedlingHostEnum seedlingHostEnum16 = SeedlingHostEnum.AIFlow;
            if (i == seedlingHostEnum16.getHostId()) {
                return seedlingHostEnum16;
            }
            SeedlingHostEnum seedlingHostEnum17 = SeedlingHostEnum.SeedlingHostAPP;
            return i == seedlingHostEnum17.getHostId() ? seedlingHostEnum17 : SeedlingHostEnum.Unknown;
        }

        private Companion() {
        }
    }
}
