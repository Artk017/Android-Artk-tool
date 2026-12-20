package com.oplus.ums.content.intent;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.t;
import com.oplus.ums.common.entrance.Entrance;
import com.pantanal.server.common.utils.i0;
import com.pantanal.server.content.servicecore.StaticAndDecisionSdk;
import com.pantanal.server.repository.util.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import org.json.JSONArray;
import org.json.JSONObject;
import zs.d;
import zs.o;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010\u0014\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u001a\u0010\u0018\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\"\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\"\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¨\u0006\u001f"}, d2 = {"Lcom/oplus/ums/content/intent/IntentProviderManager;", "", "", "getSupportGameFluidValue", "getFlashGameValue", "", "jsonStr", "getIntentJsonLogMsg", IntentProviderManager.KEY_INTENT_VALUE, "getValidIntent", "", "currentTime", "cacheTime", "isTimestampValid", "Landroid/os/Bundle;", "extras", "Lzs/o;", "asyncSendIntent", "callingPackageName", "checkPackage", "checkPackageIsIllegal", "sendErrorCallbackWithPendingIntent", "", "resultCode", "receiptMessage", "method", "handleReceivedIntent", "cancelIntent", "<init>", "()V", "Companion", "StaticAndDecisionSdk_ballFullDomesticAallRelease"}, k = 1, mv = {2, 0, 0})
public final class IntentProviderManager {
    private static final int DECISION_RESULT_FAILED = 1;
    private static final String FLASH_GAME_META_DATA_KEY = "flash_scene_game";
    private static final String FLASH_GAME_PACKAGE_NAME = "com.coloros.floatassistant";
    private static final String KEY_ACTION = "action";
    private static final String KEY_DATA = "data";
    private static final String KEY_INTENT_VALUE = "intentValue";
    private static final String KEY_OPTIONS = "options";
    private static final String KEY_RESULT_CALLBACK_INTENT = "result_callback";
    private static final String KEY_SERVICE_INSTANCE_ID = "serviceInstanceId";
    private static final String KEY_TIMESTAMP = "timestamp";
    private static final long MILLI_TIME_PER_SECOND = 1000;
    private static final String SCENE_META_DATA_KEY = "support_game_fluid";
    private static final String SCENE_PACKAGE_NAME = "com.coloros.sceneservice";
    private static final String TAG = "IntentProviderManager";
    private static volatile IntentProviderManager instance;
    private static boolean isSupportFlashGameFlag;
    private static boolean isSupportGameFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HashMap<String, Long> intentMap = new HashMap<>();
    private static boolean needGetSceneMetaData = true;
    private static boolean needGetFlashGameMetaData = true;
    private static final List<String> gameActionList = r.h("pantanal.intent.business.app.system.GAME_COUNTDOWN", "pantanal.intent.business.app.system.UPDATE_PROGRESS");

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010!\u001a\u00020 J\b\u0010\"\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/oplus/ums/content/intent/IntentProviderManager$Companion;", "", "<init>", "()V", "TAG", "", "KEY_RESULT_CALLBACK_INTENT", "DECISION_RESULT_FAILED", "", "MILLI_TIME_PER_SECOND", "", "KEY_TIMESTAMP", "KEY_ACTION", "KEY_SERVICE_INSTANCE_ID", "KEY_INTENT_VALUE", "KEY_DATA", "KEY_OPTIONS", "intentMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "isSupportGameFlag", "", "needGetSceneMetaData", "isSupportFlashGameFlag", "needGetFlashGameMetaData", "SCENE_PACKAGE_NAME", "FLASH_GAME_PACKAGE_NAME", "gameActionList", "", "SCENE_META_DATA_KEY", "FLASH_GAME_META_DATA_KEY", "instance", "Lcom/oplus/ums/content/intent/IntentProviderManager;", "getInstance", "buildInstance", "StaticAndDecisionSdk_ballFullDomesticAallRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final IntentProviderManager buildInstance() {
            return new IntentProviderManager(null);
        }

        public final IntentProviderManager getInstance() {
            IntentProviderManager intentProviderManagerBuildInstance = IntentProviderManager.instance;
            if (intentProviderManagerBuildInstance == null) {
                synchronized (this) {
                    intentProviderManagerBuildInstance = IntentProviderManager.instance;
                    if (intentProviderManagerBuildInstance == null) {
                        intentProviderManagerBuildInstance = IntentProviderManager.INSTANCE.buildInstance();
                        IntentProviderManager.instance = intentProviderManagerBuildInstance;
                    }
                }
            }
            return intentProviderManagerBuildInstance;
        }

        private Companion() {
        }
    }

    public /* synthetic */ IntentProviderManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void asyncSendIntent(Bundle bundle) {
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        com.oplus.ums.common.logger.b.a.a(TAG, "asyncSendIntent");
        d dVar = com.oplus.ums.common.thread.d.f27451a;
        com.oplus.ums.common.thread.d.c(new t(bundle, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void asyncSendIntent$lambda$10(Bundle bundle) {
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        com.oplus.ums.common.logger.b.a.h(10, TAG, "asyncSendIntent start.");
        g1 g1Var = StaticAndDecisionSdk.f34120a;
        StaticAndDecisionSdk.d(bundle);
    }

    private final Bundle checkPackage(String callingPackageName, Bundle extras) throws PendingIntent.CanceledException {
        if (!checkPackageIsIllegal(callingPackageName)) {
            return null;
        }
        sendErrorCallbackWithPendingIntent(extras);
        Bundle bundleA = a1.a.a("result", 0);
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        com.oplus.ums.common.logger.b.a.h(10, TAG, "handleSystemService " + callingPackageName + " not exists in serviceInfo table");
        return bundleA;
    }

    private final boolean checkPackageIsIllegal(String callingPackageName) {
        boolean z10;
        boolean z11 = !a0.D(com.oplus.ums.common.entrance.a.a(Entrance.values()), callingPackageName);
        g1 g1Var = StaticAndDecisionSdk.f34120a;
        if (callingPackageName == null) {
            z10 = true;
        } else {
            wl.b.f51439a.b();
            com.pantanal.server.repository.support.d dVar = new com.pantanal.server.repository.support.d();
            Intrinsics.checkNotNullParameter(callingPackageName, "packageName");
            List<String> listG = dVar.f35025a.g(callingPackageName);
            List<String> list = listG;
            z10 = list == null || list.isEmpty();
            if (z10) {
                ql.a.C0527a c0527a = ql.a.f48252g;
                i0.r("StaticAndDecisionSdk", "state:" + c0527a.b().f48254a + " white info size:" + listG.size() + " \nwhite info is loaded:" + c0527a.b().f48258e + " \nocs data: " + s.b());
            }
        }
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        StringBuilder sbA = com.android.apksig.internal.zip.a.a("checkPackageIsLegal,pkgName:", callingPackageName, ",pkgNotExistsInWhiteList:", z11, ",pkgNotExistsInStaticManagerLocal:");
        sbA.append(z10);
        com.oplus.ums.common.logger.b.a.h(10, TAG, sbA.toString());
        return z11 && z10;
    }

    private final boolean getFlashGameValue() {
        Object objA;
        if (!needGetFlashGameMetaData) {
            com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.b(TAG, "getFlashGameSupportValue : " + isSupportFlashGameFlag);
            return isSupportFlashGameFlag;
        }
        try {
            com.oplus.ums.common.env.b.f27262a.getClass();
            isSupportFlashGameFlag = com.oplus.ums.common.env.b.b().getPackageManager().getApplicationInfo(FLASH_GAME_PACKAGE_NAME, 128).metaData.getBoolean(FLASH_GAME_META_DATA_KEY);
            com.oplus.ums.common.logger.b.C0275b c0275b2 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.b(TAG, "get mete-data value : " + isSupportFlashGameFlag);
            needGetFlashGameMetaData = false;
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.ums.common.logger.b.C0275b c0275b3 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.e(TAG, "getFlashGameValue error info:" + thA.getMessage());
            needGetFlashGameMetaData = true;
        }
        return isSupportFlashGameFlag;
    }

    private final String getIntentJsonLogMsg(String jsonStr) {
        try {
            JSONArray jSONArray = new JSONArray(jsonStr);
            int length = jSONArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                Object obj = jSONArray.get(i8);
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    jSONObject.remove("data");
                    jSONObject.remove(KEY_OPTIONS);
                }
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th2) {
            Throwable thA = Result.a(kotlin.b.a(th2));
            if (thA == null) {
                return "";
            }
            com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.pantanal.ums.card.configuration.env.b.b("getIntentJsonLogMsg error:", thA, TAG);
            return "";
        }
    }

    private final boolean getSupportGameFluidValue() {
        Object objA;
        if (!needGetSceneMetaData) {
            com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.b(TAG, "getSupportGameFluidValue : " + isSupportGameFlag);
            return isSupportGameFlag;
        }
        try {
            com.oplus.ums.common.env.b.f27262a.getClass();
            isSupportGameFlag = com.oplus.ums.common.env.b.b().getPackageManager().getApplicationInfo("com.coloros.sceneservice", 128).metaData.getBoolean(SCENE_META_DATA_KEY);
            com.oplus.ums.common.logger.b.C0275b c0275b2 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.b(TAG, "get mete-data value : " + isSupportGameFlag);
            needGetSceneMetaData = false;
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.ums.common.logger.b.C0275b c0275b3 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.e(TAG, "getSupportGameFluidValue error info:" + thA.getMessage());
            needGetSceneMetaData = true;
        }
        return isSupportGameFlag;
    }

    private final String getValidIntent(String intentValue) {
        String string;
        if (intentValue == null) {
            com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.a(TAG, "getValidIntent, intentValue is null.");
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(intentValue);
            com.oplus.ums.common.logger.b.C0275b c0275b2 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.h(10, TAG, "getValidIntent, jsonArray:" + getIntentJsonLogMsg(intentValue));
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i8);
                if (jSONObjectOptJSONObject != null && (string = jSONObjectOptJSONObject.getString("action")) != null) {
                    if (gameActionList.contains(string) && !getFlashGameValue() && getSupportGameFluidValue()) {
                        com.oplus.ums.common.logger.b.C0275b c0275b3 = com.oplus.ums.common.logger.b.f27315a;
                        com.oplus.ums.common.logger.b.a.g(TAG, "action : " + string + ",flashGame meta-data:" + isSupportFlashGameFlag + ",scene meta-data:" + isSupportGameFlag);
                    } else {
                        String strOptString = jSONObjectOptJSONObject.optString("serviceInstanceId");
                        long jOptLong = jSONObjectOptJSONObject.optLong("timestamp");
                        String str = string + strOptString;
                        com.oplus.ums.common.logger.b.C0275b c0275b4 = com.oplus.ums.common.logger.b.f27315a;
                        com.oplus.ums.common.logger.b.a.h(10, TAG, "getValidIntent, intentKey:" + str + ", timestamp:" + jOptLong);
                        HashMap<String, Long> map = intentMap;
                        Long l10 = map.get(str);
                        if (isTimestampValid(jOptLong, l10 != null ? l10.longValue() : -1L)) {
                            synchronized (map) {
                                try {
                                    Long l11 = map.get(str);
                                    if (isTimestampValid(jOptLong, l11 != null ? l11.longValue() : -1L)) {
                                        com.oplus.ums.common.logger.b.a.a(TAG, "getValidIntent, add intent to valid array.");
                                        map.put(str, Long.valueOf(jOptLong));
                                        jSONArray2.put(jSONObjectOptJSONObject);
                                    }
                                    o oVar = o.f52816a;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            if (jSONArray2.length() == 0) {
                return null;
            }
            return jSONArray2.toString();
        } catch (Throwable th3) {
            Throwable thA = Result.a(kotlin.b.a(th3));
            if (thA != null) {
                com.oplus.ums.common.logger.b.C0275b c0275b5 = com.oplus.ums.common.logger.b.f27315a;
                com.oplus.ums.common.logger.b.a.e(TAG, "getValidIntent, exception:" + thA);
            }
            com.oplus.ums.common.logger.b.C0275b c0275b6 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.h(10, TAG, "getValidIntent, intentCache: " + intentMap);
            return intentValue;
        }
    }

    private final boolean isTimestampValid(long currentTime, long cacheTime) {
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        StringBuilder sbA = q.a.a("isTimestampValid, currentTime: ", currentTime, ", cacheTime: ");
        sbA.append(cacheTime);
        sbA.append(".");
        com.oplus.ums.common.logger.b.a.a(TAG, sbA.toString());
        if (cacheTime < 0) {
            return true;
        }
        long j8 = cacheTime - currentTime;
        boolean z10 = false;
        if (0 <= j8 && j8 < 1001) {
            z10 = true;
        }
        return !z10;
    }

    private final void receiptMessage(Bundle bundle, int i8) {
        Object objA;
        try {
            if (bundle == null) {
                com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
                com.oplus.ums.common.logger.b.a.g(TAG, "receiptMessage extras is null");
            } else {
                String string = bundle.getString(KEY_INTENT_VALUE);
                if (string == null) {
                    com.oplus.ums.common.logger.b.C0275b c0275b2 = com.oplus.ums.common.logger.b.f27315a;
                    com.oplus.ums.common.logger.b.a.g(TAG, "receiptMessage intentValue is null");
                } else {
                    PendingIntent pendingIntent = Build.VERSION.SDK_INT >= 33 ? (PendingIntent) bundle.getParcelable("result_callback", PendingIntent.class) : (PendingIntent) bundle.getParcelable(KEY_RESULT_CALLBACK_INTENT);
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        Object obj = jSONArray.get(0);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        arrayList.add(nl.d.c(nl.d.f46100a, (JSONObject) obj));
                    }
                    com.oplus.ums.common.logger.b.C0275b c0275b3 = com.oplus.ums.common.logger.b.f27315a;
                    com.oplus.ums.common.logger.b.a.g(TAG, "receiptMessage list size=" + arrayList.size() + ",resultCode=" + i8);
                    nl.d.f46100a.getClass();
                    nl.d.d(bundle, i8, arrayList, pendingIntent);
                }
            }
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.ums.common.logger.b.C0275b c0275b4 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.g(TAG, "receiptMessage onFailure error: " + thA.getMessage());
        }
    }

    private final void sendErrorCallbackWithPendingIntent(Bundle bundle) throws PendingIntent.CanceledException {
        PendingIntent pendingIntent = null;
        if (Build.VERSION.SDK_INT >= 33) {
            if (bundle != null) {
                pendingIntent = (PendingIntent) bundle.getParcelable("result_callback", PendingIntent.class);
            }
        } else if (bundle != null) {
            pendingIntent = (PendingIntent) bundle.getParcelable(KEY_RESULT_CALLBACK_INTENT);
        }
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        com.oplus.ums.common.logger.b.a.g(TAG, "sendErrorCallbackWithPendingIntent");
        if (pendingIntent != null) {
            pendingIntent.send(1);
        }
    }

    public final Bundle cancelIntent(String callingPackageName, String method, Bundle extras) throws PendingIntent.CanceledException {
        Intrinsics.checkNotNullParameter(method, "method");
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        com.oplus.ums.common.logger.b.a.h(10, TAG, "cancelIntent");
        Bundle bundleCheckPackage = checkPackage(callingPackageName, extras);
        if (bundleCheckPackage != null) {
            return bundleCheckPackage;
        }
        Bundle bundleA = a1.a.a("result", 1);
        g1 g1Var = StaticAndDecisionSdk.f34120a;
        StaticAndDecisionSdk.a(extras);
        return bundleA;
    }

    public final Bundle handleReceivedIntent(String callingPackageName, String method, Bundle extras) {
        Intrinsics.checkNotNullParameter(method, "method");
        Bundle bundle = new Bundle();
        if (checkPackageIsIllegal(callingPackageName)) {
            com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.a(TAG, "checkPackageIsIllegal(" + callingPackageName + ") return true");
            receiptMessage(extras, 6);
            bundle.putInt("result", 0);
            return bundle;
        }
        String validIntent = getValidIntent(extras != null ? extras.getString(KEY_INTENT_VALUE) : null);
        if (validIntent == null) {
            com.oplus.ums.common.logger.b.C0275b c0275b2 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.a(TAG, "getValidIntent return null.");
            receiptMessage(extras, 7);
            bundle.putInt("result", 0);
            return bundle;
        }
        if (extras != null) {
            extras.putString(KEY_INTENT_VALUE, validIntent);
        }
        asyncSendIntent(extras);
        bundle.putInt("result", 1);
        return bundle;
    }

    private IntentProviderManager() {
    }
}
