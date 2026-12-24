package com.dragon.read.component.biz.impl.privilege;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.Message;
import android.widget.FrameLayout;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.covode.number.Covode;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.dragon.read.NsCommonDepend;
import com.dragon.read.app.App;
import com.dragon.read.base.Args;
import com.dragon.read.base.ssconfig.SsConfigMgr;
import com.dragon.read.base.util.ListUtils;
import com.dragon.read.base.util.LogWrapper;
import com.dragon.read.component.biz.api.NsVipApi;
import com.dragon.read.component.biz.api.NsVipDepend;
import com.dragon.read.component.biz.api.j1;
import com.dragon.read.component.biz.api.kmp.vip.IKmpPrivilegeManager;
import com.dragon.read.component.biz.api.kmp.vip.VipPrepareResult;
import com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager;
import com.dragon.read.component.biz.impl.absettings.OfflineReadInspireVideoOff;
import com.dragon.read.kmp.vip.impl.privilege.KmpPrivilegeManager;
import com.dragon.read.local.CacheWrapper;
import com.dragon.read.local.KvCacheMgr;
import com.dragon.read.model.NilRequest;
import com.dragon.read.model.NovelActionResponse;
import com.dragon.read.reader.util.JSONUtils;
import com.dragon.read.rpc.model.ConsumeSource;
import com.dragon.read.rpc.model.InfoData;
import com.dragon.read.rpc.model.PERMISSION_TYPE;
import com.dragon.read.rpc.model.PrivilegeSource;
import com.dragon.read.rpc.model.UserPrivilege;
import com.dragon.read.rpc.model.UserPrivilegeDownloadBookItem;
import com.dragon.read.rpc.model.VipCommonSubType;
import com.dragon.read.rpc.model.VipInfo;
import com.dragon.read.user.model.PrivilegeInfoModel;
import com.dragon.read.user.model.VipInfoModel;
import com.dragon.read.util.DragonRequestController;
import com.dragon.read.util.NumberUtils;
import com.dragon.read.util.RequestScene;
import com.dragon.read.util.ToastUtils;
import com.dragon.read.util.y7;
import com.dragon.read.widget.callback.Callback;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpeV2;
import com.ss.android.ugc.bytex.taskmonitor.proxy.HandlerDelegate;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PrivilegeManager implements IPrivilegeManager {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile PrivilegeManager f189615l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f189616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0.a f189617b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f189619d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f189621f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<VipInfoModel> f189626k;
    private VipInfoModel vipInfoModel;
    private final IKmpPrivilegeManager kmpManager = new com.dragon.read.kmp.vip.impl.privilege.x().privilegeManager();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f189618c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f189620e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f189622g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f189623h = KvCacheMgr.getPrivate(App.context(), "kv_new_user_free_privilege");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f189624i = new AtomicInteger(-1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f189625j = new a(Looper.getMainLooper());
    private final HashMap<String, PrivilegeInfoModel> privilegeModels = new HashMap<>();
    private Map<String, PrivilegeInfoModel> localPrivilegeModels = new HashMap();

    static {
        Covode.recordClassIndex(610679);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean canShowVipRelational();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native String getPrivilegeJson();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final String getTtsNaturePrivilegeId() {
        return "6703327493505422087";
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final String getTtsPrivilegeId() {
        return "7025948416286921516";
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean hasNoAdFollAllScene();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean hasNoAdForShortSeries();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean hasNoAdPrivilege();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean hasNoAdReadConsumptionPrivilege();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean hasPrivilege(String str);

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native int isBookAdFree(String str);

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean isForeverNoAd();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean isNoAd(String str);

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean isVip();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native boolean showPayVipEntranceInChapterEnd();

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public native void updateVipInfo(VipInfoModel vipInfoModel, boolean z19);

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final List<VipInfoModel> getAllVipInfo() {
        return this.f189626k;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final VipInfoModel getVipInfo() {
        return this.vipInfoModel;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getAudioDownloadPrivilege() {
        return getPrivilege("6836976852234408712");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getFansStickerPrivilege() {
        return getPrivilege("7036359604355224364");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public PrivilegeInfoModel getInspiresBook() {
        return getPrivilege("6703327536606089992");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public PrivilegeInfoModel getNoAdPrivilege() {
        return getPrivilege("6703327401314620167");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getReadConsumePrivilege() {
        return getPrivilege("7232191200411783994");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getSkipCardPrivilege() {
        return getPrivilege("7602149827249787710");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getTtsConsumptionPrivilege() {
        return getPrivilege("7025948416286921516");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getTtsNaturePrivilege() {
        return getPrivilege("6703327493505422087");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasAutoPagePrivilege() {
        return hasPrivilege("6836977122288866051");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasInspireBookPrivilege() {
        return hasPrivilege("6703327536606089992");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasOfflineReadingPrivilege() {
        return hasPrivilege("6703327578779816712");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasTtsConsumptionPrivilege() {
        return hasPrivilege("7025948416286921516");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasTtsNaturePrivilege() {
        return hasPrivilege("6703327493505422087");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasTtsNewUserPrivilege() {
        return hasPrivilege("7026654500215608108");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasVipShortSeriesPrivilege() {
        return hasPrivilege("7315003038136013631");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean adVipAvailable() {
        return NsCommonDepend.IMPL.acctManager().adVipAvailable();
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getCommentForbiddenPrivilege() {
        return this.privilegeModels.get("6885168538881889039");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final PrivilegeInfoModel getLocalOfflineReadPrivilege() {
        return this.localPrivilegeModels.get("local_offline_reading");
    }

    public boolean isKmpEnabled() {
        KmpPrivilegeManager.f305641a.getClass();
        return KmpPrivilegeManager.c();
    }

    public static PrivilegeManager getInstance() {
        if (f189615l == null) {
            synchronized (PrivilegeManager.class) {
                if (f189615l == null) {
                    f189615l = new PrivilegeManager();
                }
            }
        }
        return f189615l;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean canReadShortStory() {
        if (!isVip() && !c(VipCommonSubType.Default) && !c(VipCommonSubType.ShortStory)) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final void decreaseNewUserFreePrivilegeCount() {
        if (this.f189624i.get() > 0) {
            this.f189623h.edit().putInt("key_free_download_count", this.f189624i.decrementAndGet()).apply();
        }
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean enableOfflineReadForceStopDialogOff() {
        OfflineReadInspireVideoOff.f169801a.getClass();
        Object aBValue = SsConfigMgr.getABValue("offline_read_inspire_video_off_v683", OfflineReadInspireVideoOff.f169802b);
        Intrinsics.checkNotNullExpressionValue(aBValue, "");
        return ((OfflineReadInspireVideoOff) aBValue).enable;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasReadPaidBookPrivilege() {
        if (isKmpEnabled()) {
            return this.kmpManager.hasReadPaidBookPrivilege();
        }
        return hasPrivilege("7210376203117531962");
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasTtsPrivilege() {
        if (!hasTtsNewUserPrivilege() && !hasTtsConsumptionPrivilege() && !hasTtsNaturePrivilege()) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean isHasFansStickerPrivilege() {
        PrivilegeInfoModel fansStickerPrivilege = getFansStickerPrivilege();
        if (fansStickerPrivilege == null || (((long) ((int) fansStickerPrivilege.getExpireTime())) * 1000) - System.currentTimeMillis() <= 0) {
            return false;
        }
        return true;
    }

    public final void j() {
        LogWrapper.i("%1s 停止权益计时器", "PrivilegeManager");
        this.f189618c = false;
        if (this.f189625j.hasMessages(10002)) {
            this.f189625j.removeMessages(10002);
        }
    }

    public static c g() {
        c cVar = new c(NsCommonDepend.IMPL.acctManager().getUserId());
        cVar.f189630b = h(cVar, "key_privilege_cache_new", true);
        cVar.f189631c = h(cVar, "key_vip_info_cache_new", true);
        cVar.f189632d = h(cVar, "key_vip_info_cache_v589", true);
        cVar.f189633e = h(cVar, "key_local_privilege", false);
        return cVar;
    }

    public final VipCommonSubType a() {
        if (ListUtils.isEmpty(this.f189626k)) {
            int i19 = this.vipInfoModel.unionSource;
            if (i19 == 1967 || i19 == 0) {
                return null;
            }
            VipCommonSubType vipCommonSubType = VipCommonSubType.Default;
            if (!c(vipCommonSubType)) {
                return null;
            }
            return vipCommonSubType;
        }
        for (VipInfoModel vipInfoModel : this.f189626k) {
            int i29 = vipInfoModel.unionSource;
            if (i29 != 1967 && i29 != 0) {
                if (!c(vipInfoModel.subType)) {
                    return null;
                }
                return vipInfoModel.subType;
            }
        }
        return null;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Observable<NovelActionResponse> addCashPrivilege() {
        b0.f189638a.getClass();
        Observable<NovelActionResponse> observableObserveOn = y17.a.a().authAwemeCashRewardRxJava(new NilRequest()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "");
        return observableObserveOn;
    }

    public final boolean b() {
        boolean zIsVip;
        if (isKmpEnabled()) {
            zIsVip = this.kmpManager.isAnyVip();
        } else {
            if (!ListUtils.isEmpty(this.f189626k)) {
                Iterator<VipInfoModel> it9 = this.f189626k.iterator();
                while (it9.hasNext()) {
                    if ("1".equals(it9.next().isVip)) {
                        return false;
                    }
                }
            }
            zIsVip = isVip();
        }
        return !zIsVip;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean isAnyVip() {
        if (isKmpEnabled()) {
            return this.kmpManager.isAnyVip();
        }
        if (!ListUtils.isEmpty(this.f189626k)) {
            Iterator<VipInfoModel> it9 = this.f189626k.iterator();
            while (it9.hasNext()) {
                if ("1".equals(it9.next().isVip)) {
                    return true;
                }
            }
        }
        return isVip();
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean isFakeVipActive() {
        if (this.f189619d == null) {
            String userId = NsCommonDepend.IMPL.acctManager().getUserId();
            this.f189619d = Boolean.valueOf(CacheWrapper.c(App.context(), "kv_fake_vip_cache_").getBoolean("key_is_fake_vip_active" + userId, false));
        }
        return this.f189619d.booleanValue();
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean checkCommentForbidden() {
        boolean z19;
        int iCeil;
        PrivilegeInfoModel commentForbiddenPrivilege = getCommentForbiddenPrivilege();
        if (commentForbiddenPrivilege == null) {
            return false;
        }
        long expireTime = (commentForbiddenPrivilege.getExpireTime() * 1000) - System.currentTimeMillis();
        if (expireTime <= 0 && !commentForbiddenPrivilege.isForever()) {
            z19 = false;
        } else {
            z19 = true;
        }
        if (z19) {
            if (commentForbiddenPrivilege.isForever()) {
                ToastUtils.showCommonToastSafely("由于你严重违反社区公约，已被永久禁言");
                return true;
            }
            if (expireTime >= 0 && (iCeil = (int) Math.ceil(expireTime / 8.64E7f)) > 0) {
                LogWrapper.error("CommentForbiddenHelper", "用户被禁言,还剩 %s 天", Integer.valueOf(iCeil));
                ToastUtils.showCommonToastSafely(String.format("你多次发布低俗评论被禁言，%s天后解禁", Integer.valueOf(iCeil)));
                return true;
            }
        }
        return false;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasNewUserFreeDownloadPrivilege() {
        if (!this.f189623h.getBoolean("key_has_update_download_count", false)) {
            this.f189623h.edit().putBoolean("key_has_update_download_count", true).apply();
            this.f189623h.edit().putInt("key_free_download_count", 1).apply();
        }
        if (this.f189624i.get() == -1) {
            this.f189624i.set(this.f189623h.getInt("key_free_download_count", 0));
        }
        if (this.f189624i.get() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.dragon.read.component.biz.impl.privilege.k] */
    public PrivilegeManager() throws Throwable {
        b bVar = new b();
        this.f189617b = new m0.a(new Function0() { // from class: com.dragon.read.component.biz.impl.privilege.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PrivilegeManager privilegeManager = PrivilegeManager.f189615l;
                return NsCommonDepend.IMPL.acctManager().getUserId();
            }
        });
        ArrayList arrayList = new ArrayList();
        this.f189616a = arrayList;
        arrayList.add("6703327401314620167");
        arrayList.add("6703327493505422087");
        arrayList.add("6703327536606089992");
        arrayList.add("6703327578779816712");
        arrayList.add("6836977122288866051");
        arrayList.add("7025948416286921516");
        arrayList.add("7026654500215608108");
        arrayList.add("7313754740460884790");
        arrayList.add("7315003038136013631");
        App.registerLocalReceiver(bVar, "action_app_turn_to_front", "action_reading_user_login", "action_reading_user_logout");
        com.dragon.read.base.util.m.f152093d.b(new p());
        d();
    }

    public final void d() throws Throwable {
        LogWrapper.i("%1s 读取权益json", "PrivilegeManager");
        c cVarG = g();
        f(cVarG);
        Map mapJsonToMapSafe = JSONUtils.jsonToMapSafe(cVarG.f189630b, new m());
        j.f189650a.getClass();
        ArrayList arrayList = new ArrayList();
        if (mapJsonToMapSafe != null && (!mapJsonToMapSafe.isEmpty())) {
            try {
                Iterator it9 = mapJsonToMapSafe.entrySet().iterator();
                while (it9.hasNext()) {
                    PrivilegeInfoModel privilegeInfoModel = (PrivilegeInfoModel) ((Map.Entry) it9.next()).getValue();
                    if (privilegeInfoModel != null) {
                        j jVar = j.f189650a;
                        String id9 = privilegeInfoModel.getId();
                        if (id9 == null) {
                            id9 = "";
                        }
                        jVar.getClass();
                        j.a(id9).a(privilegeInfoModel);
                        arrayList.add(privilegeInfoModel);
                    }
                }
            } catch (Exception e19) {
                LogWrapper.e(e19.getMessage(), new Object[0]);
            }
        }
        updatePrivileges(arrayList, null);
        try {
            VipInfoModel vipInfoModel = (VipInfoModel) JSONUtils.fromJson(cVarG.f189631c, VipInfoModel.class);
            List<VipInfoModel> list = (List) JSONUtils.fromJson(cVarG.f189632d, new n().getType());
            updateVipInfo(vipInfoModel, true);
            k(list);
        } catch (Exception e29) {
            LogWrapper.e("parse vip info error:" + e29.getMessage(), new Object[0]);
            if (isKmpEnabled()) {
                updateVipInfo(null, true);
                k(null);
            }
        }
        try {
            this.localPrivilegeModels = JSONUtils.jsonToMapSafe(cVarG.f189633e, new o());
        } catch (Exception e39) {
            LogWrapper.e("parse local privilege error:" + e39.getMessage(), new Object[0]);
        }
        if (this.localPrivilegeModels == null) {
            this.localPrivilegeModels = new HashMap();
        }
    }

    /* JADX INFO: renamed from: com.dragon.read.component.biz.impl.privilege.PrivilegeManager$3, reason: invalid class name */
    public class AnonymousClass3 implements Function1<FrameLayout, Boolean> {
        public AnonymousClass3(PrivilegeManager privilegeManager) {
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FrameLayout frameLayout) {
            FrameLayout frameLayout2 = frameLayout;
            for (int i19 = 0; i19 < frameLayout2.getChildCount(); i19++) {
                if (NsVipDepend.IMPL.isBannerNoAdView(frameLayout2.getChildAt(i19))) {
                    return Boolean.FALSE;
                }
            }
            return Boolean.TRUE;
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) throws Throwable {
            if (intent.getAction() != null) {
                String action = intent.getAction();
                action.getClass();
                switch (action) {
                    case "action_reading_user_login":
                        LogWrapper.i("%1s 用户登陆状态发生变化，更新权益缓存和倒计时状态", "PrivilegeManager");
                        NsVipApi.IMPL.addVipForNewUserIfNeed();
                        PrivilegeManager.this.d();
                        break;
                    case "action_reading_user_logout":
                        LogWrapper.i("%1s 用户登陆状态发生变化，更新权益缓存和倒计时状态", "PrivilegeManager");
                        PrivilegeManager.this.i(intent.getStringExtra("key_previous_user_id"), false);
                        PrivilegeManager.this.d();
                        break;
                    case "action_app_turn_to_front":
                        LogWrapper.i("%1s 应用从后台切换至前台，触发更新权益", "PrivilegeManager");
                        NsCommonDepend.IMPL.acctManager().dispatchUpdateUserInfo(false);
                        break;
                }
            }
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f189629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f189630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f189631c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f189632d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f189633e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f189634f;

        static {
            Covode.recordClassIndex(610680);
        }

        public c(String str) {
            this.f189629a = str;
        }
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addNoAdPrivilege(k04.b bVar) {
        b0 b0Var = b0.f189638a;
        bVar.c("6703327401314620167");
        b0Var.getClass();
        return b0.c(bVar);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addSkipCardPrivilege(k04.b bVar) {
        b0 b0Var = b0.f189638a;
        bVar.c("7602149827249787710");
        b0Var.getClass();
        return b0.c(bVar);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addTtsConsumptionPrivilege(k04.b bVar) {
        b0 b0Var = b0.f189638a;
        bVar.c("7025948416286921516");
        b0Var.getClass();
        return b0.c(bVar);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addTtsNaturePrivilege(k04.b bVar) {
        b0 b0Var = b0.f189638a;
        bVar.c("6703327493505422087");
        b0Var.getClass();
        return b0.c(bVar);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public PrivilegeInfoModel getPrivilege(String str) {
        return this.privilegeModels.get(str);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public void setFakeVipActive(boolean z19) {
        i(NsCommonDepend.IMPL.acctManager().getUserId(), z19);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addReadPaidBookPrivilege(int i19) {
        return b0.f189638a.a(i19, PrivilegeSource.PrivilegeFromNewUser.getValue(), NumberUtils.parse("7210376203117531962", 0L));
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable consumeSkipCardPrivilege(k04.c cVar) {
        b0 b0Var = b0.f189638a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromSkipAd;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.LIMITED_TIMES;
        b0Var.getClass();
        return b0.e("7602149827249787710", 1L, consumeSource, cVar, permission_type);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final long getInspirePrivilegeId(int i19) {
        if (i19 != 0) {
            if (i19 != 1) {
                return 0L;
            }
            return NumberUtils.parse("6825868665112494095", 0L);
        }
        return NumberUtils.parse("6703327401314620167", 0L);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasLocalOfflineReadPrivilege(String str) {
        if (StringUtils.isEmpty(str) || getOfflineReadTime(str) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean checkIsInInspiresBooks(String str) {
        PrivilegeInfoModel inspiresBook;
        if (StringUtils.isEmpty(str) || (inspiresBook = getInspiresBook()) == null || inspiresBook.getInspiresBookPrivilege() == null || CollectionUtils.isEmpty(inspiresBook.getInspiresBookPrivilege().readEndBookIds) || !inspiresBook.getInspiresBookPrivilege().readEndBookIds.contains(str)) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final long getOfflineReadTime(String str) {
        PrivilegeInfoModel privilegeInfoModel;
        Map<String, PrivilegeInfoModel.OfflineReadBook> offlineReadBookMap;
        PrivilegeInfoModel.OfflineReadBook offlineReadBook;
        if (StringUtils.isEmpty(str) || (privilegeInfoModel = this.localPrivilegeModels.get("local_offline_reading")) == null || (offlineReadBookMap = privilegeInfoModel.getOfflineReadBookMap()) == null || (offlineReadBook = offlineReadBookMap.get(str)) == null) {
            return 0L;
        }
        return offlineReadBook.leftTime;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final VipInfoModel getVipInfo(VipCommonSubType vipCommonSubType) {
        if (!ListUtils.isEmpty(this.f189626k)) {
            for (VipInfoModel vipInfoModel : this.f189626k) {
                if (vipInfoModel.subType == vipCommonSubType) {
                    return vipInfoModel;
                }
            }
        }
        return null;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean gotLocalOfflineReadPrivilege(String str) {
        PrivilegeInfoModel privilegeInfoModel;
        Map<String, PrivilegeInfoModel.OfflineReadBook> offlineReadBookMap;
        if (StringUtils.isEmpty(str) || (privilegeInfoModel = this.localPrivilegeModels.get("local_offline_reading")) == null || (offlineReadBookMap = privilegeInfoModel.getOfflineReadBookMap()) == null || offlineReadBookMap.get(str) == null) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final boolean hasBookDownloadPrivilege(String str) {
        PrivilegeInfoModel privilege;
        Map<String, UserPrivilegeDownloadBookItem> downloadBookMap;
        UserPrivilegeDownloadBookItem userPrivilegeDownloadBookItem;
        if (str != null && (privilege = getPrivilege("6766572795204735752")) != null && privilege.available() && (downloadBookMap = privilege.getDownloadBookMap()) != null && (userPrivilegeDownloadBookItem = downloadBookMap.get(str)) != null) {
            try {
                if (Long.parseLong(userPrivilegeDownloadBookItem.expireTime) > System.currentTimeMillis() / 1000) {
                    return true;
                }
            } catch (Exception e19) {
                LogWrapper.e(e19.getMessage(), new Object[0]);
            }
        }
        return false;
    }

    public final void k(List<VipInfoModel> list) throws Throwable {
        LogWrapper.i("PrivilegeManager", "[updateVipInfoListByLocalCache] " + list);
        e(this.f189626k);
        this.f189626k = list;
        CacheWrapper.saveCurrentUserObject("key_vip_info_cache_v589", JSONUtils.toJson(this.f189626k), -1);
    }

    public class a extends HandlerDelegate {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (PrivilegeManager.this.isKmpEnabled()) {
                PrivilegeManager.this.j();
                return;
            }
            PrivilegeManager privilegeManager = PrivilegeManager.this;
            if (privilegeManager.f189618c) {
                a aVar = privilegeManager.f189625j;
                aVar.sendMessageDelayed(aVar.obtainMessage(10002), 1000L);
            }
            PrivilegeManager privilegeManager2 = PrivilegeManager.this;
            if (!privilegeManager2.isKmpEnabled()) {
                App.sendLocalBroadcast(new Intent("action_timer_tick"));
                if (privilegeManager2.f189622g) {
                    long j19 = privilegeManager2.f189621f;
                    if (j19 <= 0) {
                        privilegeManager2.f189622g = false;
                        NsCommonDepend.IMPL.acctManager().dispatchUpdateUserInfo();
                        LogWrapper.i("%1s 有权益到期，需要网络刷新权益信息", "PrivilegeManager");
                        return;
                    }
                    privilegeManager2.f189621f = j19 - 1000;
                }
            }
        }

        public a(Looper looper) {
            super(looper);
        }
    }

    public final boolean c(VipCommonSubType vipCommonSubType) {
        if (isKmpEnabled()) {
            if (vipCommonSubType == null || !this.kmpManager.De(vipCommonSubType.getValue())) {
                return false;
            }
            return true;
        }
        if (!ListUtils.isEmpty(this.f189626k)) {
            for (VipInfoModel vipInfoModel : this.f189626k) {
                if (vipInfoModel.subType == vipCommonSubType) {
                    return "1".equals(vipInfoModel.isVip);
                }
            }
        } else if (vipCommonSubType == VipCommonSubType.Default) {
            return isVip();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.dragon.read.component.biz.impl.privilege.l] */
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
    public final synchronized void f(c cVar) {
        KmpPrivilegeManager.f305641a.getClass();
        if (!KmpPrivilegeManager.c()) {
            return;
        }
        try {
            IKmpPrivilegeManager iKmpPrivilegeManager = this.kmpManager;
            NsCommonDepend nsCommonDepend = NsCommonDepend.IMPL;
            if (iKmpPrivilegeManager.f5(nsCommonDepend.acctManager().getUserId(), new zz3.b() { // from class: com.dragon.read.component.biz.impl.privilege.l
            }) == VipPrepareResult.NEEDS_LEGACY_IMPORT) {
                if (cVar == null) {
                    cVar = g();
                }
                zz3.d dVar = this.kmpManager.F().f561483a;
                if (dVar != null && cVar.f189629a.equals(nsCommonDepend.acctManager().getUserId())) {
                    this.kmpManager.aj(dVar, m0.a(cVar.f189630b, cVar.f189631c, cVar.f189632d, cVar.f189634f));
                }
            }
        } catch (Exception e19) {
            LogWrapper.e("%s prepare KMP VIP failed: %s", "PrivilegeManager", e19.getMessage());
        }
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final void updateVipInfoList(List<? extends VipInfo> list) throws Throwable {
        VipInfoModel vipInfoModel;
        LogWrapper.i("PrivilegeManager", "[updateVipInfoList] " + list);
        if (list == null) {
            this.f189626k = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (VipInfo vipInfo : list) {
            if (vipInfo != null) {
                vipInfoModel = new VipInfoModel(vipInfo.expireTime, vipInfo.isVip, vipInfo.leftTime, vipInfo.continueMonth, vipInfo.isUnionVip, vipInfo.unionSource, vipInfo.isAdVip, vipInfo.subType);
            } else {
                int i19 = VipInfoModel.f353071a;
                vipInfoModel = null;
            }
            if (vipInfoModel != null) {
                arrayList.add(vipInfoModel);
            }
        }
        e(arrayList);
        this.f189626k = arrayList;
        CacheWrapper.saveCurrentUserObject("key_vip_info_cache_v589", JSONUtils.toJson(this.f189626k), -1);
    }

    public final void e(List<VipInfoModel> list) {
        VipInfoModel next;
        boolean z19;
        boolean z29;
        boolean z39;
        j1.f168593a.getClass();
        boolean z49 = false;
        for (VipCommonSubType vipCommonSubType : (ArrayList) j1.f168600h) {
            VipInfoModel vipInfoModel = null;
            if (!ListUtils.isEmpty(this.f189626k)) {
                Iterator<VipInfoModel> it9 = this.f189626k.iterator();
                do {
                    if (it9.hasNext()) {
                        next = it9.next();
                    } else {
                        next = null;
                        break;
                    }
                } while (next.subType != vipCommonSubType);
            } else {
                next = null;
                break;
            }
            if (!ListUtils.isEmpty(list)) {
                for (VipInfoModel vipInfoModel2 : list) {
                    if (vipInfoModel2.subType == vipCommonSubType) {
                        vipInfoModel = vipInfoModel2;
                        break;
                    }
                }
            }
            if (next != null && "1".equals(next.isVip)) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (vipInfoModel != null && "1".equals(vipInfoModel.isVip)) {
                z29 = true;
            } else {
                z29 = false;
            }
            if (z19 != z29) {
                z39 = true;
            } else {
                z39 = false;
            }
            if (z39) {
                App.sendLocalBroadcast(new Intent(com.dragon.read.component.e.a(vipCommonSubType)));
                z49 = true;
            }
        }
        if (z49) {
            App.sendLocalBroadcast(new Intent("action_is_any_vip_changed"));
            DragonRequestController.INSTANCE.call(RequestScene.VipStatusChange);
        }
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final void updatePrivileges(List<? extends PrivilegeInfoModel> list, Args args) {
        updatePrivileges(list, args, null);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addAutoPagePrivilege(int i19, int i29) {
        return b0.f189638a.a(i19, i29, NumberUtils.parse("6836977122288866051", 0L));
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addNoAdAllScenePrivilege(int i19, int i29) {
        return b0.f189638a.a(i19, i29, NumberUtils.parse("7077535443348116268", 0L));
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addShortSeriesNoAdPrivilege(int i19, int i29) {
        return b0.f189638a.a(i19, i29, NumberUtils.parse("7313754740460884790", 0L));
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addVipPrivilege(int i19, int i29) {
        return b0.f189638a.a(i19, i29, NumberUtils.parse("6825868665112494095", 0L));
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addBookDownloadPrivilege(int i19, String str) {
        b0 b0Var = b0.f189638a;
        long j19 = NumberUtils.parse("6766572795204735752", 0L);
        b0Var.getClass();
        return b0.d(b0Var, j19, 1, i19, str, 0, null, 240);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addFreeVipPrivilege(int i19, Callback<UserPrivilege> callback) {
        b0 b0Var = b0.f189638a;
        long j19 = NumberUtils.parse("6825868665112494095", 0L);
        int value = PrivilegeSource.PrivilegeFromInspirePopup.getValue();
        b0Var.getClass();
        return b0.b(j19, i19, value, null, -1, null, null, callback);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addNoAdFreeVipPrivilege(int i19, Callback<UserPrivilege> callback) {
        b0 b0Var = b0.f189638a;
        long j19 = NumberUtils.parse("6825868665112494095", 0L);
        int value = PrivilegeSource.PrivilegeFromInspireAdVip.getValue();
        b0Var.getClass();
        return b0.b(j19, i19, value, null, -1, null, null, callback);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable consumeReadPrivilege(long j19, k04.c cVar) {
        b0 b0Var = b0.f189638a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromReadBook;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.CONSUME_TIME;
        b0Var.getClass();
        return b0.e("7232191200411783994", j19, consumeSource, cVar, permission_type);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable consumeTtsPrivilege(long j19, k04.c cVar) {
        String str;
        if (hasTtsNewUserPrivilege()) {
            str = "7026654500215608108";
        } else {
            str = "7025948416286921516";
        }
        String str2 = str;
        b0 b0Var = b0.f189638a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromListenBook;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.CONSUME_TIME;
        b0Var.getClass();
        return b0.e(str2, j19, consumeSource, cVar, permission_type);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable revokeBindDouYinNoAdPrivilege(long j19, k04.c cVar) {
        b0 b0Var = b0.f189638a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromAuthCancel;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.CONSUME_TIME;
        b0Var.getClass();
        return b0.e("6703327401314620167", j19, consumeSource, cVar, permission_type);
    }

    public final void i(String str, boolean z19) {
        if (isFakeVipActive() != z19) {
            this.f189619d = Boolean.valueOf(z19);
            CacheWrapper.c(App.context(), "kv_fake_vip_cache_").edit().putBoolean("key_is_fake_vip_active" + str, z19).apply();
        }
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final void updateKmpVip(InfoData infoData, boolean z19) {
        zz3.f fVar;
        Object objM1266constructorimpl;
        zz3.h hVar;
        List<UserPrivilege> listEmptyList;
        se6.f fVar2;
        Integer numValueOf;
        boolean z29;
        boolean z39;
        boolean z49;
        boolean z59;
        boolean z69;
        Object objM1266constructorimpl2;
        se6.f fVarF;
        ArrayList arrayList;
        if (!isKmpEnabled()) {
            return;
        }
        f(null);
        IKmpPrivilegeManager iKmpPrivilegeManager = this.kmpManager;
        VipInfoModel vipInfoModel = this.vipInfoModel;
        HashMap<String, PrivilegeInfoModel> map = this.privilegeModels;
        m0 m0Var = m0.f189660a;
        CheckNpeV2.throwNpe1(infoData, 0);
        if (!infoData.vipInfoNotAvailable) {
            m0 m0Var2 = m0.f189660a;
            try {
                Result.Companion companion = Result.Companion;
                VipInfo vipInfo = infoData.vipInfo;
                if (vipInfo != null) {
                    m0Var2.getClass();
                    fVarF = m0.f(vipInfo);
                } else {
                    fVarF = null;
                }
                List<VipInfo> list = infoData.vipInfoList;
                if (list != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (VipInfo vipInfo2 : list) {
                        if (vipInfo2 != null) {
                            m0Var2.getClass();
                            arrayList.add(m0.f(vipInfo2));
                        } else {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                    }
                } else {
                    arrayList = null;
                }
                objM1266constructorimpl2 = Result.m1266constructorimpl(new zz3.f(fVarF, arrayList));
            } catch (Throwable th9) {
                Result.Companion companion2 = Result.Companion;
                objM1266constructorimpl2 = Result.m1266constructorimpl(ResultKt.createFailure(th9));
            }
            Throwable thM1269exceptionOrNullimpl = Result.m1269exceptionOrNullimpl(objM1266constructorimpl2);
            if (thM1269exceptionOrNullimpl != null) {
                LogWrapper.w("VipStateAndroid: keep identity after conversion failure: %s", thM1269exceptionOrNullimpl.getClass().getSimpleName());
            }
            if (Result.m1272isFailureimpl(objM1266constructorimpl2)) {
                objM1266constructorimpl2 = null;
            }
            fVar = (zz3.f) objM1266constructorimpl2;
        } else {
            fVar = null;
        }
        if (infoData.privilegeAvailable) {
            try {
                Result.Companion companion3 = Result.Companion;
                if (z19 || (listEmptyList = infoData.privilege) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (UserPrivilege userPrivilege : listEmptyList) {
                    if (userPrivilege != null) {
                        String str = userPrivilege.f328843id;
                        if (str != null && str.length() != 0) {
                            z29 = false;
                        } else {
                            z29 = true;
                        }
                        if (!z29) {
                            for (String str2 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{userPrivilege.leftTime, userPrivilege.expireTime, userPrivilege.isForever})) {
                                if (str2 != null && str2.length() != 0) {
                                    z39 = false;
                                } else {
                                    z39 = true;
                                }
                                if (!z39 && StringsKt__StringNumberConversionsKt.toLongOrNull(str2) == null) {
                                    z49 = false;
                                } else {
                                    z49 = true;
                                }
                                if (!z49) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                            }
                        } else {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                j.f189650a.getClass();
                List listB = j.b(listEmptyList);
                if (map == null) {
                    map = new HashMap<>();
                    for (PrivilegeInfoModel privilegeInfoModel : (ArrayList) listB) {
                        map.put(privilegeInfoModel.getId(), privilegeInfoModel);
                    }
                }
                zz3.i iVarE = m0.e("6703327401314620167", map);
                zz3.i iVarE2 = m0.e("7077535443348116268", map);
                zz3.i iVarE3 = m0.e("7210376203117531962", map);
                Collection<PrivilegeInfoModel> collectionValues = map.values();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                for (PrivilegeInfoModel privilegeInfoModel2 : collectionValues) {
                    String id9 = privilegeInfoModel2.getId();
                    Intrinsics.checkNotNullExpressionValue(id9, "");
                    arrayList2.add(new zz3.j(id9, privilegeInfoModel2.getLeftTime(), privilegeInfoModel2.isCustomizeType()));
                }
                boolean zIsEmpty = map.isEmpty();
                if (vipInfoModel != null) {
                    String str3 = vipInfoModel.isVip;
                    String str4 = vipInfoModel.expireTime;
                    String str5 = vipInfoModel.leftTime;
                    Boolean boolValueOf = Boolean.valueOf(vipInfoModel.isAutoCharge);
                    Boolean boolValueOf2 = Boolean.valueOf(vipInfoModel.isUnionVip);
                    Integer numValueOf2 = Integer.valueOf(vipInfoModel.unionSource);
                    Boolean boolValueOf3 = Boolean.valueOf(vipInfoModel.isAdVip);
                    VipCommonSubType vipCommonSubType = vipInfoModel.subType;
                    if (vipCommonSubType != null) {
                        numValueOf = Integer.valueOf(vipCommonSubType.getValue());
                    } else {
                        numValueOf = null;
                    }
                    fVar2 = new se6.f(str3, str4, str5, boolValueOf, boolValueOf2, numValueOf2, boolValueOf3, numValueOf, 1064);
                } else {
                    fVar2 = null;
                }
                objM1266constructorimpl = Result.m1266constructorimpl(new zz3.h(iVarE, iVarE2, iVarE3, arrayList2, zIsEmpty, fVar2));
            } catch (Throwable th10) {
                Result.Companion companion4 = Result.Companion;
                objM1266constructorimpl = Result.m1266constructorimpl(ResultKt.createFailure(th10));
            }
            Throwable thM1269exceptionOrNullimpl2 = Result.m1269exceptionOrNullimpl(objM1266constructorimpl);
            if (thM1269exceptionOrNullimpl2 != null) {
                LogWrapper.w("VipStateAndroid: keep privileges after conversion failure: %s", thM1269exceptionOrNullimpl2.getClass().getSimpleName());
            }
            if (Result.m1272isFailureimpl(objM1266constructorimpl)) {
                objM1266constructorimpl = null;
            }
            hVar = (zz3.h) objM1266constructorimpl;
        } else {
            hVar = null;
        }
        if (fVar != null) {
            z59 = true;
        } else {
            z59 = false;
        }
        if (fVar == null) {
            fVar = new zz3.f(null, null);
        }
        if (hVar != null) {
            z69 = true;
        } else {
            z69 = false;
        }
        if (hVar == null) {
            hVar = new zz3.h(0);
        }
        iKmpPrivilegeManager.Pm(new zz3.l(z59, fVar, z69, hVar));
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addAudioDownloadPrivilege(int i19, int i29, String str) {
        b0 b0Var = b0.f189638a;
        long j19 = NumberUtils.parse("6836976852234408712", 0L);
        b0Var.getClass();
        return b0.d(b0Var, j19, i19, i29, str, 0, null, 240);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final Completable addVipPrivilege(int i19, int i29, String str) {
        b0 b0Var = b0.f189638a;
        long j19 = NumberUtils.parse("6825868665112494095", 0L);
        b0Var.getClass();
        return b0.d(b0Var, j19, i19, i29, null, -1, str, 192);
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final void onUserInfoUpdateFail(boolean z19, int i19, Args args) {
        this.f189620e = true;
        if (z19 && args != null) {
            long j19 = args.get("privilegeId", 0);
            c0.f189639a.getClass();
            c0.d(j19, i19);
        }
    }

    public static String h(c cVar, String str, boolean z19) {
        try {
            boolean zExists = cl6.t.a(CacheWrapper.e(cVar.f189629a, "public_dir")).f39880a.a(str).exists();
            Object objF = CacheWrapper.f(cVar.f189629a, str);
            if (objF instanceof String) {
                return (String) objF;
            }
            if (z19) {
                if (zExists || objF != null) {
                    cVar.f189634f = true;
                    return null;
                }
                return null;
            }
            return null;
        } catch (Exception e19) {
            if (z19) {
                cVar.f189634f = true;
            }
            LogWrapper.e("%s read legacy VIP cache failed: %s", "PrivilegeManager", e19.getMessage());
            return null;
        }
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final void updatePrivileges(List<? extends PrivilegeInfoModel> list, Args args, InfoData infoData) {
        List<? extends PrivilegeInfoModel> arrayList;
        long j19;
        boolean z19;
        boolean z29;
        boolean z39;
        y7 y7Var = new y7();
        LogWrapper.i("%1s 网络或本地获取到的权益列表：%2s", "PrivilegeManager", list);
        if (list == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = list;
        }
        LogWrapper.i("%1s 开始检查权益是否有变化", "PrivilegeManager");
        ArrayList<String> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<? extends PrivilegeInfoModel> it9 = arrayList.iterator();
        while (it9.hasNext()) {
            arrayList3.add(it9.next().getId());
        }
        boolean z49 = false;
        for (String str : (ArrayList) this.f189616a) {
            if (arrayList3.contains(str) != this.privilegeModels.containsKey(str)) {
                arrayList2.add(String.copyValueOf(str.toCharArray()));
                z49 = true;
            }
        }
        if (!z49) {
            LogWrapper.i("%1s 权益没有发生变化", "PrivilegeManager");
        }
        if (this.f189620e) {
            this.f189620e = false;
            ArrayList<PrivilegeInfoModel> arrayList4 = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<Map.Entry<String, PrivilegeInfoModel>> it10 = this.privilegeModels.entrySet().iterator();
            while (it10.hasNext()) {
                PrivilegeInfoModel value = it10.next().getValue();
                if (value != null && value.getExpireTime() < jCurrentTimeMillis) {
                    arrayList4.add(value);
                }
            }
            if (!CollectionUtils.isEmpty(arrayList4)) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                LogWrapper.i("%1s 上报未及时更新的权益", "PrivilegeManager");
                JSONObject jSONObject = new JSONObject();
                for (PrivilegeInfoModel privilegeInfoModel : arrayList4) {
                    if (privilegeInfoModel != null) {
                        try {
                            jSONObject.putOpt(privilegeInfoModel.getId(), Long.valueOf(jCurrentTimeMillis2 - privilegeInfoModel.getExpireTime()));
                        } catch (Exception unused) {
                        }
                    }
                }
                MonitorUtils.monitorEvent("user_profit_request_last_failed", null, jSONObject, null);
            }
        }
        this.privilegeModels.clear();
        long j29 = 0;
        if (args != null) {
            j19 = args.get("privilegeId", 0L);
        } else {
            j19 = 0;
        }
        boolean z59 = false;
        for (PrivilegeInfoModel privilegeInfoModel2 : arrayList) {
            if (privilegeInfoModel2 != null) {
                if (StringUtils.equal(String.valueOf(j19), privilegeInfoModel2.getId())) {
                    z59 = true;
                }
                this.privilegeModels.put(privilegeInfoModel2.getId(), privilegeInfoModel2);
            }
        }
        if (j19 != 0) {
            c0 c0Var = c0.f189639a;
            if (!z59) {
                j29 = -1;
            }
            c0Var.getClass();
            c0.d(j19, j29);
        }
        if (infoData != null) {
            if (list == null) {
                z39 = true;
            } else {
                z39 = false;
            }
            updateKmpVip(infoData, z39);
        }
        if (isKmpEnabled()) {
            j();
            this.f189622g = false;
            this.f189621f = -1L;
        } else {
            LogWrapper.i("%1s 本地权益信息更新 有权益: %2s, 权益计时器运行中: %3s", "PrivilegeManager", Boolean.valueOf(!this.privilegeModels.isEmpty()), Boolean.valueOf(this.f189618c));
            if (!this.privilegeModels.isEmpty()) {
                Iterator<Map.Entry<String, PrivilegeInfoModel>> it11 = this.privilegeModels.entrySet().iterator();
                long leftTime = -1;
                while (it11.hasNext()) {
                    PrivilegeInfoModel value2 = it11.next().getValue();
                    if (value2 != null) {
                        boolean zIsCustomizeType = value2.isCustomizeType();
                        if (value2.getLeftTime() < leftTime) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (leftTime == -1) {
                            z29 = true;
                        } else {
                            z29 = false;
                        }
                        if (!zIsCustomizeType && (z29 || z19)) {
                            leftTime = value2.getLeftTime();
                        }
                    }
                }
                VipInfoModel vipInfoModel = this.vipInfoModel;
                if (vipInfoModel != null && "1".equals(vipInfoModel.isVip)) {
                    try {
                        long j39 = Long.parseLong(this.vipInfoModel.leftTime);
                        if (j39 < leftTime) {
                            leftTime = j39;
                        }
                    } catch (Exception e19) {
                        e19.printStackTrace();
                    }
                }
                LogWrapper.info("PrivilegeManager", "shortestPrivilegeTimeMillis updated: " + leftTime, new Object[0]);
                if (leftTime > 0) {
                    if (leftTime < 60) {
                        leftTime = 60;
                    }
                    this.f189621f = leftTime * 1000;
                    this.f189622g = true;
                    if (!this.f189618c) {
                        if (isKmpEnabled()) {
                            j();
                        } else {
                            LogWrapper.i("%1s 开启权益计时器", "PrivilegeManager");
                            this.f189618c = true;
                            a aVar = this.f189625j;
                            aVar.sendMessageDelayed(aVar.obtainMessage(10002), 1000L);
                        }
                    }
                }
            } else {
                this.f189622g = false;
                this.f189621f = -1L;
                if (this.f189618c) {
                    j();
                }
            }
            LogWrapper.i("%1s minLeftTime: %2s", "PrivilegeManager", Long.valueOf(this.f189621f));
        }
        if (arrayList2.isEmpty()) {
            LogWrapper.info("PrivilegeManager", "没有权益发生变化, 权益更新数：%d", Integer.valueOf(arrayList.size()));
            for (PrivilegeInfoModel privilegeInfoModel3 : arrayList) {
                if (!"6703327493505422087".equals(privilegeInfoModel3.getId()) && !"7025948416286921516".equals(privilegeInfoModel3.getId())) {
                    if ("6703327401314620167".equals(privilegeInfoModel3.getId())) {
                        App.sendLocalBroadcast(new Intent("action_no_ad_changed").putExtra("privilege_id", privilegeInfoModel3.getId()).putExtra("key_is_content_updated", true));
                    }
                } else {
                    App.sendLocalBroadcast(new Intent("action_tts_changed").putExtra("key_is_content_updated", true));
                }
            }
        } else {
            for (String str2 : arrayList2) {
                str2.getClass();
                switch (str2) {
                    case "7232191200411783994":
                    case "6703327401314620167":
                        LogWrapper.i("%1s 免广告权益有变化", "PrivilegeManager");
                        Intent intent = new Intent("action_no_ad_changed");
                        intent.putExtra("privilege_id", str2);
                        App.sendLocalBroadcast(intent);
                        break;
                    case "6836977122288866051":
                        LogWrapper.i("%1s 自动阅读权益有变化", "PrivilegeManager");
                        App.sendLocalBroadcast(new Intent("action_auto_read_changed"));
                        break;
                    case "6703327493505422087":
                    case "7025948416286921516":
                        LogWrapper.i("%1s TTS权益有变化", "PrivilegeManager");
                        App.sendLocalBroadcast(new Intent("action_tts_changed"));
                        break;
                    case "7077535443348116268":
                        App.sendLocalBroadcast(new Intent("action_close_info_flow_ad"));
                        App.sendLocalBroadcast(new Intent("action_close_patch_ad"));
                        App.sendLocalBroadcast(new Intent("action_no_ad_changed"));
                        LogWrapper.i("%s 所有场景免广告权益有变化", "PrivilegeManager");
                        break;
                    case "6703327536606089992":
                        LogWrapper.i("%1s 激励数据权益权益有变化", "PrivilegeManager");
                        App.sendLocalBroadcast(new Intent("action_iblt_changed"));
                        break;
                    case "6885168538881889039":
                        LogWrapper.i("%1s 禁言[权益]有变化", "PrivilegeManager");
                        break;
                    case "7313754740460884790":
                        LogWrapper.i("%s 短剧免广权益有变化", "PrivilegeManager");
                        Intent intent2 = new Intent("action_no_ad_changed");
                        intent2.putExtra("privilege_id", str2);
                        App.sendLocalBroadcast(intent2);
                        break;
                    case "6703327578779816712":
                        LogWrapper.i("%1s 离线阅读权益有变化", "PrivilegeManager");
                        App.sendLocalBroadcast(new Intent("action_offline_reading_changed"));
                        break;
                    case "7315003038136013631":
                        LogWrapper.i("%s 短剧VIP权益有变化", "PrivilegeManager");
                        App.sendLocalBroadcast(new Intent("action_short_series_privilege_changed"));
                        break;
                }
            }
        }
        LogWrapper.i("%1s 网络或本地获取后缓存的权益列表：%2s,time = %s", "PrivilegeManager", this.privilegeModels, Long.valueOf(y7Var.a()));
        final m0.a aVar2 = this.f189617b;
        final String json = JSONUtils.toJson(this.privilegeModels);
        synchronized (aVar2) {
            CheckNpeV2.n("key_privilege_cache_new", json);
            final String strInvoke = aVar2.f189661a.invoke();
            aVar2.f189662b.invoke(new Runnable() { // from class: com.dragon.read.component.biz.impl.privilege.l0

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f189658c = "key_privilege_cache_new";

                @Override // java.lang.Runnable
                public final void run() {
                    m0.a aVar3 = aVar2;
                    aVar3.f189663c.invoke(strInvoke, this.f189658c, json);
                }
            });
        }
    }

    @Override // com.dragon.read.component.biz.api.manager.privilege.IPrivilegeManager
    public final void updateOfflineReadLocalPrivilege(String str, long j19, int i19, int i29) throws Throwable {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        PrivilegeInfoModel privilegeInfoModel = this.localPrivilegeModels.get("local_offline_reading");
        if (privilegeInfoModel == null) {
            if (j19 < 0) {
                j19 = 0;
            }
            PrivilegeInfoModel privilegeInfoModel2 = new PrivilegeInfoModel();
            privilegeInfoModel2.setId("local_offline_reading");
            privilegeInfoModel2.setLeftTime(j19);
            privilegeInfoModel2.setIsForever(i19);
            privilegeInfoModel2.setExpireTime(System.currentTimeMillis() + (1000 * j19));
            privilegeInfoModel2.setFrom(i29);
            HashMap map = new HashMap();
            map.put(str, new PrivilegeInfoModel.OfflineReadBook(str, j19));
            privilegeInfoModel2.setOfflineReadBookMap(map);
            this.localPrivilegeModels.put("local_offline_reading", privilegeInfoModel2);
        } else {
            if (j19 < 0) {
                j19 = 0;
            }
            Map<String, PrivilegeInfoModel.OfflineReadBook> offlineReadBookMap = privilegeInfoModel.getOfflineReadBookMap();
            if (offlineReadBookMap == null) {
                offlineReadBookMap = new HashMap<>();
                privilegeInfoModel.setOfflineReadBookMap(offlineReadBookMap);
            }
            PrivilegeInfoModel.OfflineReadBook offlineReadBook = offlineReadBookMap.get(str);
            if (offlineReadBook == null) {
                offlineReadBookMap.put(str, new PrivilegeInfoModel.OfflineReadBook(str, j19));
            } else {
                offlineReadBook.leftTime = j19;
            }
        }
        CacheWrapper.saveCurrentUserObject("key_local_privilege", JSONUtils.toJson(this.localPrivilegeModels), -1);
    }
}
