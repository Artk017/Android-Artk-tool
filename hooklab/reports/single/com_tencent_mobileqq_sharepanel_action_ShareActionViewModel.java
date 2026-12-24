package com.tencent.mobileqq.sharepanel.action;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tencent.mobileqq.app.ThreadManagerV2;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qfix.redirect.PatchRedirectCenter;
import com.tencent.mobileqq.qrscan.ScannerResult;
import com.tencent.mobileqq.sharepanel.ShareAtomType;
import com.tencent.mobileqq.sharepanel.config.SharePanelSceneData;
import com.tencent.mobileqq.sharepanel.launcher.SharePanelParam;
import com.tencent.mobileqq.sharepanel.r;
import com.tencent.mobileqq.sharepanel.share.data.ImageShareData;
import com.tencent.qphone.base.util.QLog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension({"SMAP\nShareActionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareActionViewModel.kt\ncom/tencent/mobileqq/sharepanel/action/ShareActionViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,338:1\n1#2:339\n314#3,11:340\n*S KotlinDebug\n*F\n+ 1 ShareActionViewModel.kt\ncom/tencent/mobileqq/sharepanel/action/ShareActionViewModel\n*L\n207#1:340,11\n*E\n"})
public final class ShareActionViewModel extends ViewModel {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Unit> f358103i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Unit> f358104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Unit> f358105n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Unit> f358106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Boolean> f358107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private ScannerResult f358108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private ImageShareData f358109r;

    /* JADX INFO: compiled from: P */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a {
        static IPatchRedirector $redirector_;

        public a(DefaultConstructorMarker defaultConstructorMarker) {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
                iPatchRedirector.redirect((short) 1, (Object) this);
            }
            IPatchRedirector iPatchRedirector2 = $redirector_;
            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 2)) {
                return;
            }
            iPatchRedirector2.redirect((short) 2, (Object) this, (Object) defaultConstructorMarker);
        }
    }

    static {
        IPatchRedirector redirector = PatchRedirectCenter.getRedirector(2613);
        $redirector_ = redirector;
        if (redirector == null || !redirector.hasPatch((short) 10)) {
            new a(null);
        } else {
            redirector.redirect((short) 10);
        }
    }

    public ShareActionViewModel() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            iPatchRedirector.redirect((short) 1, (Object) this);
            return;
        }
        this.f358103i = new MutableLiveData<>();
        this.f358104m = new MutableLiveData<>();
        this.f358105n = new MutableLiveData<>();
        this.f358106o = new MutableLiveData<>();
        this.f358107p = new MutableLiveData<>(Boolean.TRUE);
    }

    private final boolean A2(SharePanelParam sharePanelParam) {
        com.tencent.mobileqq.sharepanel.scan.a aVarB;
        ShareAtomType shareAtomTypeB;
        SharePanelSceneData sharePanelSceneDataC = sharePanelParam.C();
        boolean z16 = false;
        if (!((sharePanelSceneDataC == null || (shareAtomTypeB = sharePanelSceneDataC.b()) == null || !r.a(shareAtomTypeB)) ? false : true) || (aVarB = sharePanelParam.B()) == null) {
            return false;
        }
        this.f358108q = aVarB.a();
        this.f358109r = aVarB.b();
        ScannerResult scannerResult = this.f358108q;
        boolean z17 = scannerResult != null && scannerResult.i();
        ScannerResult scannerResult2 = this.f358108q;
        if (scannerResult2 != null && scannerResult2.g()) {
            z16 = true;
        }
        QLog.d("ShareActionViewModel", 1, "updateQRScanVisible qr:" + z17 + " mini:" + z16);
        return B2(sharePanelParam, z17, z16);
    }

    private final boolean B2(SharePanelParam sharePanelParam, boolean z16, boolean z17) {
        List<AppendActionItem> listA;
        SharePanelSceneData sharePanelSceneDataC = sharePanelParam.C();
        boolean z18 = false;
        if (sharePanelSceneDataC != null && (listA = sharePanelSceneDataC.a()) != null) {
            for (AppendActionItem appendActionItem : listA) {
                if (Intrinsics.areEqual(appendActionItem.a(), "recognize_qr_code") && appendActionItem.h() != z16) {
                    appendActionItem.m(z16);
                    z18 = true;
                }
                if (Intrinsics.areEqual(appendActionItem.a(), "miniprogram_scan") && appendActionItem.h() != z17) {
                    appendActionItem.m(z17);
                    z18 = true;
                }
            }
        }
        return z18;
    }

    public static final Bundle o2(ShareActionViewModel shareActionViewModel, String str) {
        shareActionViewModel.getClass();
        if (!Intrinsics.areEqual(str, "recognize_qr_code") && !Intrinsics.areEqual(str, "miniprogram_scan")) {
            return null;
        }
        Bundle bundle = new Bundle();
        ScannerResult scannerResult = shareActionViewModel.f358108q;
        if (scannerResult != null) {
            bundle.putParcelable("preScanResult", scannerResult);
        }
        ImageShareData imageShareData = shareActionViewModel.f358109r;
        if (imageShareData != null) {
            bundle.putParcelable("preGetImageShareData", imageShareData);
        }
        return bundle;
    }

    @NotNull
    public final MutableLiveData<Unit> p2() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) ? this.f358105n : (MutableLiveData) iPatchRedirector.redirect((short) 4, (Object) this);
    }

    @NotNull
    public final MutableLiveData<Unit> q2() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 5)) ? this.f358106o : (MutableLiveData) iPatchRedirector.redirect((short) 5, (Object) this);
    }

    @NotNull
    public final MutableLiveData<Boolean> r2() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) ? this.f358107p : (MutableLiveData) iPatchRedirector.redirect((short) 6, (Object) this);
    }

    @NotNull
    public final MutableLiveData<Unit> s2() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? this.f358104m : (MutableLiveData) iPatchRedirector.redirect((short) 3, (Object) this);
    }

    @NotNull
    public final MutableLiveData<Unit> t2() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 2)) ? this.f358103i : (MutableLiveData) iPatchRedirector.redirect((short) 2, (Object) this);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    public final void u2(@NotNull CoroutineScope scope, @NotNull SharePanelParam param, @NotNull d item) {
        boolean z16;
        Unit unit;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 7)) {
            iPatchRedirector.redirect((short) 7, this, scope, param, item);
            return;
        }
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.c()) {
            z16 = false;
        } else {
            if (param.r() == null) {
                ThreadManagerV2.getUIHandlerV2().post(new l());
            } else {
                if (item instanceof ShareChannelItem) {
                    com.tencent.mobileqq.sharepanel.j jVarR = param.r();
                    if (jVarR != null) {
                        jVarR.b(item.a());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                } else {
                    com.tencent.mobileqq.sharepanel.j jVarR2 = param.r();
                    if (jVarR2 != null) {
                        jVarR2.a(item.a());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                }
                if (unit == null) {
                    ThreadManagerV2.getUIHandlerV2().post(new l());
                }
            }
            z16 = true;
        }
        if (z16) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ShareActionViewModel$handleChannelActionClick$1(item, param, this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    public final void w2(@NotNull SharePanelParam param) {
        boolean z16;
        ShareAtomType shareAtomTypeB;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 8)) {
            iPatchRedirector.redirect((short) 8, (Object) this, (Object) param);
            return;
        }
        Intrinsics.checkNotNullParameter(param, "param");
        SharePanelSceneData sharePanelSceneDataC = param.C();
        if (sharePanelSceneDataC != null && (shareAtomTypeB = sharePanelSceneDataC.b()) != null) {
            z16 = r.a(shareAtomTypeB);
        }
        if (z16) {
            B2(param, false, false);
            A2(param);
        }
    }

    public final void y2(@NotNull SharePanelParam param) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 9)) {
            iPatchRedirector.redirect((short) 9, (Object) this, (Object) param);
            return;
        }
        Intrinsics.checkNotNullParameter(param, "param");
        if (A2(param)) {
            this.f358104m.postValue(null);
        }
    }
}
