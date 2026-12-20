package com.oplus.pantanal.seedling.util;

import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.m;
import com.heytap.voiceassistant.sdk.tts.constant.SpeechConstant;
import com.oplus.channel.client.utils.LogUtil;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.intelligent.IIntelligent;
import com.oplus.pantanal.seedling.intelligent.IntelligentData;
import com.oplus.pantanal.seedling.intelligent.IntelligentManager;
import com.oplus.pantanal.seedling.intent.IIntentManager;
import com.oplus.pantanal.seedling.intent.IIntentResultCallBack;
import com.oplus.pantanal.seedling.intent.IntentManager;
import com.oplus.pantanal.seedling.unlock.UserUnlockManager;
import com.oplus.pantanal.seedling.update.INegativeFeedbackCallback;
import com.oplus.pantanal.seedling.update.ISeedlingDataUpdate;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.ted.android.smscard.CardBase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.hapjs.litecard.CardWidget;
import org.json.JSONException;
import org.json.JSONObject;
import zs.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\t\b\u0002¢\u0006\u0004\bM\u0010NJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0007J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0007J\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0007J$\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0015H\u0007J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J$\u0010 \u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J>\u0010 \u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010#H\u0016J$\u0010$\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J>\u0010$\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010#H\u0016J\u0018\u0010'\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0016J \u0010(\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b(\u0010)J\"\u0010.\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016J\u001e\u00101\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\f\u00100\u001a\b\u0012\u0004\u0012\u00020*0/H\u0017J\u0010\u00102\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J%\u00105\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\f03H\u0016¢\u0006\u0004\b5\u00106J.\u0010:\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0807j\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a08`9R\u0014\u0010;\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010>\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010?\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010<R\u0014\u0010@\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010<R\u0014\u0010A\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010<R\u0014\u0010B\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010<R\u0014\u0010C\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010<R\u0014\u0010E\u001a\u00020D8\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010G\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/oplus/pantanal/seedling/util/SeedlingTool;", "Lcom/oplus/pantanal/seedling/util/BaseTool;", "Lcom/oplus/pantanal/seedling/update/ISeedlingDataUpdate;", "Lcom/oplus/pantanal/seedling/intelligent/IIntelligent;", "Lcom/oplus/pantanal/seedling/intent/IIntentManager;", "", "initOnCreate", "Lzs/o;", "setInitSdkOnCreate", "Landroid/content/Context;", "context", "isSupportSeedlingCard", "", SpeechConstant.KEY_APP_KEY, "getBooleanMetaValue", "isSupportSystemSendIntent", "Landroid/os/Bundle;", "bundle", "isSupportSystemSendIntent$seedling_support_internalRelease", "(Landroid/content/Context;Landroid/os/Bundle;)Z", "isSupportFluidCloud", "Lkotlin/Function1;", "callback", "", "serviceType", "queryServiceEnabled", "Lcom/oplus/pantanal/seedling/bean/SeedlingCard;", "card", "Lorg/json/JSONObject;", "businessData", "Lcom/oplus/pantanal/seedling/update/SeedlingCardOptions;", "cardOptions", "updateData", CardWidget.PARAM_INSTANCEID, "instanceIdMatchType", "Lcom/oplus/pantanal/seedling/update/INegativeFeedbackCallback;", "updateAllCardData", "Lcom/oplus/pantanal/seedling/intelligent/IntelligentData;", "data", "updateIntelligentData", "isServiceEnabled", "(Landroid/content/Context;ILdt/b;)Ljava/lang/Object;", "Lcom/oplus/pantanal/seedling/bean/SeedlingIntent;", "intent", "Lcom/oplus/pantanal/seedling/intent/IIntentResultCallBack;", "callBack", "sendSeedling", "", "intents", "sendSeedlings", "unRegisterResultCallBack", "", CardBase.KEY_ACTIONS, "registerResultCallBack", "(Landroid/content/Context;[Ljava/lang/String;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getSeedlingCardMap", "INSTANCE_ID_MATCH_TYPE_WEAK", "I", "INSTANCE_ID_MATCH_TYPE_STRONG", "DECISION_RESULT_SUCCEED", "DECISION_RESULT_FAILED", "DECISION_RESULT_REPEATED_ACTION", "CODE_SUCCESS", "MAX_RETRY_COUNT", "EVENT_CODE_BUILD_INTENT_DIRECTLY", "", "RETRY_DELAY_TIME", "J", "initSdkOnCreate", "Z", "getInitSdkOnCreate$seedling_support_internalRelease", "()Z", "setInitSdkOnCreate$seedling_support_internalRelease", "(Z)V", "<init>", "()V", "seedling-support_internalRelease"}, k = 1, mv = {1, 9, 0})
public final class SeedlingTool extends BaseTool implements ISeedlingDataUpdate, IIntelligent, IIntentManager {
    private static final int CODE_SUCCESS = 1;
    public static final int DECISION_RESULT_FAILED = 1;
    public static final int DECISION_RESULT_REPEATED_ACTION = 2;
    public static final int DECISION_RESULT_SUCCEED = 0;
    private static final int EVENT_CODE_BUILD_INTENT_DIRECTLY = 20104;
    public static final int INSTANCE_ID_MATCH_TYPE_STRONG = 2;
    public static final int INSTANCE_ID_MATCH_TYPE_WEAK = 1;
    private static final int MAX_RETRY_COUNT = 3;
    private static final long RETRY_DELAY_TIME = 400;
    public static final SeedlingTool INSTANCE = new SeedlingTool();
    private static boolean initSdkOnCreate = true;

    /* JADX INFO: renamed from: com.oplus.pantanal.seedling.util.SeedlingTool$isServiceEnabled$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    @et.d(c = "com.oplus.pantanal.seedling.util.SeedlingTool", f = "SeedlingTool.kt", l = {361}, m = "isServiceEnabled")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(dt.b<? super AnonymousClass1> bVar) {
            super(bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeedlingTool.this.isServiceEnabled(null, 0, this);
        }
    }

    private SeedlingTool() {
    }

    private final boolean getBooleanMetaValue(Context context, String key) {
        Object objA;
        boolean z10 = false;
        try {
            z10 = context.getPackageManager().getApplicationInfo("com.oplus.pantanal.ums", 128).metaData.getBoolean(key);
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(4000006)", "getBooleanMetaValue error:" + thA);
        }
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", com.oplus.advice.backrestore.adviceswitch.compat.a.a("getBooleanMetaValue, key = ", key, ", value = ", z10));
        return z10;
    }

    @JvmStatic
    public static final boolean isSupportFluidCloud(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseTool.INSTANCE.getClass();
        if (!BaseTool.Companion.b(context)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(4000006)", "isSupportFluidCloud error, because isUserUnlocked is false");
            return false;
        }
        boolean zA = BaseTool.Companion.a(context, "isFluidCloudSupport", "is_fluid_cloud_support", 3000L);
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "isSupportFluidCloud, isSupportFluidCloud = " + zA);
        return zA;
    }

    @JvmStatic
    public static final boolean isSupportSeedlingCard(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseTool.INSTANCE.getClass();
        if (!BaseTool.Companion.b(context)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSeedlingCard error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, "abnormalModeSupport")) {
            boolean zA = BaseTool.Companion.a(context, "isSeedlingSupport", "is_seedling_support", 3000L);
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSeedlingCard, support = " + zA);
            return zA;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, "isSeedlingCardSupport");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSeedlingCard, metaDataValue = " + booleanMetaValue);
        return booleanMetaValue;
    }

    @JvmStatic
    public static final boolean isSupportSystemSendIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseTool.INSTANCE.getClass();
        if (!BaseTool.Companion.b(context)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSystemSendIntent error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, "abnormalModeSupport")) {
            boolean zA = BaseTool.Companion.a(context, "isSystemSendIntentSupport", "is_system_send_intent_support", 3000L);
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSystemSendIntent, support = " + zA);
            return zA;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, "isSeedlingIntentSupport");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSystemSendIntent, metaDataValue = " + booleanMetaValue);
        return booleanMetaValue;
    }

    @JvmStatic
    public static final boolean isSupportSystemSendIntent$seedling_support_internalRelease(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        BaseTool.INSTANCE.getClass();
        if (!BaseTool.Companion.b(context)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSystemSendIntent(internal) error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, "abnormalModeSupport")) {
            boolean zA = BaseTool.Companion.a(context, "isSystemSendIntentSupport", "is_system_send_intent_support", 3000L);
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSystemSendIntent(internal), support = " + zA);
            return zA;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, "isSeedlingIntentSupport");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "isSupportSystemSendIntent(internal), metaDataValue = " + booleanMetaValue);
        return booleanMetaValue;
    }

    private final boolean queryServiceEnabled(Context context, int serviceType) {
        o oVar;
        String[] strArr = {String.valueOf(serviceType)};
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = Constants.f22754a;
        Cursor cursorQuery = contentResolver.query(Constants.f22755b, null, null, strArr, null);
        boolean z10 = false;
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                int i8 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("code"));
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("message"));
                int i10 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("result"));
                Logger logger = Logger.INSTANCE;
                StringBuilder sbA = m.a("isServiceEnabled ", serviceType, ",code=", i8, ",isServiceOn=");
                sbA.append(i10);
                sbA.append(",message=");
                sbA.append(string);
                logger.i("SEEDLING_SUPPORT_SDK(4000006)", sbA.toString());
                if (1 == i8 && 1 == i10) {
                    z10 = true;
                }
            }
            cursorQuery.close();
            oVar = o.f52816a;
        } else {
            oVar = null;
        }
        if (oVar != null) {
            return z10;
        }
        throw new IllegalStateException("cursor is null");
    }

    @JvmStatic
    public static final void setInitSdkOnCreate(boolean z10) {
        initSdkOnCreate = z10;
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)", "setInitSdkOnCreate initOnCreate=" + z10 + "}");
    }

    public final boolean getInitSdkOnCreate$seedling_support_internalRelease() {
        return initSdkOnCreate;
    }

    public final HashMap<String, List<SeedlingCard>> getSeedlingCardMap() {
        zs.d<SeedlingUpdateManager> dVar = SeedlingUpdateManager.f22786h;
        com.oplus.pantanal.seedling.cache.a aVar = SeedlingUpdateManager.a.b().f22793g;
        ConcurrentHashMap<String, CopyOnWriteArrayList<SeedlingCard>> sourceMap = aVar.f22746a;
        Intrinsics.checkNotNullParameter(sourceMap, "sourceMap");
        HashMap<String, List<SeedlingCard>> map = new HashMap<>();
        for (String str : sourceMap.keySet()) {
            CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = sourceMap.get(str);
            ArrayList arrayList = new ArrayList();
            if (copyOnWriteArrayList != null) {
                arrayList.addAll(copyOnWriteArrayList);
            }
            map.put(str, arrayList);
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<SeedlingCard>> concurrentHashMap = aVar.f22747b;
        Iterator<Map.Entry<String, CopyOnWriteArrayList<SeedlingCard>>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            for (SeedlingCard seedlingCard : it.next().getValue()) {
                List<SeedlingCard> arrayList2 = map.get(seedlingCard.getServiceId());
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    map.put(seedlingCard.getServiceId(), arrayList2);
                }
                if (!arrayList2.contains(seedlingCard)) {
                    Intrinsics.checkNotNull(seedlingCard);
                    arrayList2.add(seedlingCard);
                }
            }
        }
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(4000006)_SeedlingCardCache", "SeedlingCardMap size=" + sourceMap.size() + "," + sourceMap + "  CardObserveMap size= " + concurrentHashMap.size() + "," + concurrentHashMap + "  resultMap size= " + map.size() + "," + map);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bd A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #2 {all -> 0x005e, blocks: (B:28:0x0090, B:30:0x00bd, B:25:0x0078, B:19:0x0054, B:24:0x0062), top: B:42:0x0054, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c0, code lost:
    
        if (r0.element < 3) goto L25;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00d0, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008d -> B:28:0x0090). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isServiceEnabled(android.content.Context r11, int r12, dt.b<? super java.lang.Boolean> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.SeedlingTool.isServiceEnabled(android.content.Context, int, dt.b):java.lang.Object");
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void registerResultCallBack(Context context, String[] actions) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actions, "actions");
        try {
            ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = IntentManager.f22761c;
            IntentManager.a.a().registerResultCallBack(context, actions);
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.pantanal.seedling.b.a("registerResultCallBack has error = ", thA.getMessage(), Logger.INSTANCE, "SEEDLING_SUPPORT_SDK(4000006)");
        }
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public int sendSeedling(Context context, SeedlingIntent intent, IIntentResultCallBack callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = IntentManager.f22761c;
            return IntentManager.a.a().sendSeedling(context, intent, callBack);
        } catch (Throwable th2) {
            Throwable thA = Result.a(kotlin.b.a(th2));
            if (thA == null) {
                return 0;
            }
            LogUtil.e("SEEDLING_SUPPORT_SDK(4000006)", "sendSeedling error=" + thA.getMessage());
            return 0;
        }
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public int sendSeedlings(Context context, List<SeedlingIntent> intents) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intents, "intents");
        try {
            ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = IntentManager.f22761c;
            return IntentManager.a.a().sendSeedlings(context, intents);
        } catch (Throwable th2) {
            Throwable thA = Result.a(kotlin.b.a(th2));
            if (thA == null) {
                return 0;
            }
            LogUtil.e("SEEDLING_SUPPORT_SDK(4000006)", "sendSeedlings error=" + thA.getMessage());
            return 0;
        }
    }

    public final void setInitSdkOnCreate$seedling_support_internalRelease(boolean z10) {
        initSdkOnCreate = z10;
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void unRegisterResultCallBack(Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = IntentManager.f22761c;
            IntentManager.a.a().unRegisterResultCallBack(context);
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.pantanal.seedling.b.a("unRegisterResultCallBack has error = ", thA.getMessage(), Logger.INSTANCE, "SEEDLING_SUPPORT_SDK(4000006)");
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objA;
        Intrinsics.checkNotNullParameter(card, "card");
        try {
            zs.d<SeedlingUpdateManager> dVar = SeedlingUpdateManager.f22786h;
            SeedlingUpdateManager.a.b().updateAllCardData(card, jSONObject, seedlingCardOptions);
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.pantanal.seedling.b.a("updateAllCardData error.msg=", thA.getMessage(), Logger.INSTANCE, "SEEDLING_SUPPORT_SDK(4000006)");
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objA;
        Intrinsics.checkNotNullParameter(card, "card");
        try {
            zs.d<SeedlingUpdateManager> dVar = SeedlingUpdateManager.f22786h;
            SeedlingUpdateManager.a.b().updateData(card, jSONObject, seedlingCardOptions);
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.pantanal.seedling.b.a("updateData error.msg=", thA.getMessage(), Logger.INSTANCE, "SEEDLING_SUPPORT_SDK(4000006)");
        }
    }

    @Override // com.oplus.pantanal.seedling.intelligent.IIntelligent
    public void updateIntelligentData(Context context, IntelligentData data) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getEventCode() != EVENT_CODE_BUILD_INTENT_DIRECTLY && (data.getBusinessData() != null || data.getSeedlingCardOptions() != null)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(4000006)", "metis do not support deal with businessData or seedlingCardOptions when eventCode is not 20104");
        }
        zs.d<IntelligentManager> dVar = IntelligentManager.f22758a;
        IntelligentManager.f22758a.getValue().updateIntelligentData(context, data);
    }

    @JvmStatic
    public static final void isSupportFluidCloud(Context context, Function1<? super Boolean, o> onConditionChange) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onConditionChange, "callback");
        AtomicBoolean atomicBoolean = UserUnlockManager.f22782a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onConditionChange, "onConditionChange");
        if (UserUnlockManager.f22782a.compareAndSet(false, true)) {
            Logger.INSTANCE.i("UserUnlockManager", "init");
            ((List) UserUnlockManager.f22783b.getValue()).add(onConditionChange);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            context.registerReceiver(UserUnlockManager.f22784c, intentFilter);
        }
        BaseTool.INSTANCE.getClass();
        if (!BaseTool.Companion.b(context)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(4000006)", "isSupportFluidCloud error, because isUserUnlocked is false");
            onConditionChange.invoke(Boolean.FALSE);
        } else {
            UserUnlockManager.a(context);
            onConditionChange.invoke(Boolean.valueOf(isSupportFluidCloud(context)));
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard card, String instanceId, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i8, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        Object objA;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        try {
            zs.d<SeedlingUpdateManager> dVar = SeedlingUpdateManager.f22786h;
            SeedlingUpdateManager.a.b().updateAllCardData(card, instanceId, jSONObject, seedlingCardOptions, i8, iNegativeFeedbackCallback);
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.pantanal.seedling.b.a("updateAllCardData instance error.msg=", thA.getMessage(), Logger.INSTANCE, "SEEDLING_SUPPORT_SDK(4000006)");
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard card, String instanceId, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i8, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        Object objA;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        try {
            zs.d<SeedlingUpdateManager> dVar = SeedlingUpdateManager.f22786h;
            SeedlingUpdateManager.a.b().updateData(card, instanceId, jSONObject, seedlingCardOptions, i8, iNegativeFeedbackCallback);
            objA = o.f52816a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.pantanal.seedling.b.a("updateData with instance id error.msg=", thA.getMessage(), Logger.INSTANCE, "SEEDLING_SUPPORT_SDK(4000006)");
        }
    }
}
