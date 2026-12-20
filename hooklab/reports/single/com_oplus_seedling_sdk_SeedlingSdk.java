package com.oplus.seedling.sdk;

import android.content.Context;
import android.content.res.Configuration;
import androidx.activity.l;
import androidx.datastore.preferences.protobuf.h;
import androidx.datastore.preferences.protobuf.r0;
import androidx.window.embedding.s1;
import av.u;
import com.inno.vpa.capsule.impl.g;
import com.oplus.advice.thirdparty.sceneservice.scenedata.model.OrderInfo;
import com.oplus.channel.server.IUserContext;
import com.oplus.deepthinker.sdk.app.DataLinkConstants;
import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.seedling.sdk.cardservice.CardServiceEntranceHelper;
import com.oplus.seedling.sdk.entity.EngineType;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.plugin.PluginManager;
import com.oplus.seedling.sdk.unlock.UserUnlockManager;
import com.oplus.seedling.sdk.utils.SeedlingIntentUtil;
import com.pantanal.fundation.internal.thread.DispatchersUtil;
import dalvik.system.DexClassLoader;
import dt.b;
import ek.f;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.v0;
import kotlinx.coroutines.v1;
import org.hapjs.card.api.debug.CardDebugController;
import zs.d;
import zs.o;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0081\u0001B\n\b\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\bJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0012J\u000e\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dJ,\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"J\b\u0010&\u001a\u0004\u0018\u00010\nJ\u0006\u0010'\u001a\u00020\u001dJ\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0012J\b\u0010+\u001a\u00020*H\u0002J\b\u0010,\u001a\u00020\bH\u0002J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J \u0010/\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0006H\u0002J\u0010\u00100\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u00101\u001a\u00020\u001dH\u0002J\u0010\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\rH\u0007J$\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b04H\u0007J\u0010\u00105\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\rH\u0007J\u0010\u00106\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\rH\u0007J$\u00106\u001a\u00020\b2\u0006\u00102\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b04H\u0007J$\u00106\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b04H\u0007J\u0010\u00108\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u0012H\u0007J\u0018\u0010:\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00109\u001a\u00020#H\u0002J\u001c\u0010;\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b04H\u0007R*\u0010=\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010DR\"\u0010F\u001a\u00020\r8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010L\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010R\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010M\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR\"\u0010U\u001a\u00020\u00048\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010[R\"\u0010\\\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010D\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001b\u0010v\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\"\u0010w\u001a\u00020a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bw\u0010c\u001a\u0004\bx\u0010e\"\u0004\by\u0010gR\u0018\u0010z\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010|\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010{R&\u0010}\u001a\u0012\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~¨\u0006\u0082\u0001"}, d2 = {"Lcom/oplus/seedling/sdk/SeedlingSdk;", "", "Lcom/oplus/channel/server/IUserContext;", "userContext", "Lcom/oplus/seedling/sdk/entity/EngineType;", "engineType", "Lcom/oplus/seedling/sdk/callback/InitCallback;", "callback", "Lzs/o;", "init", "Lcom/oplus/seedling/sdk/SeedlingInitConfig;", "initConfig", "initCallback", "Landroid/content/Context;", "appContext", "entranceCallBack", "Ldalvik/system/DexClassLoader;", "getSeedlingPluginClassLoader", "", "level", "onTrimMemory", "release", "quit", "entranceType", "Lcom/oplus/seedling/sdk/manager/ISeedlingManager;", "gainSeedlingManager", "Landroid/content/res/Configuration;", "newConfig", "notifyConfigurationChanged", "", "enableInterrupt", "notifyInterruptLoadingCard", "isSupportBlur", "isLightColor", "", "", "extras", "notifyHostBlurAbilityChanged", "getInitConfig", "shouldInterruptCreatingCard", "feature", "isPluginSupportFeature", "Lkotlinx/coroutines/h0;", "initInterfaceScope", "handleInitConfig", "buildInitCallbackWrapper", "initCallbackWrapper", "doInit", "checkEngineType", "checkIfNeedReInit", "context", "isSeedlingSupport", "Lkotlin/Function1;", "isSupportSystemSendIntent", "isSupportFluidCloud", CardDebugController.EXTRA_ERROR_CODE, "isSupportTryAgain", "curFunName", "handleSaveContext", "removeIsSupportFluidCloudCallBack", "value", "enableConfigurationChangeCallback", "Z", "getEnableConfigurationChangeCallback", "()Z", "setEnableConfigurationChangeCallback", "(Z)V", "TAG", "Ljava/lang/String;", "INIT_THREAD_NAME", "sAppContext", "Landroid/content/Context;", "getSAppContext$pantanal_client_release", "()Landroid/content/Context;", "setSAppContext$pantanal_client_release", "(Landroid/content/Context;)V", "curUserContext", "Lcom/oplus/channel/server/IUserContext;", "getCurUserContext$pantanal_client_release", "()Lcom/oplus/channel/server/IUserContext;", "setCurUserContext$pantanal_client_release", "(Lcom/oplus/channel/server/IUserContext;)V", "preUserContext", "getPreUserContext$pantanal_client_release", "setPreUserContext$pantanal_client_release", "sEngineType", "Lcom/oplus/seedling/sdk/entity/EngineType;", "getSEngineType$pantanal_client_release", "()Lcom/oplus/seedling/sdk/entity/EngineType;", "setSEngineType$pantanal_client_release", "(Lcom/oplus/seedling/sdk/entity/EngineType;)V", "Lcom/oplus/seedling/sdk/SeedlingInitConfig;", "entrancePkgName", "getEntrancePkgName$pantanal_client_release", "()Ljava/lang/String;", "setEntrancePkgName$pantanal_client_release", "(Ljava/lang/String;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "enableInterruptCreatingCard", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getEnableInterruptCreatingCard$pantanal_client_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setEnableInterruptCreatingCard$pantanal_client_release", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "isInitialed", "Ljava/util/concurrent/atomic/AtomicInteger;", "isInitialed$pantanal_client_release", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setInitialed$pantanal_client_release", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "Lkotlinx/coroutines/e0;", "coroutineExceptionHandler", "Lkotlinx/coroutines/e0;", "interfaceScope$delegate", "Lzs/d;", "getInterfaceScope", "()Lkotlinx/coroutines/h0;", "interfaceScope", "isQuit", "isQuit$pantanal_client_release", "setQuit$pantanal_client_release", "isHostSupportBlur", "Ljava/lang/Boolean;", "isHostLightColor", "extrasDataToEngine", "Ljava/util/Map;", "<init>", "()V", "InitStatus", "pantanal-client_release"}, k = 1, mv = {1, 8, 0})
public final class SeedlingSdk {
    private static final String INIT_THREAD_NAME = "pcs_plugin_init";
    private static final String TAG = "SeedlingSdkInterface";
    private static volatile IUserContext curUserContext;
    private static Map<String, ? extends Object> extrasDataToEngine;
    private static volatile SeedlingInitConfig initConfig;
    private static Boolean isHostLightColor;
    private static Boolean isHostSupportBlur;
    private static volatile IUserContext preUserContext;
    public static volatile Context sAppContext;
    public static EngineType sEngineType;
    public static final SeedlingSdk INSTANCE = new SeedlingSdk();
    private static boolean enableConfigurationChangeCallback = true;
    private static String entrancePkgName = "";
    private static volatile AtomicBoolean enableInterruptCreatingCard = new AtomicBoolean(false);
    private static AtomicInteger isInitialed = new AtomicInteger(1);
    private static final e0 coroutineExceptionHandler = new SeedlingSdk$special$$inlined$CoroutineExceptionHandler$1(e0.a.f43604a);

    /* JADX INFO: renamed from: interfaceScope$delegate, reason: from kotlin metadata */
    private static final d interfaceScope = kotlin.a.c(new Function0<h0>() { // from class: com.oplus.seedling.sdk.SeedlingSdk$interfaceScope$2
        @Override // kotlin.jvm.functions.Function0
        public final h0 invoke() {
            return SeedlingSdk.INSTANCE.initInterfaceScope();
        }
    });
    private static volatile AtomicBoolean isQuit = new AtomicBoolean(false);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/seedling/sdk/SeedlingSdk$InitStatus;", "", "()V", "INITED", "", "NOT_INITED", "pantanal-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class InitStatus {
        public static final int INITED = 2;
        public static final InitStatus INSTANCE = new InitStatus();
        public static final int NOT_INITED = 1;

        private InitStatus() {
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$init$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$init$1", f = "SeedlingSdk.kt", l = {}, m = "invokeSuspend")
    public static final class C07071 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ EngineType $engineType;
        final /* synthetic */ InitCallback $initCallbackWrapper;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07071(Context context, EngineType engineType, InitCallback initCallback, b<? super C07071> bVar) {
            super(2, bVar);
            this.$appContext = context;
            this.$engineType = engineType;
            this.$initCallbackWrapper = initCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final b<o> create(Object obj, b<?> bVar) {
            return new C07071(this.$appContext, this.$engineType, this.$initCallbackWrapper, bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
            SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
            int i8 = seedlingSdk.isInitialed$pantanal_client_release().get();
            if (i8 == 1) {
                ck.a.f7984a.c(SeedlingSdk.TAG, "init(),NOT_INITED,doInit", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                seedlingSdk.doInit(this.$appContext, this.$engineType, this.$initCallbackWrapper);
            } else if (i8 == 2) {
                if (seedlingSdk.checkIfNeedReInit()) {
                    ck.a aVar = ck.a.f7984a;
                    aVar.c(SeedlingSdk.TAG, "init(), INITED,but need reinit,do release first.", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                    PluginManager.INSTANCE.getSInstance().release();
                    seedlingSdk.isInitialed$pantanal_client_release().set(1);
                    aVar.c(SeedlingSdk.TAG, "init(), release done,change state to NOT_INITED", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                    seedlingSdk.doInit(this.$appContext, this.$engineType, this.$initCallbackWrapper);
                } else {
                    ck.a.f7984a.c(SeedlingSdk.TAG, "SeedlingSdk interface already initialed,just notify success!", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                    this.$initCallbackWrapper.onSuccess();
                }
            }
            return o.f52816a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(h0 h0Var, b<? super o> bVar) {
            return ((C07071) create(h0Var, bVar)).invokeSuspend(o.f52816a);
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2", f = "SeedlingSdk.kt", l = {DataLinkConstants.USER_HABIT}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
        final /* synthetic */ Function1<Boolean, o> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2$1", f = "SeedlingSdk.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
            final /* synthetic */ Function1<Boolean, o> $callback;
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Context context, boolean z10, Function1<? super Boolean, o> function1, b<? super AnonymousClass1> bVar) {
                super(2, bVar);
                this.$context = context;
                this.$result = z10;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final b<o> create(Object obj, b<?> bVar) {
                return new AnonymousClass1(this.$context, this.$result, this.$callback, bVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                ck.a.f7984a.c(SeedlingSdk.TAG, com.oplus.advice.backrestore.adviceswitch.compat.a.a("callback isSeedlingSupport, finally to entrancePkgName:", this.$context.getPackageName(), ", isSeedlingSupport:", this.$result), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                f.a("panta:sdk:isSeedlingSupport.callback");
                this.$callback.invoke(Boolean.valueOf(this.$result));
                f.b();
                return o.f52816a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(h0 h0Var, b<? super o> bVar) {
                return ((AnonymousClass1) create(h0Var, bVar)).invokeSuspend(o.f52816a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Context context, Function1<? super Boolean, o> function1, b<? super AnonymousClass2> bVar) {
            super(2, bVar);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final b<o> create(Object obj, b<?> bVar) {
            return new AnonymousClass2(this.$context, this.$callback, bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
            int i8 = this.label;
            if (i8 == 0) {
                kotlin.b.b(obj);
                SeedlingSdk.INSTANCE.handleSaveContext(this.$context, "isSeedlingSupport with callback.");
                boolean zQueryIsSeedlingSupport$pantanal_client_release = SeedlingIntentUtil.queryIsSeedlingSupport$pantanal_client_release(this.$context);
                v0 v0Var = v0.f43867a;
                v1 v1Var = u.f6748a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, zQueryIsSeedlingSupport$pantanal_client_release, this.$callback, null);
                this.label = 1;
                if (kotlinx.coroutines.f.e(this, v1Var, anonymousClass1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
            }
            return o.f52816a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(h0 h0Var, b<? super o> bVar) {
            return ((AnonymousClass2) create(h0Var, bVar)).invokeSuspend(o.f52816a);
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2", f = "SeedlingSdk.kt", l = {586, 596}, m = "invokeSuspend")
    public static final class C07082 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
        final /* synthetic */ Function1<Boolean, o> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$1", f = "SeedlingSdk.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
            final /* synthetic */ Function1<Boolean, o> $callback;
            final /* synthetic */ Context $context;
            final /* synthetic */ String $preMsg;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(String str, Context context, Function1<? super Boolean, o> function1, b<? super AnonymousClass1> bVar) {
                super(2, bVar);
                this.$preMsg = str;
                this.$context = context;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final b<o> create(Object obj, b<?> bVar) {
                return new AnonymousClass1(this.$preMsg, this.$context, this.$callback, bVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                ck.a.f7984a.c(SeedlingSdk.TAG, com.google.common.net.a.a(this.$preMsg, ", finally to entrancePkgName:", this.$context.getPackageName(), ", isSupportFluidCloud:false, because is not userUnlocked"), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                this.$callback.invoke(Boolean.FALSE);
                return o.f52816a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(h0 h0Var, b<? super o> bVar) {
                return ((AnonymousClass1) create(h0Var, bVar)).invokeSuspend(o.f52816a);
            }
        }

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$2", f = "SeedlingSdk.kt", l = {}, m = "invokeSuspend")
        public static final class C02552 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
            final /* synthetic */ Function1<Boolean, o> $callback;
            final /* synthetic */ Context $context;
            final /* synthetic */ String $preMsg;
            final /* synthetic */ boolean $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02552(String str, Context context, boolean z10, Function1<? super Boolean, o> function1, b<? super C02552> bVar) {
                super(2, bVar);
                this.$preMsg = str;
                this.$context = context;
                this.$result = z10;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final b<o> create(Object obj, b<?> bVar) {
                return new C02552(this.$preMsg, this.$context, this.$result, this.$callback, bVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                ck.a.f7984a.c(SeedlingSdk.TAG, this.$preMsg + ", finally to entrancePkgName:" + this.$context.getPackageName() + ", isSupportFluidCloud:" + this.$result, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                f.a("panta:sdk:isSupportFluidCloud.callback");
                this.$callback.invoke(Boolean.valueOf(this.$result));
                f.b();
                return o.f52816a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(h0 h0Var, b<? super o> bVar) {
                return ((C02552) create(h0Var, bVar)).invokeSuspend(o.f52816a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C07082(Context context, Function1<? super Boolean, o> function1, b<? super C07082> bVar) {
            super(2, bVar);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final b<o> create(Object obj, b<?> bVar) {
            return new C07082(this.$context, this.$callback, bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
            int i8 = this.label;
            if (i8 != 0) {
                if (i8 == 1) {
                    kotlin.b.b(obj);
                    return o.f52816a;
                }
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                return o.f52816a;
            }
            kotlin.b.b(obj);
            SeedlingSdk.INSTANCE.handleSaveContext(this.$context, "isSupportFluidCloud");
            boolean z10 = !SeedlingIntentUtil.isUserUnlocked(this.$context);
            UserUnlockManager userUnlockManager = UserUnlockManager.INSTANCE;
            userUnlockManager.init(this.$callback, z10);
            if (z10) {
                v0 v0Var = v0.f43867a;
                v1 v1Var = u.f6748a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1("callback normal context, isSupportFluidCloud", this.$context, this.$callback, null);
                this.label = 1;
                if (kotlinx.coroutines.f.e(this, v1Var, anonymousClass1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return o.f52816a;
            }
            userUnlockManager.release();
            boolean zQueryIsSupportFluidCloud$pantanal_client_release = SeedlingIntentUtil.queryIsSupportFluidCloud$pantanal_client_release(this.$context);
            v0 v0Var2 = v0.f43867a;
            v1 v1Var2 = u.f6748a;
            C02552 c02552 = new C02552("callback normal context, isSupportFluidCloud", this.$context, zQueryIsSupportFluidCloud$pantanal_client_release, this.$callback, null);
            this.label = 2;
            if (kotlinx.coroutines.f.e(this, v1Var2, c02552) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return o.f52816a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(h0 h0Var, b<? super o> bVar) {
            return ((C07082) create(h0Var, bVar)).invokeSuspend(o.f52816a);
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3", f = "SeedlingSdk.kt", l = {633, 647}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
        final /* synthetic */ Function1<Boolean, o> $callback;
        final /* synthetic */ IUserContext $userContext;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$1", f = "SeedlingSdk.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
            final /* synthetic */ Function1<Boolean, o> $callback;
            final /* synthetic */ String $preMsg;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(String str, Function1<? super Boolean, o> function1, b<? super AnonymousClass1> bVar) {
                super(2, bVar);
                this.$preMsg = str;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final b<o> create(Object obj, b<?> bVar) {
                return new AnonymousClass1(this.$preMsg, this.$callback, bVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                ck.a.f7984a.c(SeedlingSdk.TAG, com.google.common.net.a.a(this.$preMsg, ", finally to entrancePkgName:", SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release(), ", isSupportFluidCloud:false, because is not userUnlocked"), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                this.$callback.invoke(Boolean.FALSE);
                return o.f52816a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(h0 h0Var, b<? super o> bVar) {
                return ((AnonymousClass1) create(h0Var, bVar)).invokeSuspend(o.f52816a);
            }
        }

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$2", f = "SeedlingSdk.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
            final /* synthetic */ Function1<Boolean, o> $callback;
            final /* synthetic */ String $preMsg;
            final /* synthetic */ boolean $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(String str, boolean z10, Function1<? super Boolean, o> function1, b<? super AnonymousClass2> bVar) {
                super(2, bVar);
                this.$preMsg = str;
                this.$result = z10;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final b<o> create(Object obj, b<?> bVar) {
                return new AnonymousClass2(this.$preMsg, this.$result, this.$callback, bVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                ck.a.f7984a.c(SeedlingSdk.TAG, this.$preMsg + ", finally to entrancePkgName:" + SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release() + ", isSupportFluidCloud:" + this.$result, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                f.a("panta:sdk:isSupportFluidCloud.callback");
                this.$callback.invoke(Boolean.valueOf(this.$result));
                f.b();
                return o.f52816a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(h0 h0Var, b<? super o> bVar) {
                return ((AnonymousClass2) create(h0Var, bVar)).invokeSuspend(o.f52816a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(IUserContext iUserContext, Function1<? super Boolean, o> function1, b<? super AnonymousClass3> bVar) {
            super(2, bVar);
            this.$userContext = iUserContext;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final b<o> create(Object obj, b<?> bVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$userContext, this.$callback, bVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
            int i8 = this.label;
            if (i8 != 0) {
                if (i8 == 1) {
                    kotlin.b.b(obj);
                    return o.f52816a;
                }
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                return o.f52816a;
            }
            kotlin.b.b(obj);
            h0 h0Var = (h0) this.L$0;
            SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
            seedlingSdk.handleSaveContext(this.$userContext.getContext(), "isSupportFluidCloud with callback.");
            seedlingSdk.setCurUserContext$pantanal_client_release(this.$userContext);
            String packageName = this.$userContext.getContext().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "userContext.context.packageName");
            seedlingSdk.setEntrancePkgName$pantanal_client_release(packageName);
            boolean z10 = !SeedlingIntentUtil.isUserUnlocked(this.$userContext.getContext());
            UserUnlockManager userUnlockManager = UserUnlockManager.INSTANCE;
            userUnlockManager.init(this.$callback, z10);
            if (z10) {
                v0 v0Var = v0.f43867a;
                v1 v1Var = u.f6748a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1("callback userContext context, isSupportFluidCloud", this.$callback, null);
                this.label = 1;
                if (kotlinx.coroutines.f.e(this, v1Var, anonymousClass1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return o.f52816a;
            }
            userUnlockManager.release();
            boolean zQueryIsSupportFluidCloud$pantanal_client_release = SeedlingIntentUtil.queryIsSupportFluidCloud$pantanal_client_release(this.$userContext.getContext());
            ck.a aVar = ck.a.f7984a;
            StringBuilder sbA = com.coui.appcompat.grid.a.a("queryIsSupportFluidCloud finish result:", zQueryIsSupportFluidCloud$pantanal_client_release, OrderInfo.SCENE_DATA_ADD_SEP, seedlingSdk.isQuit$pantanal_client_release().get(), " SeedlingSdk:");
            sbA.append(h0Var);
            aVar.b(SeedlingSdk.TAG, sbA.toString(), false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            v0 v0Var2 = v0.f43867a;
            v1 v1Var2 = u.f6748a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2("callback userContext context, isSupportFluidCloud", zQueryIsSupportFluidCloud$pantanal_client_release, this.$callback, null);
            this.label = 2;
            if (kotlinx.coroutines.f.e(this, v1Var2, anonymousClass2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return o.f52816a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(h0 h0Var, b<? super o> bVar) {
            return ((AnonymousClass3) create(h0Var, bVar)).invokeSuspend(o.f52816a);
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$quit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$quit$1", f = "SeedlingSdk.kt", l = {471}, m = "invokeSuspend")
    public static final class C07091 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
        int label;

        public C07091(b<? super C07091> bVar) {
            super(2, bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final b<o> create(Object obj, b<?> bVar) {
            return new C07091(bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
            int i8 = this.label;
            if (i8 == 0) {
                kotlin.b.b(obj);
                ck.a.f7984a.c(SeedlingSdk.TAG, "begin PluginManager.sInstance.quit()", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                PluginManager sInstance = PluginManager.INSTANCE.getSInstance();
                this.label = 1;
                if (sInstance.quit$pantanal_client_release(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
            }
            return o.f52816a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(h0 h0Var, b<? super o> bVar) {
            return ((C07091) create(h0Var, bVar)).invokeSuspend(o.f52816a);
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$release$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/h0;", "Lzs/o;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @et.d(c = "com.oplus.seedling.sdk.SeedlingSdk$release$1", f = "SeedlingSdk.kt", l = {}, m = "invokeSuspend")
    public static final class C07101 extends SuspendLambda implements Function2<h0, b<? super o>, Object> {
        final /* synthetic */ String $method;
        final /* synthetic */ long $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07101(String str, long j8, b<? super C07101> bVar) {
            super(2, bVar);
            this.$method = str;
            this.$startTime = j8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final b<o> create(Object obj, b<?> bVar) {
            return new C07101(this.$method, this.$startTime, bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f41092a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
            ck.a aVar = ck.a.f7984a;
            aVar.c(SeedlingSdk.TAG, r0.f(this.$method, " Start release. in launch"), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            PluginManager.INSTANCE.getSInstance().release();
            aVar.c(SeedlingSdk.TAG, this.$method + " End release. in launch,cost " + (System.currentTimeMillis() - this.$startTime) + "ms", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return o.f52816a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(h0 h0Var, b<? super o> bVar) {
            return ((C07101) create(h0Var, bVar)).invokeSuspend(o.f52816a);
        }
    }

    private SeedlingSdk() {
    }

    private final InitCallback buildInitCallbackWrapper(final InitCallback entranceCallBack) {
        return new InitCallback() { // from class: com.oplus.seedling.sdk.SeedlingSdk.buildInitCallbackWrapper.1
            @Override // com.oplus.seedling.sdk.callback.InitCallback
            public void onFailed(int i8, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                v0 v0Var = v0.f43867a;
                kotlinx.coroutines.f.b(i0.a(u.f6748a), null, null, new SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1(i8, errorMsg, entranceCallBack, null), 3);
            }

            @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
            public void onPluginCheckUpdateResult(int i8, int i10, int i11, long j8) {
                ck.a.f7984a.c(SeedlingSdk.TAG, l.a("onPluginCheckUpdateResult. pkgName:", SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release()), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                v0 v0Var = v0.f43867a;
                kotlinx.coroutines.f.b(i0.a(u.f6748a), null, null, new SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1(entranceCallBack, i8, i10, i11, j8, null), 3);
            }

            @Override // com.oplus.seedling.sdk.callback.InitCallback
            public void onSuccess() {
                v0 v0Var = v0.f43867a;
                kotlinx.coroutines.f.b(i0.a(u.f6748a), null, null, new SeedlingSdk$buildInitCallbackWrapper$1$onSuccess$1(entranceCallBack, null), 3);
            }

            @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
            public void onPluginCheckUpdateResult(int i8, int i10) {
                ck.a aVar = ck.a.f7984a;
                StringBuilder sbA = g.a("onPluginCheckUpdateResult, pkgName:", SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release(), ", status=", i8, ", pluginType=");
                sbA.append(i10);
                aVar.c(SeedlingSdk.TAG, sbA.toString(), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                entranceCallBack.onPluginCheckUpdateResult(i8, i10);
            }
        };
    }

    private final void checkEngineType(EngineType engineType) {
        if (sEngineType == null) {
            setSEngineType$pantanal_client_release(engineType);
            return;
        }
        if (getSEngineType$pantanal_client_release() != engineType) {
            String str = "init different engine type, before " + getSEngineType$pantanal_client_release() + " now " + engineType;
            setSEngineType$pantanal_client_release(engineType);
            ck.a.f7984a.b(TAG, str, false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkIfNeedReInit() {
        if (preUserContext == null) {
            ck.a.f7984a.b(TAG, "checkIfNeedReInit,preUserContext is null,no need reinit", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return false;
        }
        IUserContext iUserContext = preUserContext;
        int userId = iUserContext != null ? iUserContext.getUserId() : -1;
        IUserContext iUserContext2 = curUserContext;
        int userId2 = iUserContext2 != null ? iUserContext2.getUserId() : -1;
        if (userId == userId2) {
            ck.a.f7984a.c(TAG, com.oplus.advice.components.seedling.core.card.base.baseui.b.a("checkIfNeedReInit,preUserId:", userId, " == curUserId:", userId2, ",no need reinit"), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return false;
        }
        ck.a.f7984a.b(TAG, com.oplus.advice.components.seedling.core.card.base.baseui.b.a("checkIfNeedReInit,preUserId:", userId, " != curUserId:", userId2, ", need reinit!"), false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doInit(Context context, EngineType engineType, InitCallback initCallback) {
        handleSaveContext(context, "doInit");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "appContext.packageName");
        entrancePkgName = packageName;
        checkEngineType(engineType);
        String str = entrancePkgName;
        int priority = Thread.currentThread().getPriority();
        SeedlingInitConfig seedlingInitConfig = initConfig;
        StringBuilder sbA = g.a("SeedlingSdk interface start to init, entrancePkgName:", str, ", entranceSdkVersion:1.3.130, 10030130, priority:", priority, ", initConfig:");
        sbA.append(seedlingInitConfig);
        ck.a.f7984a.c(TAG, sbA.toString(), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        PluginManager.INSTANCE.getSInstance().init(initCallback, initConfig);
    }

    private final h0 getInterfaceScope() {
        return (h0) interfaceScope.getValue();
    }

    private final void handleInitConfig() {
        SeedlingInitConfig seedlingInitConfig;
        Map<String, Object> extrasDataToEngine2;
        Boolean bool = isHostSupportBlur;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            SeedlingInitConfig seedlingInitConfig2 = initConfig;
            if (seedlingInitConfig2 != null) {
                seedlingInitConfig2.setNeedHostHandleCardBg(zBooleanValue);
            }
        }
        Boolean bool2 = isHostLightColor;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            SeedlingInitConfig seedlingInitConfig3 = initConfig;
            if (seedlingInitConfig3 != null) {
                seedlingInitConfig3.setHostLightColor(zBooleanValue2);
            }
        }
        Map<String, ? extends Object> map = extrasDataToEngine;
        if (map == null || (seedlingInitConfig = initConfig) == null || (extrasDataToEngine2 = seedlingInitConfig.getExtrasDataToEngine()) == null) {
            return;
        }
        extrasDataToEngine2.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSaveContext(Context context, String str) {
        String strA = h0.g.a("handleSaveContext,initSAppContext, pkgName:", context.getPackageName(), ",called from ", str);
        if (context.getApplicationContext() != null) {
            ck.a.f7984a.c(TAG, r0.f(strA, ", use applicationContext"), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            context = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context, "{\n            PantaLog.i…licationContext\n        }");
        } else {
            ck.a.f7984a.c(TAG, r0.f(strA, ", use appContext"), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        }
        setSAppContext$pantanal_client_release(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h0 initInterfaceScope() {
        return i0.a(new g1(DispatchersUtil.a(new a())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread initInterfaceScope$lambda$2(Runnable runnable) {
        Thread thread = new Thread(runnable, INIT_THREAD_NAME);
        thread.setPriority(10);
        return thread;
    }

    @JvmStatic
    public static final boolean isSeedlingSupport(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isQuit.get()) {
            ck.a.f7984a.b(TAG, " entrance is quit return false", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return false;
        }
        INSTANCE.handleSaveContext(context, "isSeedlingSupport");
        boolean zQueryIsSeedlingSupport$pantanal_client_release = SeedlingIntentUtil.queryIsSeedlingSupport$pantanal_client_release(context);
        ck.a.f7984a.c(TAG, com.oplus.advice.backrestore.adviceswitch.compat.a.a("isSeedlingSupport, finally to entrancePkgName:", context.getPackageName(), ", isSeedlingSupport:", zQueryIsSeedlingSupport$pantanal_client_release), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        return zQueryIsSeedlingSupport$pantanal_client_release;
    }

    @JvmStatic
    public static final boolean isSupportFluidCloud(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isQuit.get()) {
            ck.a.f7984a.b(TAG, " entrance is quit return false", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return false;
        }
        INSTANCE.handleSaveContext(context, "isSupportFluidCloud");
        boolean zQueryIsSupportFluidCloud$pantanal_client_release = SeedlingIntentUtil.queryIsSupportFluidCloud$pantanal_client_release(context);
        ck.a.f7984a.c(TAG, com.oplus.advice.backrestore.adviceswitch.compat.a.a("isSupportFluidCloud, finally to entrancePkgName:", context.getPackageName(), ", isSupportFluidCloud:", zQueryIsSupportFluidCloud$pantanal_client_release), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        return zQueryIsSupportFluidCloud$pantanal_client_release;
    }

    @JvmStatic
    public static final boolean isSupportSystemSendIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isQuit.get()) {
            ck.a.f7984a.b(TAG, " entrance is quit return false", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return false;
        }
        INSTANCE.handleSaveContext(context, "isSupportSystemSendIntent");
        boolean zQueryIsSystemSendIntentSupport$pantanal_client_release = SeedlingIntentUtil.queryIsSystemSendIntentSupport$pantanal_client_release(context);
        ck.a.f7984a.c(TAG, com.oplus.advice.backrestore.adviceswitch.compat.a.a("isSupportSystemSendIntent, finally to entrancePkgName:", context.getPackageName(), ", isSupportSystemSendIntent:", zQueryIsSystemSendIntentSupport$pantanal_client_release), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        return zQueryIsSystemSendIntentSupport$pantanal_client_release;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0019 A[ORIG_RETURN, RETURN] */
    @JvmStatic
    public static final boolean isSupportTryAgain(int errorCode) {
        switch (errorCode) {
            case 1000:
            case 1001:
            case 1002:
                return true;
            case 1003:
                return false;
            default:
                switch (errorCode) {
                    case 2001:
                    case 2007:
                        return true;
                    case 2002:
                    case 2003:
                    case 2004:
                    case 2005:
                    case 2006:
                        return false;
                    default:
                        ck.a.f7984a.b(TAG, h.a("isSupportTryAgain, errorCode:", errorCode, " is invalid"), false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                        return false;
                }
        }
    }

    @JvmStatic
    public static final void removeIsSupportFluidCloudCallBack(Function1<? super Boolean, o> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ck.a.f7984a.c(TAG, "removeIsSupportFluidCloudCallBack callback= " + callback, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        UserUnlockManager.INSTANCE.removeCallBack(callback);
    }

    public final ISeedlingManager gainSeedlingManager(int entranceType) {
        String strA = d1.h.a(entranceType, " gainSeedlingManager no callback");
        ck.a aVar = ck.a.f7984a;
        com.oplus.pantanal.log.common.a.C0239a.d(TAG, r0.f(strA, " begin "), false, null, 252);
        if (isInitialed.get() == 2) {
            com.oplus.pantanal.log.common.a.C0239a.d(TAG, v2.a.a(strA, " begin isInitialed:", isInitialed.get()), false, null, 252);
            return PluginManager.INSTANCE.getSInstance().gainSeedlingManager(entranceType);
        }
        aVar.b(TAG, entranceType + OrderInfo.SCENE_DATA_ADD_SEP + strA + " invoke failed, since it is not init", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        return null;
    }

    public final IUserContext getCurUserContext$pantanal_client_release() {
        return curUserContext;
    }

    public final boolean getEnableConfigurationChangeCallback() {
        return enableConfigurationChangeCallback;
    }

    public final AtomicBoolean getEnableInterruptCreatingCard$pantanal_client_release() {
        return enableInterruptCreatingCard;
    }

    public final String getEntrancePkgName$pantanal_client_release() {
        return entrancePkgName;
    }

    public final SeedlingInitConfig getInitConfig() {
        return initConfig;
    }

    public final IUserContext getPreUserContext$pantanal_client_release() {
        return preUserContext;
    }

    public final Context getSAppContext$pantanal_client_release() {
        Context context = sAppContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sAppContext");
        return null;
    }

    public final EngineType getSEngineType$pantanal_client_release() {
        EngineType engineType = sEngineType;
        if (engineType != null) {
            return engineType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sEngineType");
        return null;
    }

    public final DexClassLoader getSeedlingPluginClassLoader() {
        return PluginManager.INSTANCE.getSInstance().getPluginDexClassLoader();
    }

    public final void init(IUserContext userContext, EngineType engineType, InitCallback callback) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        preUserContext = curUserContext;
        curUserContext = userContext;
        ck.a.f7984a.c(TAG, androidx.datastore.preferences.core.f.f("start to init with userContext, pkgName:", userContext.getContext().getPackageName(), ", userId:", userContext.getUserId()), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        init(userContext.getContext(), engineType, callback);
    }

    public final AtomicInteger isInitialed$pantanal_client_release() {
        return isInitialed;
    }

    public final boolean isPluginSupportFeature(int feature) {
        if (isInitialed.get() != 2) {
            ck.a.f7984a.b(TAG, "isPluginSupportFeature return false because not initialized", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return false;
        }
        boolean zIsPluginSupportFeature$pantanal_client_release = PluginManager.INSTANCE.getSInstance().isPluginSupportFeature$pantanal_client_release(feature);
        ck.a.f7984a.c(TAG, com.coui.appcompat.toolbar.f.a("isPluginSupportFeature feature= ", feature, ",result= ", zIsPluginSupportFeature$pantanal_client_release), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        return zIsPluginSupportFeature$pantanal_client_release;
    }

    public final AtomicBoolean isQuit$pantanal_client_release() {
        return isQuit;
    }

    public final void notifyConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (isInitialed.get() != 2) {
            ck.a.f7984a.c(TAG, "notifyConfigurationChanged failed,because not init.", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return;
        }
        ck.a.f7984a.c(TAG, "notifyConfigurationChanged newConfig = " + newConfig, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        PluginManager.INSTANCE.getSInstance().dispatchConfigurationChanged$pantanal_client_release(newConfig);
    }

    public final void notifyHostBlurAbilityChanged(boolean z10, boolean z11, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        ck.a aVar = ck.a.f7984a;
        StringBuilder sbA = ka.o.a("notifyHostBlurAbilityChanged,initState = ", isInitialed.get(), ",isSupportBlur=", z10, ",isLightColor=");
        sbA.append(z11);
        sbA.append(",extras = ");
        sbA.append(extras);
        aVar.c(TAG, sbA.toString(), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        if (isInitialed.get() == 2) {
            PluginManager.INSTANCE.getSInstance().notifyHostBlurAbilityChanged(z10, z11, extras);
        }
        isHostSupportBlur = Boolean.valueOf(z10);
        isHostLightColor = Boolean.valueOf(z11);
        extrasDataToEngine = extras;
    }

    public final void notifyInterruptLoadingCard(boolean z10) {
        enableInterruptCreatingCard.set(z10);
        ck.a.f7984a.c(TAG, s1.a("notifyInterruptLoadingCard，enableInterrupt = ", enableInterruptCreatingCard.get()), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
    }

    public final void onTrimMemory(int i8) {
        if (isInitialed.get() != 2) {
            ck.a.f7984a.c(TAG, "onTrimMemory invoke failed, since it is not init", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        } else {
            ck.a.f7984a.c(TAG, o.f.a("onTrimMemory. level = ", i8), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            PluginManager.INSTANCE.getSInstance().onTrimMemory(i8);
        }
    }

    public final void quit() {
        ck.a.f7984a.c(TAG, "quit " + this, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        isQuit.set(true);
        ek.d.e(SeedlingSdk.class);
        kotlinx.coroutines.f.b(getInterfaceScope(), null, null, new C07091(null), 3);
    }

    public final void release() {
        ck.a aVar = ck.a.f7984a;
        aVar.c(TAG, o.f.a("release begin before compareAndSet, isInitialed:", isInitialed.get()), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isInitialed.compareAndSet(2, 1)) {
            aVar.c(TAG, o.f.a("release begin launch, isInitialed:", isInitialed.get()), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            kotlinx.coroutines.f.b(getInterfaceScope(), null, null, new C07101("release", jCurrentTimeMillis, null), 3);
            SeedlingInitConfig seedlingInitConfig = initConfig;
            if (seedlingInitConfig != null && seedlingInitConfig.getShouldNotifyCardServiceToInit()) {
                Context sAppContext$pantanal_client_release = getSAppContext$pantanal_client_release();
                SeedlingInitConfig seedlingInitConfig2 = initConfig;
                CardServiceEntranceHelper.requestDoReleaseInCardService(getSAppContext$pantanal_client_release(), ek.d.c(sAppContext$pantanal_client_release, seedlingInitConfig2 != null ? seedlingInitConfig2.getEntranceAuthorityName() : null));
            }
            enableInterruptCreatingCard.set(false);
        } else {
            aVar.c(TAG, "release fail, because has already release, just ignore", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        }
        isHostSupportBlur = null;
        isHostLightColor = null;
        extrasDataToEngine = null;
    }

    public final void setCurUserContext$pantanal_client_release(IUserContext iUserContext) {
        curUserContext = iUserContext;
    }

    public final void setEnableConfigurationChangeCallback(boolean z10) {
        if (z10) {
            PluginManager.INSTANCE.getSInstance().registerPluginContextConfigChange$pantanal_client_release();
        } else {
            PluginManager.INSTANCE.getSInstance().unregisterPluginContextConfigChange$pantanal_client_release();
        }
        enableConfigurationChangeCallback = z10;
    }

    public final void setEnableInterruptCreatingCard$pantanal_client_release(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        enableInterruptCreatingCard = atomicBoolean;
    }

    public final void setEntrancePkgName$pantanal_client_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        entrancePkgName = str;
    }

    public final void setInitialed$pantanal_client_release(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        isInitialed = atomicInteger;
    }

    public final void setPreUserContext$pantanal_client_release(IUserContext iUserContext) {
        preUserContext = iUserContext;
    }

    public final void setQuit$pantanal_client_release(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        isQuit = atomicBoolean;
    }

    public final void setSAppContext$pantanal_client_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        sAppContext = context;
    }

    public final void setSEngineType$pantanal_client_release(EngineType engineType) {
        Intrinsics.checkNotNullParameter(engineType, "<set-?>");
        sEngineType = engineType;
    }

    public final boolean shouldInterruptCreatingCard() {
        boolean z10 = enableInterruptCreatingCard.get();
        ck.a aVar = ck.a.f7984a;
        com.oplus.pantanal.log.common.a.C0239a.d(TAG, s1.a("shouldInterruptCreatingCard:", z10), false, null, 252);
        return z10;
    }

    public final void init(IUserContext userContext, SeedlingInitConfig initConfig2, InitCallback initCallback) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(initConfig2, "initConfig");
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        ck.a.f7984a.c(TAG, "start to init seedlingsdk with userContext = " + userContext + ", userId:" + userContext.getUserId() + ", initConfig:" + initConfig2, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        preUserContext = curUserContext;
        curUserContext = userContext;
        init(userContext.getContext(), initConfig2, initCallback);
    }

    @JvmStatic
    public static final void isSeedlingSupport(Context context, Function1<? super Boolean, o> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isQuit.get()) {
            ck.a.f7984a.b(TAG, " entrance is quit return false", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        } else {
            kotlinx.coroutines.f.b(INSTANCE.getInterfaceScope(), coroutineExceptionHandler, null, new AnonymousClass2(context, callback, null), 2);
        }
    }

    @JvmStatic
    public static final void isSupportFluidCloud(Context context, Function1<? super Boolean, o> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isQuit.get()) {
            ck.a.f7984a.b(TAG, " entrance is quit return false", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return;
        }
        ck.a.f7984a.c(TAG, "isSupportFluidCloud begin,context = " + context, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        kotlinx.coroutines.f.b(INSTANCE.getInterfaceScope(), coroutineExceptionHandler, null, new C07082(context, callback, null), 2);
    }

    public final void init(Context appContext, SeedlingInitConfig initConfig2, InitCallback initCallback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(initConfig2, "initConfig");
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        ck.a aVar = ck.a.f7984a;
        aVar.c(TAG, "init seedlingsdk with config = " + initConfig2, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        initConfig = initConfig2;
        handleInitConfig();
        f.a("panta:sdk:SeedlingSdk.init");
        init(appContext, initConfig2.getEngineType(), initCallback);
        f.b();
        if (initConfig2.getShouldNotifyCardServiceToInit()) {
            if (isQuit.get()) {
                aVar.c(TAG, "init with config, sdk is quit", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
                return;
            }
            f.a("panta:sdk:SeedlingSdk.requestDoInitChannelInCardService");
            CardServiceEntranceHelper.requestDoInitChannelInCardService(appContext, ek.d.c(appContext, initConfig2.getEntranceAuthorityName()));
            f.b();
            return;
        }
        aVar.c(TAG, "init with config,no need call card service to init.", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
    }

    @JvmStatic
    public static final void isSupportFluidCloud(IUserContext userContext, Function1<? super Boolean, o> callback) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ck.a aVar = ck.a.f7984a;
        int userId = userContext.getUserId();
        boolean z10 = isQuit.get();
        SeedlingSdk seedlingSdk = INSTANCE;
        StringBuilder sbA = ka.o.a("isSupportFluidCloud begin,userId = ", userId, OrderInfo.SCENE_DATA_ADD_SEP, z10, " SeedlingSdk:");
        sbA.append(seedlingSdk);
        aVar.c(TAG, sbA.toString(), (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        if (isQuit.get()) {
            aVar.b(TAG, " entrance is quit return false", false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        } else {
            kotlinx.coroutines.f.b(seedlingSdk.getInterfaceScope(), coroutineExceptionHandler, null, new AnonymousClass3(userContext, callback, null), 2);
        }
    }

    public final void init(Context appContext, EngineType engineType, InitCallback entranceCallBack) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(entranceCallBack, "entranceCallBack");
        InitCallback initCallbackBuildInitCallbackWrapper = buildInitCallbackWrapper(entranceCallBack);
        if (isQuit.get()) {
            ck.a.f7984a.c(TAG, "init with engineType, sdk is quit", (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
            return;
        }
        ck.a.f7984a.c(TAG, "SeedlingSdk begin init,engineType = " + engineType, (252 & 4) != 0 ? false : false, (252 & 8) != 0 ? "" : null, false, (252 & 32) != 0 ? 1 : 0, false, null);
        kotlinx.coroutines.f.b(getInterfaceScope(), null, null, new C07071(appContext, engineType, initCallbackBuildInitCallbackWrapper, null), 3);
    }
}
