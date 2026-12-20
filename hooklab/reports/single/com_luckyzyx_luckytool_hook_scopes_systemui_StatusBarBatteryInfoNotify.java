package com.luckyzyx.luckytool.hook.scopes.systemui;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.SystemProperties;
import android.widget.RemoteViews;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.os.BundleKt;
import com.drake.net.request.Method$EnumUnboxingLocalUtility;
import com.google.flatbuffers.Utf8Safe;
import com.highcapable.betterandroid.ui.component.notification.NotificationBuilder;
import com.highcapable.betterandroid.ui.component.notification.factory.NotificationUtils;
import com.highcapable.betterandroid.ui.component.notification.type.NotificationImportance;
import com.highcapable.yukihookapi.hook.entity.YukiBaseHooker;
import com.highcapable.yukihookapi.hook.log.YLog;
import com.highcapable.yukihookapi.hook.param.PackageParam;
import com.highcapable.yukihookapi.hook.xposed.bridge.resources.ModuleResources;
import com.highcapable.yukihookapi.hook.xposed.channel.lifecycle.ChannelLifecycle;
import com.itos.coui.menu.MenuKt$$ExternalSyntheticLambda21;
import com.luckyzyx.luckytool.R;
import com.luckyzyx.luckytool.utils.DevicesConfigUtils;
import com.luckyzyx.luckytool.utils.LogUtils;
import com.oplus.os.OplusBuild;
import io.noties.markwon.MarkwonBuilderImpl;
import io.noties.markwon.MarkwonConfiguration;
import java.io.StringReader;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Set;
import kotlin.Pair;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsignedKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationUnitKt;
import okhttp3.HttpUrl;
import okio.Buffer$$ExternalSyntheticBUOutline0;
import org.commonmark.parser.Parser;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1fb74056e19a1b970e29d08caaf20ddb5f6506987239818f1ffccbfbfeb3fd6c */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBarBatteryInfoNotify extends YukiBaseHooker {
    public static final MarkwonBuilderImpl channel;
    public static Properties chargeInfo;
    public static int chargeWattage;
    public static int chargerTechnology;
    public static int chargerVoltage;
    public static Integer curHealth;
    public static String displayMode;
    public static int electricCurrent;
    public static boolean isCharging;
    public static boolean isHealth;
    public static Boolean isMTKPlatform;
    public static boolean isParallelDual;
    public static boolean isPositive;
    public static boolean isSeriesDual;
    public static boolean isSimple;
    public static boolean isWireless;
    public static int level;
    public static Parser notifyPoster;
    public static Object oplusCharger;
    public static int ppsMode;
    public static boolean showChargerInfo;
    public static boolean showUpdateTime;
    public static int statusValue;
    public static double temperature;
    public static int usbFastChgType;
    public static double voltage;
    public static double voltage2;
    public static int wirelessCur;
    public static double wirelessVol;
    public static final StatusBarBatteryInfoNotify INSTANCE = new StatusBarBatteryInfoNotify();
    public static String status = HttpUrl.FRAGMENT_ENCODE_SET;
    public static String plugged = HttpUrl.FRAGMENT_ENCODE_SET;
    public static int chargerWattageCpa = -1;
    public static String chargerType = HttpUrl.FRAGMENT_ENCODE_SET;
    public static String showVolMode = "0";
    public static int fontSize = 11;

    static {
        Parser parser = new Parser("luckytool_notify", NotificationImportance.DEFAULT);
        parser.inlineParserFactory = "LuckyTool";
        parser.postProcessors = new Pair(null, null);
        channel = new MarkwonBuilderImpl(parser);
    }

    public static String formatStringInfo(String str, List list) {
        String str2 = HttpUrl.FRAGMENT_ENCODE_SET;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                DurationUnitKt.throwIndexOverflow();
                throw null;
            }
            String str3 = (String) obj;
            if (Intrinsics.areEqual(str3, "\n")) {
                str2 = ((Object) str2) + str3;
            } else if (!StringsKt.isBlank(str3)) {
                if (i > 0 && !Intrinsics.areEqual(list.get(i - 1), "\n")) {
                    str2 = ((Object) str2) + str;
                }
                str2 = ((Object) str2) + str3;
            }
            i = i2;
        }
        return str2;
    }

    public final Properties getChargeInfo$1() {
        try {
            ClassLoader hostClassLoader = getHostClassLoader();
            hostClassLoader.getClass();
            MarkwonBuilderImpl markwonBuilderImpl = new MarkwonBuilderImpl(hostClassLoader);
            Object markwonBuilderImpl2 = oplusCharger;
            if (markwonBuilderImpl2 == null) {
                markwonBuilderImpl2 = markwonBuilderImpl.getInstance();
                oplusCharger = markwonBuilderImpl2;
            }
            String strQueryChargeInfo = markwonBuilderImpl.queryChargeInfo(markwonBuilderImpl2);
            if (strQueryChargeInfo == null) {
                strQueryChargeInfo = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            Properties properties = new Properties();
            if (!StringsKt.isBlank(strQueryChargeInfo)) {
                properties.load(new StringReader(strQueryChargeInfo));
            }
            return properties;
        } catch (Exception e) {
            List list = YLog.inMemoryData;
            YLog.error$default("StatusBarBatteryInfoNotify -> getChargeInfo", 12, e);
            return new Properties();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c1 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01cf A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01db A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01df A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ef A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01f9 A[Catch: Exception -> 0x0266, TRY_LEAVE, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0209 A[Catch: Exception -> 0x0266, TRY_ENTER, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x021c A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0221 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0225 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0229 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0232 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0236 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x023a A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x023e A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0242 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x018d A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0199 A[Catch: Exception -> 0x0266, TryCatch #0 {Exception -> 0x0266, blocks: (B:2:0x0000, B:24:0x007c, B:29:0x0089, B:32:0x0091, B:52:0x00c7, B:54:0x00d3, B:56:0x00df, B:58:0x00e8, B:60:0x00f8, B:62:0x0101, B:64:0x010d, B:66:0x0117, B:68:0x0123, B:70:0x012d, B:73:0x0138, B:75:0x013e, B:77:0x014e, B:79:0x0161, B:81:0x0165, B:89:0x017e, B:93:0x0187, B:95:0x018d, B:97:0x0199, B:98:0x01b9, B:100:0x01c1, B:101:0x01cb, B:103:0x01cf, B:105:0x01db, B:107:0x01df, B:109:0x01eb, B:111:0x01ef, B:113:0x01f9, B:116:0x0209, B:120:0x0211, B:130:0x022f, B:121:0x0218, B:123:0x021c, B:129:0x022d, B:124:0x0221, B:125:0x0224, B:126:0x0225, B:128:0x0229, B:131:0x0232, B:132:0x0235, B:133:0x0236, B:134:0x0239, B:135:0x023a, B:136:0x023d, B:137:0x023e, B:138:0x0241, B:139:0x0242, B:140:0x0245, B:82:0x016c, B:83:0x016f, B:84:0x0170, B:86:0x0174, B:88:0x0178, B:90:0x0181, B:91:0x0184, B:141:0x0246, B:142:0x0249, B:143:0x024a, B:144:0x024d, B:145:0x024e, B:146:0x0251, B:147:0x0252, B:148:0x0255, B:149:0x0256, B:150:0x0259, B:151:0x025a, B:152:0x025d, B:153:0x025e, B:154:0x0261, B:35:0x009b, B:38:0x00a5, B:155:0x0262, B:156:0x0265), top: B:161:0x0000 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v76 */
    public final void initInfo() {
        char c;
        String str;
        double d;
        int intProperty;
        Properties properties;
        Boolean boolValueOf;
        Properties properties2;
        JSONObject jSONObject;
        Boolean boolValueOf2;
        Properties properties3;
        Properties properties4;
        Properties properties5;
        int intProperty2;
        double d2;
        Properties properties6;
        String string;
        try {
            Properties chargeInfo$1 = getChargeInfo$1();
            chargeInfo = chargeInfo$1;
            String intProperty3 = LogUtils.getIntProperty(chargeInfo$1, "battery_status", null);
            statusValue = intProperty3;
            StatusBarBatteryInfoNotify statusBarBatteryInfoNotify = INSTANCE;
            try {
                if (intProperty3 == 2) {
                    Utf8Safe utf8Safe = statusBarBatteryInfoNotify.module;
                    string = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000eb);
                    string.getClass();
                } else if (intProperty3 == 3) {
                    Utf8Safe utf8Safe2 = statusBarBatteryInfoNotify.module;
                    string = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000ec);
                    string.getClass();
                } else if (intProperty3 == 4) {
                    Utf8Safe utf8Safe3 = statusBarBatteryInfoNotify.module;
                    string = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000ee);
                    string.getClass();
                } else if (intProperty3 != 5) {
                    Utf8Safe utf8Safe4 = statusBarBatteryInfoNotify.module;
                    string = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000ef);
                    string.getClass();
                } else {
                    Utf8Safe utf8Safe5 = statusBarBatteryInfoNotify.module;
                    string = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000ed);
                    string.getClass();
                }
                intProperty3 = string;
            } catch (Throwable unused) {
            }
            status = intProperty3;
            int i = statusValue;
            isCharging = i == 2 || i == 5;
            Properties properties7 = chargeInfo;
            if (properties7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            if (LogUtils.getBooleanProperty(properties7, "chargerAcOnline")) {
                c = 1;
            } else if (LogUtils.getBooleanProperty(properties7, "chargerUSBOnline")) {
                c = 2;
            } else {
                c = LogUtils.getBooleanProperty(properties7, "chargerWirelessOnline") ? (char) 4 : (char) 0;
            }
            if (c == 0) {
                str = "Battery";
            } else if (c == 1) {
                str = "AC";
            } else if (c != 2) {
                str = c != 4 ? "Null" : "WIRELESS";
            } else {
                str = "USB";
            }
            plugged = str;
            isWireless = str.equals("WIRELESS");
            Properties properties8 = chargeInfo;
            if (properties8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            level = LogUtils.getIntProperty(properties8, "battery_capacity", null);
            Properties properties9 = chargeInfo;
            if (properties9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            LogUtils.getIntProperty(properties9, "sub_soc", null);
            Properties properties10 = chargeInfo;
            if (properties10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            temperature = ((double) LogUtils.getIntProperty(properties10, "battery_temp", null)) / 10.0d;
            Properties properties11 = chargeInfo;
            if (properties11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            LogUtils.getIntProperty(properties11, "battery_temp_not_plug", null);
            JSONObject jSONObject2 = DevicesConfigUtils.chargeConfig;
            Boolean boolValueOf3 = jSONObject2 != null ? Boolean.valueOf(jSONObject2.optBoolean("series_dual_battery_support")) : null;
            Boolean bool = Boolean.TRUE;
            isSeriesDual = Intrinsics.areEqual(boolValueOf3, bool);
            isParallelDual = Intrinsics.areEqual(jSONObject2 != null ? Boolean.valueOf(jSONObject2.optBoolean("parallel_dual_battery_support")) : null, bool);
            Properties properties12 = chargeInfo;
            if (properties12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            String str2 = HttpUrl.FRAGMENT_ENCODE_SET;
            String stringProperty = LogUtils.getStringProperty(properties12, "charger_type");
            if (stringProperty != null) {
                str2 = stringProperty;
            }
            chargerType = str2;
            Properties properties13 = chargeInfo;
            if (properties13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            usbFastChgType = LogUtils.getIntProperty(properties13, "usb_fast_chg_type", 0);
            Properties properties14 = chargeInfo;
            if (properties14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            voltage = ((double) LogUtils.getIntProperty(properties14, "battery_voltage_now", null)) / 1000.0d;
            if (!isSeriesDual) {
                if (isParallelDual) {
                    Properties properties15 = chargeInfo;
                    if (properties15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                        throw null;
                    }
                    intProperty = LogUtils.getIntProperty(properties15, "sub_voltage", null);
                } else {
                    d = 0.0d;
                }
                voltage2 = d;
                properties = chargeInfo;
                if (properties != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                    throw null;
                }
                chargerVoltage = LogUtils.getIntProperty(properties, "battery_charge_now", null);
                boolValueOf = isMTKPlatform;
                if (boolValueOf == null) {
                    String str3 = SystemProperties.get("ro.board.platform", "unknown");
                    str3.getClass();
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(lowerCase, "mt", false));
                    isMTKPlatform = boolValueOf;
                }
                if (boolValueOf.equals(Boolean.FALSE)) {
                    voltage /= 1000.0d;
                    voltage2 /= 1000.0d;
                }
                properties2 = chargeInfo;
                if (properties2 != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                    throw null;
                }
                electricCurrent = LogUtils.getIntProperty(properties2, "battery_current_now", null);
                if (isWireless) {
                    jSONObject = DevicesConfigUtils.wirelessChargeConfig;
                    if (jSONObject != null) {
                        boolValueOf2 = Boolean.valueOf(jSONObject.optBoolean("air_svooc_support"));
                    } else {
                        boolValueOf2 = null;
                    }
                    properties3 = chargeInfo;
                    if (properties3 != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                        throw null;
                    }
                    int intProperty4 = LogUtils.getIntProperty(properties3, "wireless_enable_tx", null);
                    properties4 = chargeInfo;
                    if (properties4 != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                        throw null;
                    }
                    wirelessCur = LogUtils.getIntProperty(properties4, "wireless_current_now", null);
                    if (Intrinsics.areEqual(boolValueOf2, bool)) {
                        if (!isWireless || intProperty4 == 2 || intProperty4 == 1) {
                            properties6 = chargeInfo;
                            if (properties6 != null) {
                                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                                throw null;
                            }
                            intProperty2 = LogUtils.getIntProperty(properties6, "wireless_voltage_now", null);
                        } else {
                            d2 = ((double) chargerVoltage) * 1.0d;
                        }
                        wirelessVol = d2;
                    }
                    properties5 = chargeInfo;
                    if (properties5 != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                        throw null;
                    }
                    intProperty2 = LogUtils.getIntProperty(properties5, "wireless_voltage_now", null);
                    d2 = ((double) intProperty2) / 1000.0d;
                    wirelessVol = d2;
                }
            }
            Properties properties16 = chargeInfo;
            if (properties16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            intProperty = LogUtils.getIntProperty(properties16, "battery_voltage_min", null);
            d = ((double) intProperty) / 1000.0d;
            voltage2 = d;
            properties = chargeInfo;
            if (properties != null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            chargerVoltage = LogUtils.getIntProperty(properties, "battery_charge_now", null);
            boolValueOf = isMTKPlatform;
            if (boolValueOf == null) {
                String str4 = SystemProperties.get("ro.board.platform", "unknown");
                str4.getClass();
                String lowerCase2 = str4.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith(lowerCase2, "mt", false));
                isMTKPlatform = boolValueOf;
            }
            if (boolValueOf.equals(Boolean.FALSE)) {
                voltage /= 1000.0d;
                voltage2 /= 1000.0d;
            }
            properties2 = chargeInfo;
            if (properties2 != null) {
                Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                throw null;
            }
            electricCurrent = LogUtils.getIntProperty(properties2, "battery_current_now", null);
            if (isWireless) {
                jSONObject = DevicesConfigUtils.wirelessChargeConfig;
                if (jSONObject != null) {
                    boolValueOf2 = Boolean.valueOf(jSONObject.optBoolean("air_svooc_support"));
                } else {
                    boolValueOf2 = null;
                }
                properties3 = chargeInfo;
                if (properties3 != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                    throw null;
                }
                int intProperty5 = LogUtils.getIntProperty(properties3, "wireless_enable_tx", null);
                properties4 = chargeInfo;
                if (properties4 != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                    throw null;
                }
                wirelessCur = LogUtils.getIntProperty(properties4, "wireless_current_now", null);
                if (Intrinsics.areEqual(boolValueOf2, bool)) {
                    if (isWireless) {
                    }
                    properties6 = chargeInfo;
                    if (properties6 != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                        throw null;
                    }
                    intProperty2 = LogUtils.getIntProperty(properties6, "wireless_voltage_now", null);
                } else {
                    properties5 = chargeInfo;
                    if (properties5 != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chargeInfo");
                        throw null;
                    }
                    intProperty2 = LogUtils.getIntProperty(properties5, "wireless_voltage_now", null);
                }
                d2 = ((double) intProperty2) / 1000.0d;
                wirelessVol = d2;
            }
        } catch (Exception e) {
            List list = YLog.inMemoryData;
            YLog.error$default("StatusBarBatteryInfoNotify -> InitInfo", 12, e);
        }
    }

    public final void initSend(Context context) {
        if (context == null || chargeInfo == null) {
            return;
        }
        String str = displayMode;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayMode");
            throw null;
        }
        if (str.equals("1")) {
            sendNotification(context, showChargerInfo && isCharging, showUpdateTime, isSimple, showVolMode);
            return;
        }
        if (!str.equals("2")) {
            Parser parser = notifyPoster;
            if (parser != null) {
                parser.cancel();
                return;
            }
            return;
        }
        if (isCharging) {
            sendNotification(context, showChargerInfo, showUpdateTime, isSimple, showVolMode);
            return;
        }
        Parser parser2 = notifyPoster;
        if (parser2 != null) {
            parser2.cancel();
        }
    }

    @Override // com.highcapable.yukihookapi.hook.entity.YukiBaseHooker
    public final void onHook() {
        displayMode = PackageParam.preferences("ModulePrefs").getString("battery_information_display_mode", "0");
        MarkwonConfiguration dataChannel = getDataChannel();
        dataChannel.register("battery_information_display_mode", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel, "battery_information_display_mode", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 16), (byte) 4));
        showChargerInfo = PackageParam.preferences("ModulePrefs").getBoolean("battery_information_show_charge_info", false);
        MarkwonConfiguration dataChannel2 = getDataChannel();
        dataChannel2.register("battery_information_show_charge_info", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel2, "battery_information_show_charge_info", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 17), (byte) 4));
        showUpdateTime = PackageParam.preferences("ModulePrefs").getBoolean("battery_information_show_update_time", false);
        MarkwonConfiguration dataChannel3 = getDataChannel();
        dataChannel3.register("battery_information_show_update_time", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel3, "battery_information_show_update_time", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 18), (byte) 4));
        showVolMode = PackageParam.preferences("ModulePrefs").getString("battery_information_voltage_display_mode", "0");
        MarkwonConfiguration dataChannel4 = getDataChannel();
        dataChannel4.register("battery_information_voltage_display_mode", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel4, "battery_information_voltage_display_mode", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 19), (byte) 4));
        isHealth = PackageParam.preferences("ModulePrefs").getBoolean("battery_information_show_battery_health", false);
        MarkwonConfiguration dataChannel5 = getDataChannel();
        dataChannel5.register("battery_information_show_battery_health", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel5, "battery_information_show_battery_health", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 20), (byte) 4));
        isPositive = PackageParam.preferences("ModulePrefs").getBoolean("battery_information_always_show_positive_current", false);
        MarkwonConfiguration dataChannel6 = getDataChannel();
        dataChannel6.register("battery_information_always_show_positive_current", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel6, "battery_information_always_show_positive_current", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 21), (byte) 4));
        isSimple = PackageParam.preferences("ModulePrefs").getBoolean("battery_information_show_simple_mode", false);
        MarkwonConfiguration dataChannel7 = getDataChannel();
        dataChannel7.register("battery_information_show_simple_mode", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel7, "battery_information_show_simple_mode", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 22), (byte) 4));
        fontSize = PackageParam.preferences("ModulePrefs").getInt("battery_information_custom_font_size", 11);
        MarkwonConfiguration dataChannel8 = getDataChannel();
        dataChannel8.register("battery_information_custom_font_size", ChannelLifecycle.Kind.VALUE, new MenuKt$$ExternalSyntheticLambda21(dataChannel8, "battery_information_custom_font_size", new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 23), (byte) 4));
        PackageParam.registerAppLifecycle$default(this, new ShowChargingRipple$$ExternalSyntheticLambda0((byte) 24));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    public final void sendNotification(Context context, boolean z, boolean z2, boolean z3, String str) {
        Object next;
        int oplusOSVERSION;
        String technologyNameOld;
        double d;
        double d2;
        int i;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        StatusBarBatteryInfoNotify statusBarBatteryInfoNotify;
        String str2;
        String strM;
        String str3;
        String string8;
        String str4;
        String strM2;
        String strM3;
        String str5;
        String strM4;
        String strM5;
        String strConcat;
        String strM6;
        String strConcat2;
        String stringInfo;
        String stringInfo2;
        String strM7;
        String str6 = "Cur";
        StatusBarBatteryInfoNotify statusBarBatteryInfoNotify2 = INSTANCE;
        ClassLoader hostClassLoader = getHostClassLoader();
        hostClassLoader.getClass();
        List list = ArraysKt.toList(new String[]{"com.oplusos.systemui.keyguard.charginganim.ChargingAnimationImpl", "com.oplusos.systemui.common.battery.OplusBatteryController"});
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (BundleKt.createOrNull$default((String) next, hostClassLoader, 2) == null);
        String str7 = (String) next;
        if ((str7 != null ? BundleKt.create(str7, hostClassLoader, false) : null) == null) {
            throw new NoClassDefFoundError(Method$EnumUnboxingLocalUtility.m("Failed to match any class of VariousClass ", list));
        }
        try {
            oplusOSVERSION = OplusBuild.getOplusOSVERSION();
        } catch (Throwable unused) {
            oplusOSVERSION = 0;
        }
        int i2 = chargerTechnology;
        if (oplusOSVERSION >= 34) {
            int i3 = usbFastChgType;
            int i4 = ppsMode;
            boolean z4 = isWireless;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        technologyNameOld = "Normal";
                    } else if (i3 != 5) {
                        if (i3 != 6) {
                            if (z4) {
                                technologyNameOld = "AirVOOC";
                            } else {
                                technologyNameOld = "SUPERVOOC";
                            }
                        } else if (i4 == 3) {
                            technologyNameOld = "PublicUFCS";
                        } else if (i4 == 4) {
                            technologyNameOld = "PrivateUFCS";
                        } else {
                            technologyNameOld = "Normal";
                        }
                    } else if (i4 == 1) {
                        technologyNameOld = "PrivatePPS";
                    } else if (i4 == 2) {
                        technologyNameOld = "PublicPPS";
                    } else {
                        technologyNameOld = "Normal";
                    }
                } else if (z4) {
                    technologyNameOld = "AirVOOC";
                } else {
                    technologyNameOld = "VOOC";
                }
            } else if (i3 == 3) {
                technologyNameOld = "PD";
            } else if (i3 != 4) {
                technologyNameOld = "Normal";
            } else {
                technologyNameOld = "QC";
            }
        } else {
            technologyNameOld = UnsignedKt.getTechnologyNameOld(isWireless, i2, ppsMode);
        }
        if (isSeriesDual || isParallelDual) {
            d = 1000.0d;
            d2 = ((voltage + voltage2) * ((double) electricCurrent)) / 1000.0d;
        } else {
            d = 1000.0d;
            d2 = (voltage * ((double) electricCurrent)) / 1000.0d;
        }
        if (z) {
            i = R.drawable._0_resource_name_obfuscated_res_0x640800fa;
        } else {
            try {
                int i5 = level;
                if (i5 == 100) {
                    i = R.drawable._0_resource_name_obfuscated_res_0x64080795;
                } else if (80 <= i5 && i5 < 100) {
                    i = R.drawable._0_resource_name_obfuscated_res_0x64080794;
                } else if (65 <= i5 && i5 < 80) {
                    i = R.drawable._0_resource_name_obfuscated_res_0x64080793;
                } else if (50 <= i5 && i5 < 65) {
                    i = R.drawable._0_resource_name_obfuscated_res_0x64080792;
                } else if (35 <= i5 && i5 < 50) {
                    i = R.drawable._0_resource_name_obfuscated_res_0x64080791;
                } else if (25 <= i5 && i5 < 35) {
                    i = R.drawable._0_resource_name_obfuscated_res_0x64080790;
                } else if (10 > i5 || i5 >= 25) {
                    i = (i5 < 0 || i5 >= 10) ? R.drawable._0_resource_name_obfuscated_res_0x64080796 : R.drawable._0_resource_name_obfuscated_res_0x6408078e;
                } else {
                    i = R.drawable._0_resource_name_obfuscated_res_0x6408078f;
                }
            } catch (Throwable unused2) {
                i = android.R.drawable.sym_def_app_icon;
            }
        }
        try {
            Utf8Safe utf8Safe = statusBarBatteryInfoNotify2.module;
            string = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000f1);
            string.getClass();
        } catch (Throwable unused3) {
            string = "Temp";
        }
        try {
            Utf8Safe utf8Safe2 = statusBarBatteryInfoNotify2.module;
            string2 = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000f3);
            string2.getClass();
        } catch (Throwable unused4) {
            string2 = "Vol";
        }
        try {
            Utf8Safe utf8Safe3 = statusBarBatteryInfoNotify2.module;
            string3 = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000d7);
            string3.getClass();
        } catch (Throwable unused5) {
            string3 = "Cur";
        }
        try {
            Utf8Safe utf8Safe4 = statusBarBatteryInfoNotify2.module;
            String string9 = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000d8);
            string9.getClass();
            str6 = string9;
        } catch (Throwable unused6) {
        }
        try {
            Utf8Safe utf8Safe5 = statusBarBatteryInfoNotify2.module;
            string4 = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000d5);
            string4.getClass();
        } catch (Throwable unused7) {
            string4 = "Type";
        }
        try {
            Utf8Safe utf8Safe6 = statusBarBatteryInfoNotify2.module;
            string5 = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000ea);
            string5.getClass();
        } catch (Throwable unused8) {
            string5 = "Pwr";
        }
        try {
            Utf8Safe utf8Safe7 = statusBarBatteryInfoNotify2.module;
            string6 = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000f0);
            string6.getClass();
        } catch (Throwable unused9) {
            string6 = "Tech";
        }
        try {
            Utf8Safe utf8Safe8 = statusBarBatteryInfoNotify2.module;
            string7 = Utf8Safe.getResources().getString(R.string._0_resource_name_obfuscated_res_0x641000f2);
            string7.getClass();
        } catch (Throwable unused10) {
            string7 = "UpdateTime";
        }
        String strConcat3 = LogUtils.formatDecimals(Double.valueOf(Math.abs(d2)), 2).concat("W");
        int i6 = chargeWattage;
        int i7 = i;
        if (i6 == 0) {
            int i8 = chargerWattageCpa;
            statusBarBatteryInfoNotify = statusBarBatteryInfoNotify2;
            if (i8 == 0) {
                str2 = HttpUrl.FRAGMENT_ENCODE_SET;
            } else {
                str2 = i8 + "W";
            }
        } else {
            statusBarBatteryInfoNotify = statusBarBatteryInfoNotify2;
            str2 = i6 + "W";
        }
        double d3 = temperature;
        if (d3 < 0.0d) {
            strM = "NaN";
        } else {
            strM = d3 + "℃";
        }
        if (!z3) {
            strM = ObjectListKt$$ExternalSyntheticOutline0.m(string, ": ", strM);
        }
        String decimals = LogUtils.formatDecimals(Double.valueOf(voltage), 2);
        String str8 = strM;
        String decimals2 = LogUtils.formatDecimals(Double.valueOf(voltage2), 2);
        if (Intrinsics.areEqual(str, "1")) {
            if (z3) {
                string8 = decimals.concat("V");
            } else {
                string8 = string2 + ": " + decimals + "V";
            }
            str3 = string6;
        } else {
            str3 = string6;
            if (!Intrinsics.areEqual(str, "2")) {
                string8 = HttpUrl.FRAGMENT_ENCODE_SET;
            } else if (isSeriesDual || isParallelDual) {
                if (z3) {
                    string8 = decimals + "V " + decimals2 + "V";
                } else {
                    StringBuilder sbM17m = ObjectListKt$$ExternalSyntheticOutline0.m17m(string2, ": ", decimals, "V ", decimals2);
                    sbM17m.append("V");
                    string8 = sbM17m.toString();
                }
            } else if (z3) {
                string8 = decimals.concat("V");
            } else {
                string8 = string2 + ": " + decimals + "V";
            }
        }
        String str9 = string8;
        String str10 = string2;
        if (Math.abs(electricCurrent) >= 1000) {
            str4 = str6;
            String decimals3 = LogUtils.formatDecimals(Double.valueOf(((double) electricCurrent) / d), 1);
            if (isPositive) {
                decimals3 = StringsKt__StringsJVMKt.replace$default(decimals3, "-", HttpUrl.FRAGMENT_ENCODE_SET);
            }
            strM2 = ((Object) decimals3) + "A";
        } else {
            str4 = str6;
            boolean z5 = isPositive;
            int i9 = electricCurrent;
            if (z5) {
                strM2 = Math.abs(i9) + "mA";
            } else {
                strM2 = i9 + "mA";
            }
        }
        if (!z3) {
            strM2 = ObjectListKt$$ExternalSyntheticOutline0.m(string3, ": ", strM2);
        }
        if (isHealth) {
            Integer numValueOf = curHealth;
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(LogUtils.calcLocalHealth(context, false));
                curHealth = numValueOf;
            }
            strM3 = numValueOf + "%";
            if (!z3) {
                strM3 = ObjectListKt$$ExternalSyntheticOutline0.m(str4, ": ", strM3);
            }
        } else {
            strM3 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (z3) {
            str5 = level + "%";
        } else {
            str5 = status + ": " + level + "%";
        }
        String str11 = str5;
        boolean z6 = isWireless;
        String strM8 = plugged;
        if (z3) {
            if (!z6) {
                strM8 = ObjectListKt$$ExternalSyntheticOutline0.m$1(strM8, !StringsKt.isBlank(chargerType) ? ObjectListKt$$ExternalSyntheticOutline0.m(" ", chargerType) : HttpUrl.FRAGMENT_ENCODE_SET);
            }
        } else if (z6) {
            strM8 = ObjectListKt$$ExternalSyntheticOutline0.m(string4, ": ", strM8);
        } else {
            strM8 = string4 + ": " + strM8 + (!StringsKt.isBlank(chargerType) ? ObjectListKt$$ExternalSyntheticOutline0.m(" ", chargerType) : HttpUrl.FRAGMENT_ENCODE_SET);
        }
        if (z3) {
            strM5 = ObjectListKt$$ExternalSyntheticOutline0.m(technologyNameOld, " ", str2);
            strM4 = strConcat3;
        } else {
            strM4 = ObjectListKt$$ExternalSyntheticOutline0.m(string5, ": ", strConcat3);
            strM5 = ObjectListKt$$ExternalSyntheticOutline0.m(str3, ": ", technologyNameOld, " ", str2);
        }
        String decimals4 = LogUtils.formatDecimals(Double.valueOf(wirelessVol), 2);
        if (z3) {
            strConcat = decimals4.concat("V");
        } else {
            strConcat = str10 + ": " + decimals4 + "V";
        }
        String str12 = strConcat;
        if (Math.abs(wirelessCur) >= 1000) {
            String decimals5 = LogUtils.formatDecimals(Double.valueOf(((double) wirelessCur) / d), 1);
            if (isPositive) {
                decimals5 = StringsKt__StringsJVMKt.replace$default(decimals5, "-", HttpUrl.FRAGMENT_ENCODE_SET);
            }
            strM6 = ((Object) decimals5) + "A";
        } else {
            boolean z7 = isPositive;
            int i10 = wirelessCur;
            if (z7) {
                strM6 = Math.abs(i10) + "mA";
            } else {
                strM6 = i10 + "mA";
            }
        }
        if (!z3) {
            strM6 = ObjectListKt$$ExternalSyntheticOutline0.m(string3, ": ", strM6);
        }
        String str13 = strM6;
        String decimals6 = LogUtils.formatDecimals(Double.valueOf((wirelessVol * ((double) wirelessCur)) / d), 2);
        if (z3) {
            strConcat2 = decimals6.concat("W");
            stringInfo = formatStringInfo(" ", ArraysKt.toList(new String[]{str8, str9, strM2, strConcat3, strM3}));
        } else {
            strConcat2 = string5 + ": " + decimals6 + "W";
            stringInfo = formatStringInfo(" ", ArraysKt.toList(new String[]{str8, str9, strM2, strM3}));
        }
        String str14 = strConcat2;
        if (!z) {
            stringInfo2 = HttpUrl.FRAGMENT_ENCODE_SET;
        } else if (z3) {
            stringInfo2 = isWireless ? formatStringInfo(" ", ArraysKt.toList(new String[]{str12, str13, str14, "\n", str11, strM5})) : formatStringInfo(" ", ArraysKt.toList(new String[]{str11, strM8, strM5}));
        } else {
            String str15 = strM5;
            if (statusValue == 5) {
                stringInfo2 = formatStringInfo(" ", ArraysKt.toList(new String[]{str11, str15}));
            } else {
                stringInfo2 = isWireless ? formatStringInfo(" ", ArraysKt.toList(new String[]{str11, str12, str13, str14, "\n", strM8, str15})) : formatStringInfo(" ", ArraysKt.toList(new String[]{str11, strM8, strM4, "\n", str15}));
            }
        }
        if (!z2) {
            strM7 = HttpUrl.FRAGMENT_ENCODE_SET;
        } else if (z3) {
            strM7 = LogUtils.formatDate$default("HH:mm:ss", null, 6);
        } else {
            strM7 = ObjectListKt$$ExternalSyntheticOutline0.m(string7, ": ", LogUtils.formatDate$default("HH:mm:ss", null, 6));
        }
        RemoteViews remoteViews = new RemoteViews("com.luckyzyx.luckytool", R.layout._0_resource_name_obfuscated_res_0x640c0026);
        String stringInfo3 = formatStringInfo("\n", ArraysKt.toList(new String[]{stringInfo, stringInfo2, strM7}));
        remoteViews.setTextViewText(R.id._0_resource_name_obfuscated_res_0x64090048, stringInfo3);
        remoteViews.setTextViewTextSize(R.id._0_resource_name_obfuscated_res_0x64090048, 2, fontSize);
        NotificationBuilder notificationBuilder = new NotificationBuilder(context, channel);
        Utf8Safe utf8Safe9 = statusBarBatteryInfoNotify.module;
        ModuleResources resources = Utf8Safe.getResources();
        PorterDuff.Mode mode = IconCompat.DEFAULT_TINT_MODE;
        if (i7 == 0) {
            Buffer$$ExternalSyntheticBUOutline0.m$4("Drawable resource ID must not be 0");
            return;
        }
        IconCompat iconCompat = new IconCompat();
        iconCompat.mData = null;
        iconCompat.mParcelable = null;
        iconCompat.mInt2 = 0;
        iconCompat.mTintList = null;
        iconCompat.mTintMode = IconCompat.DEFAULT_TINT_MODE;
        iconCompat.mTintModeStr = null;
        iconCompat.mType = 2;
        iconCompat.mInt1 = i7;
        try {
            iconCompat.mObj1 = resources.getResourceName(i7);
            iconCompat.mString1 = "com.luckyzyx.luckytool";
            notificationBuilder.smallIcon = iconCompat;
            notificationBuilder.contentTitle = "BatteryInfo";
            notificationBuilder.contentText = stringInfo3;
            notificationBuilder.customContentView = remoteViews;
            notificationBuilder.customBigContentView = remoteViews;
            notificationBuilder.isAutoCancel = Boolean.FALSE;
            notificationBuilder.isOngoing = Boolean.TRUE;
            MarkwonBuilderImpl markwonBuilderImpl = new MarkwonBuilderImpl(notificationBuilder);
            Set set = NotificationUtils.createdChannelIds;
            Parser parser = new Parser(markwonBuilderImpl);
            NotificationUtils.ensureNotificationChannel(context, markwonBuilderImpl);
            Notification notification = (Notification) ((SynchronizedLazyImpl) markwonBuilderImpl.plugins).getValue();
            boolean zIsBlank = StringsKt.isBlank(HttpUrl.FRAGMENT_ENCODE_SET);
            SynchronizedLazyImpl synchronizedLazyImpl = (SynchronizedLazyImpl) parser.inlineParserFactory;
            if (zIsBlank) {
                ((NotificationManagerCompat) synchronizedLazyImpl.getValue()).notify(null, notification);
            } else {
                ((NotificationManagerCompat) synchronizedLazyImpl.getValue()).notify(HttpUrl.FRAGMENT_ENCODE_SET, notification);
            }
            parser.delimiterProcessors = 112233;
            parser.postProcessors = HttpUrl.FRAGMENT_ENCODE_SET;
            notifyPoster = parser;
        } catch (Resources.NotFoundException unused11) {
            Buffer$$ExternalSyntheticBUOutline0.m$4("Icon resource cannot be found");
        }
    }
}
