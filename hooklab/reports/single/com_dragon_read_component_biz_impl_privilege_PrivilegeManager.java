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
import com.dragon.read.component.biz.api.g1;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\download\Artk Projects\Android Artk tool\hooklab\reports\fanqie_dex\classes4.dex */
public class PrivilegeManager implements IPrivilegeManager {
    public static volatile PrivilegeManager l;
    public final List<String> a;
    public final m0.a b;
    public Boolean d;
    public long f;
    public List<VipInfoModel> k;
    private VipInfoModel vipInfoModel;
    private final IKmpPrivilegeManager kmpManager = new com.dragon.read.kmp.vip.impl.privilege.x().privilegeManager();
    public boolean c = false;
    public boolean e = false;
    public boolean g = false;
    public final SharedPreferences h = KvCacheMgr.getPrivate(App.context(), "kv_new_user_free_privilege");
    public final AtomicInteger i = new AtomicInteger(-1);
    public final a j = new a(Looper.getMainLooper());
    private final HashMap<String, PrivilegeInfoModel> privilegeModels = new HashMap<>();
    private Map<String, PrivilegeInfoModel> localPrivilegeModels = new HashMap();

    static {
        Covode.recordClassIndex(609355);
    }

    public native boolean canShowVipRelational();

    public native String getPrivilegeJson();

    public final String getTtsNaturePrivilegeId() {
        return "6703327493505422087";
    }

    public final String getTtsPrivilegeId() {
        return "7025948416286921516";
    }

    public native boolean hasNoAdFollAllScene();

    public native boolean hasNoAdForShortSeries();

    public native boolean hasNoAdPrivilege();

    public native boolean hasNoAdReadConsumptionPrivilege();

    public native boolean hasPrivilege(String str);

    public native int isBookAdFree(String str);

    public native boolean isForeverNoAd();

    public native boolean isNoAd(String str);

    public native boolean isVip();

    public native boolean showPayVipEntranceInChapterEnd();

    public native void updateVipInfo(VipInfoModel vipInfoModel, boolean z);

    public final List<VipInfoModel> getAllVipInfo() {
        return this.k;
    }

    public final VipInfoModel getVipInfo() {
        return this.vipInfoModel;
    }

    public final PrivilegeInfoModel getAudioDownloadPrivilege() {
        return getPrivilege("6836976852234408712");
    }

    public final PrivilegeInfoModel getFansStickerPrivilege() {
        return getPrivilege("7036359604355224364");
    }

    public PrivilegeInfoModel getInspiresBook() {
        return getPrivilege("6703327536606089992");
    }

    public PrivilegeInfoModel getNoAdPrivilege() {
        return getPrivilege("6703327401314620167");
    }

    public final PrivilegeInfoModel getReadConsumePrivilege() {
        return getPrivilege("7232191200411783994");
    }

    public final PrivilegeInfoModel getSkipCardPrivilege() {
        return getPrivilege("7602149827249787710");
    }

    public final PrivilegeInfoModel getTtsConsumptionPrivilege() {
        return getPrivilege("7025948416286921516");
    }

    public final PrivilegeInfoModel getTtsNaturePrivilege() {
        return getPrivilege("6703327493505422087");
    }

    public final boolean hasAutoPagePrivilege() {
        return hasPrivilege("6836977122288866051");
    }

    public final boolean hasInspireBookPrivilege() {
        return hasPrivilege("6703327536606089992");
    }

    public final boolean hasOfflineReadingPrivilege() {
        return hasPrivilege("6703327578779816712");
    }

    public final boolean hasTtsConsumptionPrivilege() {
        return hasPrivilege("7025948416286921516");
    }

    public final boolean hasTtsNaturePrivilege() {
        return hasPrivilege("6703327493505422087");
    }

    public final boolean hasTtsNewUserPrivilege() {
        return hasPrivilege("7026654500215608108");
    }

    public final boolean hasVipShortSeriesPrivilege() {
        return hasPrivilege("7315003038136013631");
    }

    public final boolean adVipAvailable() {
        return NsCommonDepend.IMPL.acctManager().adVipAvailable();
    }

    public final PrivilegeInfoModel getCommentForbiddenPrivilege() {
        return this.privilegeModels.get("6885168538881889039");
    }

    public final PrivilegeInfoModel getLocalOfflineReadPrivilege() {
        return this.localPrivilegeModels.get("local_offline_reading");
    }

    public boolean isKmpEnabled() {
        KmpPrivilegeManager.a.getClass();
        return KmpPrivilegeManager.c();
    }

    public static PrivilegeManager getInstance() {
        if (l == null) {
            synchronized (PrivilegeManager.class) {
                if (l == null) {
                    l = new PrivilegeManager();
                }
            }
        }
        return l;
    }

    public final boolean canReadShortStory() {
        if (!isVip() && !c(VipCommonSubType.Default) && !c(VipCommonSubType.ShortStory)) {
            return false;
        }
        return true;
    }

    public final void decreaseNewUserFreePrivilegeCount() {
        if (this.i.get() > 0) {
            this.h.edit().putInt("key_free_download_count", this.i.decrementAndGet()).apply();
        }
    }

    public final boolean enableOfflineReadForceStopDialogOff() {
        OfflineReadInspireVideoOff.a.getClass();
        Object aBValue = SsConfigMgr.getABValue("offline_read_inspire_video_off_v683", OfflineReadInspireVideoOff.b);
        Intrinsics.checkNotNullExpressionValue(aBValue, "");
        return ((OfflineReadInspireVideoOff) aBValue).enable;
    }

    public final boolean hasReadPaidBookPrivilege() {
        if (isKmpEnabled()) {
            return this.kmpManager.hasReadPaidBookPrivilege();
        }
        return hasPrivilege("7210376203117531962");
    }

    public final boolean hasTtsPrivilege() {
        if (!hasTtsNewUserPrivilege() && !hasTtsConsumptionPrivilege() && !hasTtsNaturePrivilege()) {
            return false;
        }
        return true;
    }

    public final boolean isHasFansStickerPrivilege() {
        PrivilegeInfoModel fansStickerPrivilege = getFansStickerPrivilege();
        if (fansStickerPrivilege == null || (((long) ((int) fansStickerPrivilege.getExpireTime())) * 1000) - System.currentTimeMillis() <= 0) {
            return false;
        }
        return true;
    }

    public final void j() {
        LogWrapper.i("%1s 停止权益计时器", new Object[]{"PrivilegeManager"});
        this.c = false;
        if (this.j.hasMessages(10002)) {
            this.j.removeMessages(10002);
        }
    }

    public static c g() {
        c cVar = new c(NsCommonDepend.IMPL.acctManager().getUserId());
        cVar.b = h(cVar, "key_privilege_cache_new", true);
        cVar.c = h(cVar, "key_vip_info_cache_new", true);
        cVar.d = h(cVar, "key_vip_info_cache_v589", true);
        cVar.e = h(cVar, "key_local_privilege", false);
        return cVar;
    }

    public final VipCommonSubType a() {
        if (ListUtils.isEmpty(this.k)) {
            int i = this.vipInfoModel.unionSource;
            if (i == 1967 || i == 0) {
                return null;
            }
            VipCommonSubType vipCommonSubType = VipCommonSubType.Default;
            if (!c(vipCommonSubType)) {
                return null;
            }
            return vipCommonSubType;
        }
        for (VipInfoModel vipInfoModel : this.k) {
            int i2 = vipInfoModel.unionSource;
            if (i2 != 1967 && i2 != 0) {
                if (!c(vipInfoModel.subType)) {
                    return null;
                }
                return vipInfoModel.subType;
            }
        }
        return null;
    }

    public final Observable<NovelActionResponse> addCashPrivilege() {
        b0.a.getClass();
        Observable<NovelActionResponse> observableObserveOn = l07.a.a().authAwemeCashRewardRxJava(new NilRequest()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "");
        return observableObserveOn;
    }

    public final boolean b() {
        boolean zIsVip;
        if (isKmpEnabled()) {
            zIsVip = this.kmpManager.isAnyVip();
        } else {
            if (!ListUtils.isEmpty(this.k)) {
                Iterator<VipInfoModel> it = this.k.iterator();
                while (it.hasNext()) {
                    if ("1".equals(it.next().isVip)) {
                        return false;
                    }
                }
            }
            zIsVip = isVip();
        }
        return !zIsVip;
    }

    public final boolean isAnyVip() {
        if (isKmpEnabled()) {
            return this.kmpManager.isAnyVip();
        }
        if (!ListUtils.isEmpty(this.k)) {
            Iterator<VipInfoModel> it = this.k.iterator();
            while (it.hasNext()) {
                if ("1".equals(it.next().isVip)) {
                    return true;
                }
            }
        }
        return isVip();
    }

    public final boolean isFakeVipActive() {
        if (this.d == null) {
            String userId = NsCommonDepend.IMPL.acctManager().getUserId();
            this.d = Boolean.valueOf(CacheWrapper.c(App.context(), "kv_fake_vip_cache_").getBoolean("key_is_fake_vip_active" + userId, false));
        }
        return this.d.booleanValue();
    }

    public final boolean checkCommentForbidden() {
        boolean z;
        int iCeil;
        PrivilegeInfoModel commentForbiddenPrivilege = getCommentForbiddenPrivilege();
        if (commentForbiddenPrivilege == null) {
            return false;
        }
        long expireTime = (commentForbiddenPrivilege.getExpireTime() * 1000) - System.currentTimeMillis();
        if (expireTime <= 0 && !commentForbiddenPrivilege.isForever()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (commentForbiddenPrivilege.isForever()) {
                ToastUtils.showCommonToastSafely("由于你严重违反社区公约，已被永久禁言");
                return true;
            }
            if (expireTime >= 0 && (iCeil = (int) Math.ceil(expireTime / 8.64E7f)) > 0) {
                LogWrapper.error("CommentForbiddenHelper", "用户被禁言,还剩 %s 天", new Object[]{Integer.valueOf(iCeil)});
                ToastUtils.showCommonToastSafely(String.format("你多次发布低俗评论被禁言，%s天后解禁", Integer.valueOf(iCeil)));
                return true;
            }
        }
        return false;
    }

    public final boolean hasNewUserFreeDownloadPrivilege() {
        if (!this.h.getBoolean("key_has_update_download_count", false)) {
            this.h.edit().putBoolean("key_has_update_download_count", true).apply();
            this.h.edit().putInt("key_free_download_count", 1).apply();
        }
        if (this.i.get() == -1) {
            this.i.set(this.h.getInt("key_free_download_count", 0));
        }
        if (this.i.get() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.dragon.read.component.biz.impl.privilege.k] */
    public PrivilegeManager() {
        b bVar = new b();
        this.b = new m0.a(new Function0() { // from class: com.dragon.read.component.biz.impl.privilege.k
            public final Object invoke() {
                PrivilegeManager privilegeManager = PrivilegeManager.l;
                return NsCommonDepend.IMPL.acctManager().getUserId();
            }
        });
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add("6703327401314620167");
        arrayList.add("6703327493505422087");
        arrayList.add("6703327536606089992");
        arrayList.add("6703327578779816712");
        arrayList.add("6836977122288866051");
        arrayList.add("7025948416286921516");
        arrayList.add("7026654500215608108");
        arrayList.add("7313754740460884790");
        arrayList.add("7315003038136013631");
        App.registerLocalReceiver(bVar, new String[]{"action_app_turn_to_front", "action_reading_user_login", "action_reading_user_logout"});
        com.dragon.read.base.util.m.d.b(new p());
        d();
    }

    public final void d() {
        LogWrapper.i("%1s 读取权益json", new Object[]{"PrivilegeManager"});
        c cVarG = g();
        f(cVarG);
        Map mapJsonToMapSafe = JSONUtils.jsonToMapSafe(cVarG.b, new m());
        j.a.getClass();
        ArrayList arrayList = new ArrayList();
        if (mapJsonToMapSafe != null && (!mapJsonToMapSafe.isEmpty())) {
            try {
                Iterator it = mapJsonToMapSafe.entrySet().iterator();
                while (it.hasNext()) {
                    PrivilegeInfoModel privilegeInfoModel = (PrivilegeInfoModel) ((Map.Entry) it.next()).getValue();
                    if (privilegeInfoModel != null) {
                        j jVar = j.a;
                        String id = privilegeInfoModel.getId();
                        if (id == null) {
                            id = "";
                        }
                        jVar.getClass();
                        j.a(id).a(privilegeInfoModel);
                        arrayList.add(privilegeInfoModel);
                    }
                }
            } catch (Exception e) {
                LogWrapper.e(e.getMessage(), new Object[0]);
            }
        }
        updatePrivileges(arrayList, null);
        try {
            VipInfoModel vipInfoModel = (VipInfoModel) JSONUtils.fromJson(cVarG.c, VipInfoModel.class);
            List<VipInfoModel> list = (List) JSONUtils.fromJson(cVarG.d, new n().getType());
            updateVipInfo(vipInfoModel, true);
            k(list);
        } catch (Exception e2) {
            LogWrapper.e("parse vip info error:" + e2.getMessage(), new Object[0]);
            if (isKmpEnabled()) {
                updateVipInfo(null, true);
                k(null);
            }
        }
        try {
            this.localPrivilegeModels = JSONUtils.jsonToMapSafe(cVarG.e, new o());
        } catch (Exception e3) {
            LogWrapper.e("parse local privilege error:" + e3.getMessage(), new Object[0]);
        }
        if (this.localPrivilegeModels == null) {
            this.localPrivilegeModels = new HashMap();
        }
    }

    /* JADX INFO: renamed from: com.dragon.read.component.biz.impl.privilege.PrivilegeManager$3, reason: invalid class name */
    public class AnonymousClass3 implements Function1<FrameLayout, Boolean> {
        public AnonymousClass3(PrivilegeManager privilegeManager) {
        }

        public final Object invoke(Object obj) {
            FrameLayout frameLayout = (FrameLayout) obj;
            for (int i = 0; i < frameLayout.getChildCount(); i++) {
                if (NsVipDepend.IMPL.isBannerNoAdView(frameLayout.getChildAt(i))) {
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
        public final void onReceive(Context context, Intent intent) {
            if (intent.getAction() != null) {
                String action = intent.getAction();
                action.getClass();
                switch (action) {
                    case "action_reading_user_login":
                        LogWrapper.i("%1s 用户登陆状态发生变化，更新权益缓存和倒计时状态", new Object[]{"PrivilegeManager"});
                        NsVipApi.IMPL.addVipForNewUserIfNeed();
                        PrivilegeManager.this.d();
                        break;
                    case "action_reading_user_logout":
                        LogWrapper.i("%1s 用户登陆状态发生变化，更新权益缓存和倒计时状态", new Object[]{"PrivilegeManager"});
                        PrivilegeManager.this.i(intent.getStringExtra("key_previous_user_id"), false);
                        PrivilegeManager.this.d();
                        break;
                    case "action_app_turn_to_front":
                        LogWrapper.i("%1s 应用从后台切换至前台，触发更新权益", new Object[]{"PrivilegeManager"});
                        NsCommonDepend.IMPL.acctManager().dispatchUpdateUserInfo(false);
                        break;
                }
            }
        }
    }

    public static final class c {
        public final String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public boolean f;

        static {
            Covode.recordClassIndex(609356);
        }

        public c(String str) {
            this.a = str;
        }
    }

    public final Completable addNoAdPrivilege(yz3.b bVar) {
        b0 b0Var = b0.a;
        bVar.c("6703327401314620167");
        b0Var.getClass();
        return b0.c(bVar);
    }

    public final Completable addSkipCardPrivilege(yz3.b bVar) {
        b0 b0Var = b0.a;
        bVar.c("7602149827249787710");
        b0Var.getClass();
        return b0.c(bVar);
    }

    public final Completable addTtsConsumptionPrivilege(yz3.b bVar) {
        b0 b0Var = b0.a;
        bVar.c("7025948416286921516");
        b0Var.getClass();
        return b0.c(bVar);
    }

    public final Completable addTtsNaturePrivilege(yz3.b bVar) {
        b0 b0Var = b0.a;
        bVar.c("6703327493505422087");
        b0Var.getClass();
        return b0.c(bVar);
    }

    public PrivilegeInfoModel getPrivilege(String str) {
        return this.privilegeModels.get(str);
    }

    public void setFakeVipActive(boolean z) {
        i(NsCommonDepend.IMPL.acctManager().getUserId(), z);
    }

    public final Completable addReadPaidBookPrivilege(int i) {
        return b0.a.a(i, PrivilegeSource.PrivilegeFromNewUser.getValue(), NumberUtils.parse("7210376203117531962", 0L));
    }

    public final Completable consumeSkipCardPrivilege(yz3.c cVar) {
        b0 b0Var = b0.a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromSkipAd;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.LIMITED_TIMES;
        b0Var.getClass();
        return b0.e("7602149827249787710", 1L, consumeSource, cVar, permission_type);
    }

    public final long getInspirePrivilegeId(int i) {
        if (i != 0) {
            if (i != 1) {
                return 0L;
            }
            return NumberUtils.parse("6825868665112494095", 0L);
        }
        return NumberUtils.parse("6703327401314620167", 0L);
    }

    public final boolean hasLocalOfflineReadPrivilege(String str) {
        if (StringUtils.isEmpty(str) || getOfflineReadTime(str) <= 0) {
            return false;
        }
        return true;
    }

    public final boolean checkIsInInspiresBooks(String str) {
        PrivilegeInfoModel inspiresBook;
        if (StringUtils.isEmpty(str) || (inspiresBook = getInspiresBook()) == null || inspiresBook.getInspiresBookPrivilege() == null || CollectionUtils.isEmpty(inspiresBook.getInspiresBookPrivilege().readEndBookIds) || !inspiresBook.getInspiresBookPrivilege().readEndBookIds.contains(str)) {
            return false;
        }
        return true;
    }

    public final long getOfflineReadTime(String str) {
        PrivilegeInfoModel privilegeInfoModel;
        Map offlineReadBookMap;
        PrivilegeInfoModel.OfflineReadBook offlineReadBook;
        if (StringUtils.isEmpty(str) || (privilegeInfoModel = this.localPrivilegeModels.get("local_offline_reading")) == null || (offlineReadBookMap = privilegeInfoModel.getOfflineReadBookMap()) == null || (offlineReadBook = (PrivilegeInfoModel.OfflineReadBook) offlineReadBookMap.get(str)) == null) {
            return 0L;
        }
        return offlineReadBook.leftTime;
    }

    public final VipInfoModel getVipInfo(VipCommonSubType vipCommonSubType) {
        if (!ListUtils.isEmpty(this.k)) {
            for (VipInfoModel vipInfoModel : this.k) {
                if (vipInfoModel.subType == vipCommonSubType) {
                    return vipInfoModel;
                }
            }
        }
        return null;
    }

    public final boolean gotLocalOfflineReadPrivilege(String str) {
        PrivilegeInfoModel privilegeInfoModel;
        Map offlineReadBookMap;
        if (StringUtils.isEmpty(str) || (privilegeInfoModel = this.localPrivilegeModels.get("local_offline_reading")) == null || (offlineReadBookMap = privilegeInfoModel.getOfflineReadBookMap()) == null || offlineReadBookMap.get(str) == null) {
            return false;
        }
        return true;
    }

    public final boolean hasBookDownloadPrivilege(String str) {
        PrivilegeInfoModel privilege;
        Map downloadBookMap;
        UserPrivilegeDownloadBookItem userPrivilegeDownloadBookItem;
        if (str != null && (privilege = getPrivilege("6766572795204735752")) != null && privilege.available() && (downloadBookMap = privilege.getDownloadBookMap()) != null && (userPrivilegeDownloadBookItem = (UserPrivilegeDownloadBookItem) downloadBookMap.get(str)) != null) {
            try {
                if (Long.parseLong(userPrivilegeDownloadBookItem.expireTime) > System.currentTimeMillis() / 1000) {
                    return true;
                }
            } catch (Exception e) {
                LogWrapper.e(e.getMessage(), new Object[0]);
            }
        }
        return false;
    }

    public final void k(List<VipInfoModel> list) {
        LogWrapper.i("PrivilegeManager", new Object[]{"[updateVipInfoListByLocalCache] " + list});
        e(this.k);
        this.k = list;
        CacheWrapper.saveCurrentUserObject("key_vip_info_cache_v589", JSONUtils.toJson(this.k), -1);
    }

    public class a extends HandlerDelegate {
        public final void handleMessage(Message message) {
            if (PrivilegeManager.this.isKmpEnabled()) {
                PrivilegeManager.this.j();
                return;
            }
            PrivilegeManager privilegeManager = PrivilegeManager.this;
            if (privilegeManager.c) {
                HandlerDelegate handlerDelegate = privilegeManager.j;
                handlerDelegate.sendMessageDelayed(handlerDelegate.obtainMessage(10002), 1000L);
            }
            PrivilegeManager privilegeManager2 = PrivilegeManager.this;
            if (!privilegeManager2.isKmpEnabled()) {
                App.sendLocalBroadcast(new Intent("action_timer_tick"));
                if (privilegeManager2.g) {
                    long j = privilegeManager2.f;
                    if (j <= 0) {
                        privilegeManager2.g = false;
                        NsCommonDepend.IMPL.acctManager().dispatchUpdateUserInfo();
                        LogWrapper.i("%1s 有权益到期，需要网络刷新权益信息", new Object[]{"PrivilegeManager"});
                        return;
                    }
                    privilegeManager2.f = j - 1000;
                }
            }
        }

        public a(Looper looper) {
            super(looper);
        }
    }

    public final boolean c(VipCommonSubType vipCommonSubType) {
        if (isKmpEnabled()) {
            if (vipCommonSubType == null || !this.kmpManager.je(vipCommonSubType.getValue())) {
                return false;
            }
            return true;
        }
        if (!ListUtils.isEmpty(this.k)) {
            for (VipInfoModel vipInfoModel : this.k) {
                if (vipInfoModel.subType == vipCommonSubType) {
                    return "1".equals(vipInfoModel.isVip);
                }
            }
        } else if (vipCommonSubType == VipCommonSubType.Default) {
            return isVip();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.dragon.read.component.biz.impl.privilege.l] */
    public final synchronized void f(c cVar) {
        try {
            KmpPrivilegeManager.a.getClass();
            if (!KmpPrivilegeManager.c()) {
                return;
            }
            try {
                IKmpPrivilegeManager iKmpPrivilegeManager = this.kmpManager;
                NsCommonDepend nsCommonDepend = NsCommonDepend.IMPL;
                if (iKmpPrivilegeManager.Y4(nsCommonDepend.acctManager().getUserId(), (l) new nz3.b() { // from class: com.dragon.read.component.biz.impl.privilege.l
                }) == VipPrepareResult.NEEDS_LEGACY_IMPORT) {
                    if (cVar == null) {
                        cVar = g();
                    }
                    nz3.d dVar = this.kmpManager.E().a;
                    if (dVar != null && cVar.a.equals(nsCommonDepend.acctManager().getUserId())) {
                        this.kmpManager.Bk(dVar, m0.a(cVar.b, cVar.c, cVar.d, cVar.f));
                    }
                }
            } catch (Exception e) {
                LogWrapper.e("%s prepare KMP VIP failed: %s", new Object[]{"PrivilegeManager", e.getMessage()});
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void updateVipInfoList(List<? extends VipInfo> list) {
        VipInfoModel vipInfoModel;
        LogWrapper.i("PrivilegeManager", new Object[]{"[updateVipInfoList] " + list});
        if (list == null) {
            this.k = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (VipInfo vipInfo : list) {
            if (vipInfo != null) {
                vipInfoModel = new VipInfoModel(vipInfo.expireTime, vipInfo.isVip, vipInfo.leftTime, vipInfo.continueMonth, vipInfo.isUnionVip, vipInfo.unionSource, vipInfo.isAdVip, vipInfo.subType);
            } else {
                int i = VipInfoModel.a;
                vipInfoModel = null;
            }
            if (vipInfoModel != null) {
                arrayList.add(vipInfoModel);
            }
        }
        e(arrayList);
        this.k = arrayList;
        CacheWrapper.saveCurrentUserObject("key_vip_info_cache_v589", JSONUtils.toJson(this.k), -1);
    }

    public final void e(List<VipInfoModel> list) {
        VipInfoModel next;
        boolean z;
        boolean z2;
        boolean z3;
        g1.a.getClass();
        boolean z4 = false;
        for (VipCommonSubType vipCommonSubType : (ArrayList) g1.h) {
            VipInfoModel vipInfoModel = null;
            if (!ListUtils.isEmpty(this.k)) {
                Iterator<VipInfoModel> it = this.k.iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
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
                z = true;
            } else {
                z = false;
            }
            if (vipInfoModel != null && "1".equals(vipInfoModel.isVip)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                App.sendLocalBroadcast(new Intent(com.dragon.read.component.e.a(vipCommonSubType)));
                z4 = true;
            }
        }
        if (z4) {
            App.sendLocalBroadcast(new Intent("action_is_any_vip_changed"));
            DragonRequestController.INSTANCE.call(RequestScene.VipStatusChange);
        }
    }

    public final void updatePrivileges(List<? extends PrivilegeInfoModel> list, Args args) {
        updatePrivileges(list, args, null);
    }

    public final Completable addAutoPagePrivilege(int i, int i2) {
        return b0.a.a(i, i2, NumberUtils.parse("6836977122288866051", 0L));
    }

    public final Completable addNoAdAllScenePrivilege(int i, int i2) {
        return b0.a.a(i, i2, NumberUtils.parse("7077535443348116268", 0L));
    }

    public final Completable addShortSeriesNoAdPrivilege(int i, int i2) {
        return b0.a.a(i, i2, NumberUtils.parse("7313754740460884790", 0L));
    }

    public final Completable addVipPrivilege(int i, int i2) {
        return b0.a.a(i, i2, NumberUtils.parse("6825868665112494095", 0L));
    }

    public final Completable addBookDownloadPrivilege(int i, String str) {
        b0 b0Var = b0.a;
        long j = NumberUtils.parse("6766572795204735752", 0L);
        b0Var.getClass();
        return b0.d(b0Var, j, 1, i, str, 0, null, 240);
    }

    public final Completable addFreeVipPrivilege(int i, Callback<UserPrivilege> callback) {
        b0 b0Var = b0.a;
        long j = NumberUtils.parse("6825868665112494095", 0L);
        int value = PrivilegeSource.PrivilegeFromInspirePopup.getValue();
        b0Var.getClass();
        return b0.b(j, i, value, null, -1, null, null, callback);
    }

    public final Completable addNoAdFreeVipPrivilege(int i, Callback<UserPrivilege> callback) {
        b0 b0Var = b0.a;
        long j = NumberUtils.parse("6825868665112494095", 0L);
        int value = PrivilegeSource.PrivilegeFromInspireAdVip.getValue();
        b0Var.getClass();
        return b0.b(j, i, value, null, -1, null, null, callback);
    }

    public final Completable consumeReadPrivilege(long j, yz3.c cVar) {
        b0 b0Var = b0.a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromReadBook;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.CONSUME_TIME;
        b0Var.getClass();
        return b0.e("7232191200411783994", j, consumeSource, cVar, permission_type);
    }

    public final Completable consumeTtsPrivilege(long j, yz3.c cVar) {
        String str;
        if (hasTtsNewUserPrivilege()) {
            str = "7026654500215608108";
        } else {
            str = "7025948416286921516";
        }
        String str2 = str;
        b0 b0Var = b0.a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromListenBook;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.CONSUME_TIME;
        b0Var.getClass();
        return b0.e(str2, j, consumeSource, cVar, permission_type);
    }

    public final Completable revokeBindDouYinNoAdPrivilege(long j, yz3.c cVar) {
        b0 b0Var = b0.a;
        ConsumeSource consumeSource = ConsumeSource.ConsumeFromAuthCancel;
        PERMISSION_TYPE permission_type = PERMISSION_TYPE.CONSUME_TIME;
        b0Var.getClass();
        return b0.e("6703327401314620167", j, consumeSource, cVar, permission_type);
    }

    public final void i(String str, boolean z) {
        if (isFakeVipActive() != z) {
            this.d = Boolean.valueOf(z);
            CacheWrapper.c(App.context(), "kv_fake_vip_cache_").edit().putBoolean("key_is_fake_vip_active" + str, z).apply();
        }
    }

    public final void updateKmpVip(InfoData infoData, boolean z) {
        nz3.f fVar;
        Object obj;
        nz3.h hVar;
        List<UserPrivilege> listEmptyList;
        fd6.f fVar2;
        Integer numValueOf;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object obj2;
        fd6.f fVarF;
        ArrayList arrayList;
        if (!isKmpEnabled()) {
            return;
        }
        f(null);
        IKmpPrivilegeManager iKmpPrivilegeManager = this.kmpManager;
        VipInfoModel vipInfoModel = this.vipInfoModel;
        HashMap<String, PrivilegeInfoModel> map = this.privilegeModels;
        m0 m0Var = m0.a;
        CheckNpeV2.throwNpe1(infoData, 0);
        if (!infoData.vipInfoNotAvailable) {
            m0 m0Var2 = m0.a;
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
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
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
                obj2 = Result.constructor-impl(new nz3.f(fVarF, arrayList));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                LogWrapper.w("VipStateAndroid: keep identity after conversion failure: %s", new Object[]{th2.getClass().getSimpleName()});
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            fVar = (nz3.f) obj2;
        } else {
            fVar = null;
        }
        if (infoData.privilegeAvailable) {
            try {
                Result.Companion companion3 = Result.Companion;
                if (z || (listEmptyList = infoData.privilege) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                for (UserPrivilege userPrivilege : listEmptyList) {
                    if (userPrivilege != null) {
                        String str = userPrivilege.id;
                        if (str != null && str.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            for (String str2 : CollectionsKt.listOf(new String[]{userPrivilege.leftTime, userPrivilege.expireTime, userPrivilege.isForever})) {
                                if (str2 != null && str2.length() != 0) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (!z3 && StringsKt.toLongOrNull(str2) == null) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (!z4) {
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
                j.a.getClass();
                List listB = j.b(listEmptyList);
                if (map == null) {
                    map = new HashMap<>();
                    for (PrivilegeInfoModel privilegeInfoModel : (ArrayList) listB) {
                        map.put(privilegeInfoModel.getId(), privilegeInfoModel);
                    }
                }
                nz3.i iVarE = m0.e("6703327401314620167", map);
                nz3.i iVarE2 = m0.e("7077535443348116268", map);
                nz3.i iVarE3 = m0.e("7210376203117531962", map);
                Collection<PrivilegeInfoModel> collectionValues = map.values();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
                for (PrivilegeInfoModel privilegeInfoModel2 : collectionValues) {
                    String id = privilegeInfoModel2.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "");
                    arrayList2.add(new nz3.j(id, privilegeInfoModel2.getLeftTime(), privilegeInfoModel2.isCustomizeType()));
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
                    fVar2 = new fd6.f(str3, str4, str5, boolValueOf, boolValueOf2, numValueOf2, boolValueOf3, numValueOf, 1064);
                } else {
                    fVar2 = null;
                }
                obj = Result.constructor-impl(new nz3.h(iVarE, iVarE2, iVarE3, arrayList2, zIsEmpty, fVar2));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            Throwable th5 = Result.exceptionOrNull-impl(obj);
            if (th5 != null) {
                LogWrapper.w("VipStateAndroid: keep privileges after conversion failure: %s", new Object[]{th5.getClass().getSimpleName()});
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            hVar = (nz3.h) obj;
        } else {
            hVar = null;
        }
        if (fVar != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (fVar == null) {
            fVar = new nz3.f((fd6.f) null, (List) null);
        }
        if (hVar != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (hVar == null) {
            hVar = new nz3.h(0);
        }
        iKmpPrivilegeManager.wn(new nz3.l(z5, fVar, z6, hVar));
    }

    public final Completable addAudioDownloadPrivilege(int i, int i2, String str) {
        b0 b0Var = b0.a;
        long j = NumberUtils.parse("6836976852234408712", 0L);
        b0Var.getClass();
        return b0.d(b0Var, j, i, i2, str, 0, null, 240);
    }

    public final Completable addVipPrivilege(int i, int i2, String str) {
        b0 b0Var = b0.a;
        long j = NumberUtils.parse("6825868665112494095", 0L);
        b0Var.getClass();
        return b0.d(b0Var, j, i, i2, null, -1, str, 192);
    }

    public final void onUserInfoUpdateFail(boolean z, int i, Args args) {
        this.e = true;
        if (z && args != null) {
            long j = args.get("privilegeId", 0);
            c0.a.getClass();
            c0.d(j, i);
        }
    }

    public static String h(c cVar, String str, boolean z) {
        try {
            boolean zExists = pj6.t.a(CacheWrapper.e(cVar.a, "public_dir")).a.a(str).exists();
            Object objF = CacheWrapper.f(cVar.a, str);
            if (objF instanceof String) {
                return (String) objF;
            }
            if (z) {
                if (zExists || objF != null) {
                    cVar.f = true;
                    return null;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            if (z) {
                cVar.f = true;
            }
            LogWrapper.e("%s read legacy VIP cache failed: %s", new Object[]{"PrivilegeManager", e.getMessage()});
            return null;
        }
    }

    public final void updatePrivileges(List<? extends PrivilegeInfoModel> list, Args args, InfoData infoData) {
        List<? extends PrivilegeInfoModel> arrayList;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        y7 y7Var = new y7();
        LogWrapper.i("%1s 网络或本地获取到的权益列表：%2s", new Object[]{"PrivilegeManager", list});
        if (list == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = list;
        }
        LogWrapper.i("%1s 开始检查权益是否有变化", new Object[]{"PrivilegeManager"});
        ArrayList<String> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<? extends PrivilegeInfoModel> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(it.next().getId());
        }
        boolean z4 = false;
        for (String str : (ArrayList) this.a) {
            if (arrayList3.contains(str) != this.privilegeModels.containsKey(str)) {
                arrayList2.add(String.copyValueOf(str.toCharArray()));
                z4 = true;
            }
        }
        if (!z4) {
            LogWrapper.i("%1s 权益没有发生变化", new Object[]{"PrivilegeManager"});
        }
        if (this.e) {
            this.e = false;
            ArrayList<PrivilegeInfoModel> arrayList4 = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<Map.Entry<String, PrivilegeInfoModel>> it2 = this.privilegeModels.entrySet().iterator();
            while (it2.hasNext()) {
                PrivilegeInfoModel value = it2.next().getValue();
                if (value != null && value.getExpireTime() < jCurrentTimeMillis) {
                    arrayList4.add(value);
                }
            }
            if (!CollectionUtils.isEmpty(arrayList4)) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                LogWrapper.i("%1s 上报未及时更新的权益", new Object[]{"PrivilegeManager"});
                JSONObject jSONObject = new JSONObject();
                for (PrivilegeInfoModel privilegeInfoModel : arrayList4) {
                    if (privilegeInfoModel != null) {
                        try {
                            jSONObject.putOpt(privilegeInfoModel.getId(), Long.valueOf(jCurrentTimeMillis2 - privilegeInfoModel.getExpireTime()));
                        } catch (Exception unused) {
                        }
                    }
                }
                MonitorUtils.monitorEvent("user_profit_request_last_failed", (JSONObject) null, jSONObject, (JSONObject) null);
            }
        }
        this.privilegeModels.clear();
        long j2 = 0;
        if (args != null) {
            j = args.get("privilegeId", 0L);
        } else {
            j = 0;
        }
        boolean z5 = false;
        for (PrivilegeInfoModel privilegeInfoModel2 : arrayList) {
            if (privilegeInfoModel2 != null) {
                if (StringUtils.equal(String.valueOf(j), privilegeInfoModel2.getId())) {
                    z5 = true;
                }
                this.privilegeModels.put(privilegeInfoModel2.getId(), privilegeInfoModel2);
            }
        }
        if (j != 0) {
            c0 c0Var = c0.a;
            if (!z5) {
                j2 = -1;
            }
            c0Var.getClass();
            c0.d(j, j2);
        }
        if (infoData != null) {
            if (list == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            updateKmpVip(infoData, z3);
        }
        if (isKmpEnabled()) {
            j();
            this.g = false;
            this.f = -1L;
        } else {
            LogWrapper.i("%1s 本地权益信息更新 有权益: %2s, 权益计时器运行中: %3s", new Object[]{"PrivilegeManager", Boolean.valueOf(!this.privilegeModels.isEmpty()), Boolean.valueOf(this.c)});
            if (!this.privilegeModels.isEmpty()) {
                Iterator<Map.Entry<String, PrivilegeInfoModel>> it3 = this.privilegeModels.entrySet().iterator();
                long leftTime = -1;
                while (it3.hasNext()) {
                    PrivilegeInfoModel value2 = it3.next().getValue();
                    if (value2 != null) {
                        boolean zIsCustomizeType = value2.isCustomizeType();
                        if (value2.getLeftTime() < leftTime) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (leftTime == -1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!zIsCustomizeType && (z2 || z)) {
                            leftTime = value2.getLeftTime();
                        }
                    }
                }
                VipInfoModel vipInfoModel = this.vipInfoModel;
                if (vipInfoModel != null && "1".equals(vipInfoModel.isVip)) {
                    try {
                        long j3 = Long.parseLong(this.vipInfoModel.leftTime);
                        if (j3 < leftTime) {
                            leftTime = j3;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                LogWrapper.info("PrivilegeManager", "shortestPrivilegeTimeMillis updated: " + leftTime, new Object[0]);
                if (leftTime > 0) {
                    if (leftTime < 60) {
                        leftTime = 60;
                    }
                    this.f = leftTime * 1000;
                    this.g = true;
                    if (!this.c) {
                        if (isKmpEnabled()) {
                            j();
                        } else {
                            LogWrapper.i("%1s 开启权益计时器", new Object[]{"PrivilegeManager"});
                            this.c = true;
                            HandlerDelegate handlerDelegate = this.j;
                            handlerDelegate.sendMessageDelayed(handlerDelegate.obtainMessage(10002), 1000L);
                        }
                    }
                }
            } else {
                this.g = false;
                this.f = -1L;
                if (this.c) {
                    j();
                }
            }
            LogWrapper.i("%1s minLeftTime: %2s", new Object[]{"PrivilegeManager", Long.valueOf(this.f)});
        }
        if (arrayList2.isEmpty()) {
            LogWrapper.info("PrivilegeManager", "没有权益发生变化, 权益更新数：%d", new Object[]{Integer.valueOf(arrayList.size())});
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
                        LogWrapper.i("%1s 免广告权益有变化", new Object[]{"PrivilegeManager"});
                        Intent intent = new Intent("action_no_ad_changed");
                        intent.putExtra("privilege_id", str2);
                        App.sendLocalBroadcast(intent);
                        break;
                    case "6836977122288866051":
                        LogWrapper.i("%1s 自动阅读权益有变化", new Object[]{"PrivilegeManager"});
                        App.sendLocalBroadcast(new Intent("action_auto_read_changed"));
                        break;
                    case "6703327493505422087":
                    case "7025948416286921516":
                        LogWrapper.i("%1s TTS权益有变化", new Object[]{"PrivilegeManager"});
                        App.sendLocalBroadcast(new Intent("action_tts_changed"));
                        break;
                    case "7077535443348116268":
                        App.sendLocalBroadcast(new Intent("action_close_info_flow_ad"));
                        App.sendLocalBroadcast(new Intent("action_close_patch_ad"));
                        App.sendLocalBroadcast(new Intent("action_no_ad_changed"));
                        LogWrapper.i("%s 所有场景免广告权益有变化", new Object[]{"PrivilegeManager"});
                        break;
                    case "6703327536606089992":
                        LogWrapper.i("%1s 激励数据权益权益有变化", new Object[]{"PrivilegeManager"});
                        App.sendLocalBroadcast(new Intent("action_iblt_changed"));
                        break;
                    case "6885168538881889039":
                        LogWrapper.i("%1s 禁言[权益]有变化", new Object[]{"PrivilegeManager"});
                        break;
                    case "7313754740460884790":
                        LogWrapper.i("%s 短剧免广权益有变化", new Object[]{"PrivilegeManager"});
                        Intent intent2 = new Intent("action_no_ad_changed");
                        intent2.putExtra("privilege_id", str2);
                        App.sendLocalBroadcast(intent2);
                        break;
                    case "6703327578779816712":
                        LogWrapper.i("%1s 离线阅读权益有变化", new Object[]{"PrivilegeManager"});
                        App.sendLocalBroadcast(new Intent("action_offline_reading_changed"));
                        break;
                    case "7315003038136013631":
                        LogWrapper.i("%s 短剧VIP权益有变化", new Object[]{"PrivilegeManager"});
                        App.sendLocalBroadcast(new Intent("action_short_series_privilege_changed"));
                        break;
                }
            }
        }
        LogWrapper.i("%1s 网络或本地获取后缓存的权益列表：%2s,time = %s", new Object[]{"PrivilegeManager", this.privilegeModels, Long.valueOf(y7Var.a())});
        final m0.a aVar = this.b;
        final String json = JSONUtils.toJson(this.privilegeModels);
        synchronized (aVar) {
            CheckNpeV2.n("key_privilege_cache_new", json);
            final String str3 = (String) aVar.a.invoke();
            aVar.b.invoke(new Runnable() { // from class: com.dragon.read.component.biz.impl.privilege.l0
                public final /* synthetic */ String c = "key_privilege_cache_new";

                @Override // java.lang.Runnable
                public final void run() {
                    m0.a aVar2 = aVar;
                    aVar2.c.invoke(str3, this.c, json);
                }
            });
        }
    }

    public final void updateOfflineReadLocalPrivilege(String str, long j, int i, int i2) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        PrivilegeInfoModel privilegeInfoModel = this.localPrivilegeModels.get("local_offline_reading");
        if (privilegeInfoModel == null) {
            if (j < 0) {
                j = 0;
            }
            PrivilegeInfoModel privilegeInfoModel2 = new PrivilegeInfoModel();
            privilegeInfoModel2.setId("local_offline_reading");
            privilegeInfoModel2.setLeftTime(j);
            privilegeInfoModel2.setIsForever(i);
            privilegeInfoModel2.setExpireTime(System.currentTimeMillis() + (1000 * j));
            privilegeInfoModel2.setFrom(i2);
            HashMap map = new HashMap();
            map.put(str, new PrivilegeInfoModel.OfflineReadBook(str, j));
            privilegeInfoModel2.setOfflineReadBookMap(map);
            this.localPrivilegeModels.put("local_offline_reading", privilegeInfoModel2);
        } else {
            if (j < 0) {
                j = 0;
            }
            Map offlineReadBookMap = privilegeInfoModel.getOfflineReadBookMap();
            if (offlineReadBookMap == null) {
                offlineReadBookMap = new HashMap();
                privilegeInfoModel.setOfflineReadBookMap(offlineReadBookMap);
            }
            PrivilegeInfoModel.OfflineReadBook offlineReadBook = (PrivilegeInfoModel.OfflineReadBook) offlineReadBookMap.get(str);
            if (offlineReadBook == null) {
                offlineReadBookMap.put(str, new PrivilegeInfoModel.OfflineReadBook(str, j));
            } else {
                offlineReadBook.leftTime = j;
            }
        }
        CacheWrapper.saveCurrentUserObject("key_local_privilege", JSONUtils.toJson(this.localPrivilegeModels), -1);
    }
}
