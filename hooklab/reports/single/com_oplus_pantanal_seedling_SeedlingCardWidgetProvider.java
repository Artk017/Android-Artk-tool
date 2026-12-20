package com.oplus.pantanal.seedling;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.client.SeedlingClient;
import com.oplus.pantanal.seedling.event.SeedlingLifecycleProcessor;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import com.oplus.pantanal.seedling.observer.ISeedlingCardObserver;
import com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider;
import com.oplus.pantanal.seedling.update.INegativeFeedbackCallback;
import com.oplus.pantanal.seedling.update.ISeedlingDataUpdate;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.oplus.smartenginehelper.ParserTag;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import org.hapjs.litecard.CardWidget;
import org.json.JSONObject;
import zs.d;
import zs.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 42\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00015B\u0007¢\u0006\u0004\b2\u00103J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010 \u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J>\u0010 \u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J$\u0010%\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J>\u0010%\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010#H\u0016R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/oplus/pantanal/seedling/SeedlingCardWidgetProvider;", "Lcom/oplus/pantanal/seedling/serviceLayer/BaseSeedlingCardStrategyProvider;", "Lcom/oplus/pantanal/seedling/lifecycle/ISeedlingCardLifecycle;", "Lcom/oplus/pantanal/seedling/update/ISeedlingDataUpdate;", "Lcom/oplus/pantanal/seedling/observer/ISeedlingCardObserver;", "Lzs/o;", "initChannel", "Lcom/oplus/pantanal/seedling/event/SeedlingLifecycleProcessor;", "createLifecycleProcessor", "", "onCreate", "", "method", "arg", "Landroid/os/Bundle;", "extras", "call", "", "Lcom/oplus/pantanal/seedling/bean/SeedlingHostEnum;", "getSuperChannelHost", "Landroid/net/Uri;", ParserTag.TAG_URI, "Landroid/content/ContentValues;", "values", "", "update", "Lcom/oplus/pantanal/seedling/bean/SeedlingCard;", "card", "Lorg/json/JSONObject;", "businessData", "Lcom/oplus/pantanal/seedling/update/SeedlingCardOptions;", "cardOptions", "updateData", CardWidget.PARAM_INSTANCEID, "instanceIdMatchType", "Lcom/oplus/pantanal/seedling/update/INegativeFeedbackCallback;", "callback", "updateAllCardData", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasInit", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/oplus/pantanal/seedling/client/SeedlingClient;", "seedlingClient", "Lcom/oplus/pantanal/seedling/client/SeedlingClient;", "Lcom/oplus/pantanal/seedling/observer/b;", "seedlingCardObserver", "Lcom/oplus/pantanal/seedling/observer/b;", "Ljava/util/concurrent/CountDownLatch;", "latch", "Ljava/util/concurrent/CountDownLatch;", "<init>", "()V", "Companion", "a", "seedling-support_internalRelease"}, k = 1, mv = {1, 9, 0})
public abstract class SeedlingCardWidgetProvider extends BaseSeedlingCardStrategyProvider implements ISeedlingCardLifecycle, ISeedlingDataUpdate, ISeedlingCardObserver {
    private static final String INIT_CHANNEL_THREAD_NAME = "SeedlingSupportInitSdkProvider";
    private static final long MAX_WAIT_TIME = 1;
    private static final String TAG = "SeedlingCardWidgetProvider";
    private AtomicBoolean hasInit = new AtomicBoolean(false);
    private CountDownLatch latch = new CountDownLatch(1);
    private com.oplus.pantanal.seedling.observer.b seedlingCardObserver;
    private SeedlingClient seedlingClient;

    private final SeedlingLifecycleProcessor createLifecycleProcessor() {
        SeedlingLifecycleProcessor seedlingLifecycleProcessor = new SeedlingLifecycleProcessor();
        d<SeedlingUpdateManager> dVar = SeedlingUpdateManager.f22786h;
        com.oplus.pantanal.seedling.cache.a lifecycle = SeedlingUpdateManager.a.b().f22793g;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        ArrayList arrayList = seedlingLifecycleProcessor.f22757a;
        arrayList.add(lifecycle);
        Intrinsics.checkNotNullParameter(this, "lifecycle");
        arrayList.add(this);
        return seedlingLifecycleProcessor;
    }

    private final void initChannel() {
        if (this.hasInit.get()) {
            Logger.INSTANCE.e(TAG, "SeedlingCardWidgetProvider has init");
            return;
        }
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, "SeedlingCardWidgetProvider initChannel start.context=" + getContext());
        Context context = getContext();
        o oVar = null;
        if (context != null) {
            String name = getClass().getCanonicalName();
            if (name != null) {
                Intrinsics.checkNotNull(name);
                com.oplus.pantanal.seedling.observer.b bVar = new com.oplus.pantanal.seedling.observer.b();
                this.seedlingCardObserver = bVar;
                Intrinsics.checkNotNull(bVar);
                Intrinsics.checkNotNullParameter(this, "observer");
                bVar.f22781a.add(this);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(name, "name");
                SeedlingLifecycleProcessor actionProcessor = createLifecycleProcessor();
                Intrinsics.checkNotNullParameter(actionProcessor, "actionProcessor");
                com.oplus.pantanal.seedling.update.c dataProcessor = new com.oplus.pantanal.seedling.update.c();
                Intrinsics.checkNotNullParameter(dataProcessor, "dataProcessor");
                com.oplus.pantanal.seedling.observer.b cardObserver = this.seedlingCardObserver;
                Intrinsics.checkNotNull(cardObserver);
                Intrinsics.checkNotNullParameter(cardObserver, "cardObserver");
                Set<SeedlingHostEnum> hostSet = getSuperChannelHost();
                Intrinsics.checkNotNullParameter(hostSet, "hostSet");
                logger.i("SEEDLING_SUPPORT_SDK(4000006)", "setSuperChannelHost:" + hostSet);
                this.seedlingClient = new SeedlingClient(context, name, actionProcessor, dataProcessor, cardObserver, hostSet);
                this.latch.countDown();
                this.hasInit.set(true);
                oVar = o.f52816a;
            }
            if (oVar == null) {
                logger.i(TAG, "SeedlingCardWidgetProvider#initChannel canonicalName is null");
            }
            oVar = o.f52816a;
        }
        if (oVar == null) {
            logger.i(TAG, "SeedlingCardWidgetProvider#initChannel context is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(SeedlingCardWidgetProvider this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.initChannel();
    }

    @Override // com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Bundle call(String method, String arg, Bundle extras) throws InterruptedException {
        Intrinsics.checkNotNullParameter(method, "method");
        if (this.hasInit.get()) {
            return super.call(method, arg, extras);
        }
        Logger logger = Logger.INSTANCE;
        SeedlingTool seedlingTool = SeedlingTool.INSTANCE;
        logger.d(TAG, method + " call await start.hasInit=false,initSdkOnCreate=" + seedlingTool + ".initSdkOnCreate");
        if (seedlingTool.getInitSdkOnCreate$seedling_support_internalRelease()) {
            this.latch.await(1L, TimeUnit.SECONDS);
            logger.d(TAG, method + " call await end");
        }
        return super.call(method, arg, extras);
    }

    public Set<SeedlingHostEnum> getSuperChannelHost() {
        return EmptySet.f41025a;
    }

    @Override // com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        Object objA;
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, this + " onCreate initSdkOnCreate=" + SeedlingTool.INSTANCE.getInitSdkOnCreate$seedling_support_internalRelease());
        Context context = getContext();
        if (context != null) {
            synchronized (com.oplus.pantanal.seedling.util.c.class) {
                try {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (com.oplus.pantanal.seedling.util.c.f22806a == null) {
                        logger.i("SharePreferencesUtil", "initSP");
                        try {
                            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("seedlingSupportSdk", 0);
                            com.oplus.pantanal.seedling.util.c.f22806a = sharedPreferences;
                            com.oplus.pantanal.seedling.util.c.f22807b = sharedPreferences != null ? sharedPreferences.edit() : null;
                            objA = o.f52816a;
                        } catch (Throwable th2) {
                            objA = kotlin.b.a(th2);
                        }
                        Throwable thA = Result.a(objA);
                        if (thA != null) {
                            Logger.INSTANCE.e("SharePreferencesUtil", "getPrefs error: " + thA);
                        }
                    } else {
                        logger.i("SharePreferencesUtil", "initSP already init");
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        if (SeedlingTool.INSTANCE.getInitSdkOnCreate$seedling_support_internalRelease()) {
            new Thread(new Runnable() { // from class: com.oplus.pantanal.seedling.c
                @Override // java.lang.Runnable
                public final void run() {
                    SeedlingCardWidgetProvider.onCreate$lambda$1(this.f22745a);
                }
            }, INIT_CHANNEL_THREAD_NAME).start();
        }
        return super.onCreate();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, Bundle extras) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Context context = getContext();
        if (!Intrinsics.areEqual(getCallingPackage(), context != null ? context.getPackageName() : null)) {
            return super.update(uri, values, extras);
        }
        initChannel();
        return 0;
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(card, "card");
        SeedlingTool.INSTANCE.updateAllCardData(card, jSONObject, seedlingCardOptions);
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(card, "card");
        SeedlingTool.INSTANCE.updateData(card, jSONObject, seedlingCardOptions);
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard card, String instanceId, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i8, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        SeedlingTool.INSTANCE.updateAllCardData(card, instanceId, jSONObject, seedlingCardOptions, i8, iNegativeFeedbackCallback);
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard card, String instanceId, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i8, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        SeedlingTool.INSTANCE.updateData(card, instanceId, jSONObject, seedlingCardOptions, i8, iNegativeFeedbackCallback);
    }
}
