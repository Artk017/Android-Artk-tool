package com.tencent.mobileqq.sharepanel.launcher;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qfix.redirect.PatchRedirectCenter;
import com.tencent.mobileqq.sharepanel.QRCodeScanMode;
import com.tencent.mobileqq.sharepanel.action.ShareChannelItem;
import com.tencent.mobileqq.sharepanel.c;
import com.tencent.mobileqq.sharepanel.config.SharePanelSceneData;
import com.tencent.mobileqq.sharepanel.d;
import com.tencent.mobileqq.sharepanel.e;
import com.tencent.mobileqq.sharepanel.f;
import com.tencent.mobileqq.sharepanel.h;
import com.tencent.mobileqq.sharepanel.j;
import com.tencent.mobileqq.sharepanel.k;
import com.tencent.mobileqq.sharepanel.l;
import com.tencent.mobileqq.sharepanel.m;
import com.tencent.mobileqq.sharepanel.model.SharePanelContactItem;
import com.tencent.mobileqq.sharepanel.model.SharePanelReportParams;
import com.tencent.mobileqq.sharepanel.o;
import com.tencent.mobileqq.sharepanel.q;
import com.tencent.mobileqq.sharepanel.share.data.ShareDataType;
import com.tencent.mobileqq.sharepanel.share.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/tencent/mobileqq/sharepanel/launcher/SharePanelParam;", "Landroid/os/Parcelable;", "<init>", "()V", "CREATOR", "a", "qq-sharepanel-impl_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharePanelParam.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharePanelParam.kt\ncom/tencent/mobileqq/sharepanel/launcher/SharePanelParam\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n1#2:155\n*E\n"})
public final class SharePanelParam implements Parcelable {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @Nullable
    private l A;

    @Nullable
    private k B;

    @Nullable
    private d C;

    @Nullable
    private com.tencent.mobileqq.sharepanel.launcher.ipc.a D;

    @Nullable
    private j E;

    @Nullable
    private q F;

    @Nullable
    private com.tencent.mobileqq.sharepanel.share.a G;

    @Nullable
    private o H;

    @Nullable
    private e I;

    @Nullable
    private c J;

    @Nullable
    private com.tencent.mobileqq.sharepanel.b K;

    @Nullable
    private com.tencent.mobileqq.sharepanel.a L;

    @Nullable
    private i M;

    @Nullable
    private h N;
    private boolean P;

    @Nullable
    private Function1<? super SharePanelSceneData, Unit> Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private String f358631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private ShareActionDynamicModifier f358632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Intent f358633f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private SharePanelReportParams f358634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f358635i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private QRCodeScanMode f358636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private Bundle f358637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f358638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private SharePanelSceneData f358639p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private Bitmap f358640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private com.tencent.mobileqq.sharepanel.scan.a f358641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private com.tencent.mobileqq.sharepanel.i f358642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private f f358643t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f358644u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private List<SharePanelContactItem> f358645v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f358646w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private com.tencent.mobileqq.sharepanel.datasource.c f358647x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f358648y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private m f358649z;

    /* JADX INFO: renamed from: com.tencent.mobileqq.sharepanel.launcher.SharePanelParam$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class Companion implements Parcelable.Creator<SharePanelParam> {
        static IPatchRedirector $redirector_;

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
                iPatchRedirector.redirect((short) 1, (Object) this);
            }
            IPatchRedirector iPatchRedirector2 = $redirector_;
            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 4)) {
                return;
            }
            iPatchRedirector2.redirect((short) 4, (Object) this, (Object) defaultConstructorMarker);
        }

        @Override // android.os.Parcelable.Creator
        public SharePanelParam createFromParcel(Parcel parcel) {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
                return (SharePanelParam) iPatchRedirector.redirect((short) 2, (Object) this, (Object) parcel);
            }
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SharePanelParam(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SharePanelParam[] newArray(int i16) {
            IPatchRedirector iPatchRedirector = $redirector_;
            return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? new SharePanelParam[i16] : (SharePanelParam[]) iPatchRedirector.redirect((short) 3, (Object) this, i16);
        }
    }

    static {
        IPatchRedirector redirector = PatchRedirectCenter.getRedirector(40736);
        $redirector_ = redirector;
        if (redirector == null || !redirector.hasPatch((short) 79)) {
            INSTANCE = new Companion(null);
        } else {
            redirector.redirect((short) 79);
        }
    }

    public SharePanelParam() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            iPatchRedirector.redirect((short) 1, (Object) this);
            return;
        }
        this.f358631d = "";
        this.f358632e = new ShareActionDynamicModifier(null, null, 0, 0, null, 31, null);
        this.f358635i = true;
        this.f358644u = true;
        this.f358645v = CollectionsKt.emptyList();
        this.f358646w = com.tencent.mobileqq.sharepanel.datasource.a.f358200a.b();
    }

    @Nullable
    public final SharePanelReportParams A() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) ? this.f358634h : (SharePanelReportParams) iPatchRedirector.redirect((short) 8, (Object) this);
    }

    public final void A0(@Nullable m mVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 37)) {
            this.f358649z = mVar;
        } else {
            iPatchRedirector.redirect((short) 37, (Object) this, (Object) mVar);
        }
    }

    @Nullable
    public final com.tencent.mobileqq.sharepanel.scan.a B() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 22)) ? this.f358641r : (com.tencent.mobileqq.sharepanel.scan.a) iPatchRedirector.redirect((short) 22, (Object) this);
    }

    public final void B0(@Nullable o oVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 53)) {
            this.H = oVar;
        } else {
            iPatchRedirector.redirect((short) 53, (Object) this, (Object) oVar);
        }
    }

    @Nullable
    public final SharePanelSceneData C() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 18)) ? this.f358639p : (SharePanelSceneData) iPatchRedirector.redirect((short) 18, (Object) this);
    }

    public final void C0(@Nullable Bitmap bitmap) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 21)) {
            this.f358640q = bitmap;
        } else {
            iPatchRedirector.redirect((short) 21, (Object) this, (Object) bitmap);
        }
    }

    @NotNull
    public final String D() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 2)) ? this.f358631d : (String) iPatchRedirector.redirect((short) 2, (Object) this);
    }

    public final void D0(@Nullable f fVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 27)) {
            this.f358643t = fVar;
        } else {
            iPatchRedirector.redirect((short) 27, (Object) this, (Object) fVar);
        }
    }

    @Nullable
    public final q E() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 48)) ? this.F : (q) iPatchRedirector.redirect((short) 48, (Object) this);
    }

    public final void E0(@NotNull List<SharePanelContactItem> list) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 31)) {
            iPatchRedirector.redirect((short) 31, (Object) this, (Object) list);
        } else {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f358645v = list;
        }
    }

    @Nullable
    public final com.tencent.mobileqq.sharepanel.share.a F() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 50)) ? this.G : (com.tencent.mobileqq.sharepanel.share.a) iPatchRedirector.redirect((short) 50, (Object) this);
    }

    public final void F0(@Nullable SharePanelReportParams sharePanelReportParams) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 9)) {
            this.f358634h = sharePanelReportParams;
        } else {
            iPatchRedirector.redirect((short) 9, (Object) this, (Object) sharePanelReportParams);
        }
    }

    @NotNull
    public final ShareDataType G(@NotNull String actionId) {
        ShareDataType shareDataTypeE;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 77)) {
            return (ShareDataType) iPatchRedirector.redirect((short) 77, (Object) this, (Object) actionId);
        }
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        SharePanelSceneData sharePanelSceneData = this.f358639p;
        return (sharePanelSceneData == null || (shareDataTypeE = sharePanelSceneData.e(actionId)) == null) ? ShareDataType.UNKNOWN : shareDataTypeE;
    }

    public final void G0(@Nullable com.tencent.mobileqq.sharepanel.scan.a aVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 23)) {
            this.f358641r = aVar;
        } else {
            iPatchRedirector.redirect((short) 23, (Object) this, (Object) aVar);
        }
    }

    @Nullable
    public final i H() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 62)) ? this.M : (i) iPatchRedirector.redirect((short) 62, (Object) this);
    }

    public final void H0(@Nullable SharePanelSceneData sharePanelSceneData) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 19)) {
            this.f358639p = sharePanelSceneData;
        } else {
            iPatchRedirector.redirect((short) 19, (Object) this, (Object) sharePanelSceneData);
        }
    }

    @Nullable
    public final h I() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 64)) ? this.N : (h) iPatchRedirector.redirect((short) 64, (Object) this);
    }

    public final void I0(@NotNull String str) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 3)) {
            iPatchRedirector.redirect((short) 3, (Object) this, (Object) str);
        } else {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f358631d = str;
        }
    }

    public final boolean J() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 28)) ? this.f358644u : ((Boolean) iPatchRedirector.redirect((short) 28, (Object) this)).booleanValue();
    }

    public final void J0(@Nullable q qVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 49)) {
            this.F = qVar;
        } else {
            iPatchRedirector.redirect((short) 49, (Object) this, (Object) qVar);
        }
    }

    public final void K0(@Nullable com.tencent.mobileqq.sharepanel.share.a aVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 51)) {
            this.G = aVar;
        } else {
            iPatchRedirector.redirect((short) 51, (Object) this, (Object) aVar);
        }
    }

    @Nullable
    public final com.tencent.mobileqq.sharepanel.i L() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 24)) ? this.f358642s : (com.tencent.mobileqq.sharepanel.i) iPatchRedirector.redirect((short) 24, (Object) this);
    }

    public final void L0(@Nullable i iVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 63)) {
            this.M = iVar;
        } else {
            iPatchRedirector.redirect((short) 63, (Object) this, (Object) iVar);
        }
    }

    public final void M0(@Nullable h hVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 65)) {
            this.N = hVar;
        } else {
            iPatchRedirector.redirect((short) 65, (Object) this, (Object) hVar);
        }
    }

    public final void N() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 78)) {
            iPatchRedirector.redirect((short) 78, (Object) this);
        } else if (this.f358647x == null) {
            this.f358647x = com.tencent.mobileqq.sharepanel.datasource.a.f358200a.a(this.f358631d, this.f358646w);
        }
    }

    public final void N0(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 29)) {
            this.f358644u = z16;
        } else {
            iPatchRedirector.redirect((short) 29, (Object) this, z16);
        }
    }

    public final boolean O() {
        SharePanelSceneData sharePanelSceneData;
        List<ShareChannelItem> listC;
        Object next;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 75)) {
            return ((Boolean) iPatchRedirector.redirect((short) 75, (Object) this)).booleanValue();
        }
        if (this.f358648y || (sharePanelSceneData = this.f358639p) == null || (listC = sharePanelSceneData.c()) == null) {
            return false;
        }
        Iterator<T> it = listC.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ShareChannelItem) next).n(), "qqfriend"));
        ShareChannelItem shareChannelItem = (ShareChannelItem) next;
        if (shareChannelItem == null) {
            return false;
        }
        if (!shareChannelItem.f()) {
            return true;
        }
        Integer num = this.f358632e.f().get(shareChannelItem.n());
        int iIntValue = num != null ? num.intValue() : this.f358632e.d();
        return ((iIntValue & 1) == 0) && ((iIntValue & 2) == 0);
    }

    public final void O0(@Nullable com.tencent.mobileqq.sharepanel.i iVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 25)) {
            this.f358642s = iVar;
        } else {
            iPatchRedirector.redirect((short) 25, (Object) this, (Object) iVar);
        }
    }

    public final void S(@Nullable com.tencent.mobileqq.sharepanel.launcher.ipc.a aVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 45)) {
            this.D = aVar;
        } else {
            iPatchRedirector.redirect((short) 45, (Object) this, (Object) aVar);
        }
    }

    public final boolean a() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 76)) {
            return ((Boolean) iPatchRedirector.redirect((short) 76, (Object) this)).booleanValue();
        }
        boolean zO = O();
        if (zO == this.f358644u) {
            return false;
        }
        this.f358644u = zO;
        return true;
    }

    @Nullable
    public final com.tencent.mobileqq.sharepanel.launcher.ipc.a b() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 44)) ? this.D : (com.tencent.mobileqq.sharepanel.launcher.ipc.a) iPatchRedirector.redirect((short) 44, (Object) this);
    }

    @Nullable
    public final d c() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 42)) ? this.C : (d) iPatchRedirector.redirect((short) 42, (Object) this);
    }

    public final void c0(@Nullable d dVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 43)) {
            this.C = dVar;
        } else {
            iPatchRedirector.redirect((short) 43, (Object) this, (Object) dVar);
        }
    }

    @Nullable
    public final com.tencent.mobileqq.sharepanel.a d() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 60)) ? this.L : (com.tencent.mobileqq.sharepanel.a) iPatchRedirector.redirect((short) 60, (Object) this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 74)) {
            return 0;
        }
        return ((Integer) iPatchRedirector.redirect((short) 74, (Object) this)).intValue();
    }

    @Nullable
    public final Bundle e() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 14)) ? this.f358637n : (Bundle) iPatchRedirector.redirect((short) 14, (Object) this);
    }

    public final void e0(@Nullable com.tencent.mobileqq.sharepanel.a aVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 61)) {
            this.L = aVar;
        } else {
            iPatchRedirector.redirect((short) 61, (Object) this, (Object) aVar);
        }
    }

    @Nullable
    public final com.tencent.mobileqq.sharepanel.b f() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 58)) ? this.K : (com.tencent.mobileqq.sharepanel.b) iPatchRedirector.redirect((short) 58, (Object) this);
    }

    @Nullable
    public final com.tencent.mobileqq.sharepanel.datasource.c g() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 33)) ? this.f358647x : (com.tencent.mobileqq.sharepanel.datasource.c) iPatchRedirector.redirect((short) 33, (Object) this);
    }

    public final void g0(@Nullable Bundle bundle) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 15)) {
            this.f358637n = bundle;
        } else {
            iPatchRedirector.redirect((short) 15, (Object) this, (Object) bundle);
        }
    }

    @NotNull
    public final ShareActionDynamicModifier h() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) ? this.f358632e : (ShareActionDynamicModifier) iPatchRedirector.redirect((short) 4, (Object) this);
    }

    public final boolean i() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 32)) ? this.f358646w : ((Boolean) iPatchRedirector.redirect((short) 32, (Object) this)).booleanValue();
    }

    public final void i0(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 69)) {
            return;
        }
        iPatchRedirector.redirect((short) 69, (Object) this, z16);
    }

    public final boolean j() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 10)) ? this.f358635i : ((Boolean) iPatchRedirector.redirect((short) 10, (Object) this)).booleanValue();
    }

    public final boolean k() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 66)) ? this.P : ((Boolean) iPatchRedirector.redirect((short) 66, (Object) this)).booleanValue();
    }

    public final boolean l() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 16)) ? this.f358638o : ((Boolean) iPatchRedirector.redirect((short) 16, (Object) this)).booleanValue();
    }

    @Nullable
    public final Intent m() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) ? this.f358633f : (Intent) iPatchRedirector.redirect((short) 6, (Object) this);
    }

    public final void m0(@Nullable com.tencent.mobileqq.sharepanel.b bVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 59)) {
            this.K = bVar;
        } else {
            iPatchRedirector.redirect((short) 59, (Object) this, (Object) bVar);
        }
    }

    @Nullable
    public final e n() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 54)) ? this.I : (e) iPatchRedirector.redirect((short) 54, (Object) this);
    }

    @Nullable
    public final c o() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 56)) ? this.J : (c) iPatchRedirector.redirect((short) 56, (Object) this);
    }

    public final void o0(@NotNull ShareActionDynamicModifier shareActionDynamicModifier) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 5)) {
            iPatchRedirector.redirect((short) 5, (Object) this, (Object) shareActionDynamicModifier);
        } else {
            Intrinsics.checkNotNullParameter(shareActionDynamicModifier, "<set-?>");
            this.f358632e = shareActionDynamicModifier;
        }
    }

    public final void p0(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 11)) {
            this.f358635i = z16;
        } else {
            iPatchRedirector.redirect((short) 11, (Object) this, z16);
        }
    }

    @Nullable
    public final k q() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 40)) ? this.B : (k) iPatchRedirector.redirect((short) 40, (Object) this);
    }

    public final void q0(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 67)) {
            this.P = z16;
        } else {
            iPatchRedirector.redirect((short) 67, (Object) this, z16);
        }
    }

    @Nullable
    public final j r() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 46)) ? this.E : (j) iPatchRedirector.redirect((short) 46, (Object) this);
    }

    public final void r0(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 17)) {
            this.f358638o = z16;
        } else {
            iPatchRedirector.redirect((short) 17, (Object) this, z16);
        }
    }

    @Nullable
    public final l s() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 38)) ? this.A : (l) iPatchRedirector.redirect((short) 38, (Object) this);
    }

    public final void s0(@Nullable Intent intent) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 7)) {
            this.f358633f = intent;
        } else {
            iPatchRedirector.redirect((short) 7, (Object) this, (Object) intent);
        }
    }

    @Nullable
    public final Function1<SharePanelSceneData, Unit> t() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 70)) ? this.Q : (Function1) iPatchRedirector.redirect((short) 70, (Object) this);
    }

    public final void t0(@Nullable e eVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 55)) {
            this.I = eVar;
        } else {
            iPatchRedirector.redirect((short) 55, (Object) this, (Object) eVar);
        }
    }

    @Nullable
    public final m u() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 36)) ? this.f358649z : (m) iPatchRedirector.redirect((short) 36, (Object) this);
    }

    public final void u0(@Nullable c cVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 57)) {
            this.J = cVar;
        } else {
            iPatchRedirector.redirect((short) 57, (Object) this, (Object) cVar);
        }
    }

    @Nullable
    public final o v() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 52)) ? this.H : (o) iPatchRedirector.redirect((short) 52, (Object) this);
    }

    public final void v0(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 35)) {
            this.f358648y = z16;
        } else {
            iPatchRedirector.redirect((short) 35, (Object) this, z16);
        }
    }

    @Nullable
    public final Bitmap w() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 20)) ? this.f358640q : (Bitmap) iPatchRedirector.redirect((short) 20, (Object) this);
    }

    public final void w0(@Nullable k kVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 41)) {
            this.B = kVar;
        } else {
            iPatchRedirector.redirect((short) 41, (Object) this, (Object) kVar);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 73)) {
            iPatchRedirector.redirect((short) 73, (Object) this, (Object) parcel, i16);
            return;
        }
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.f358631d);
        parcel.writeParcelable(this.f358632e, i16);
        parcel.writeParcelable(this.f358633f, i16);
        parcel.writeParcelable(this.f358634h, i16);
        parcel.writeByte(this.f358635i ? (byte) 1 : (byte) 0);
        QRCodeScanMode qRCodeScanMode = this.f358636m;
        parcel.writeInt(qRCodeScanMode != null ? qRCodeScanMode.ordinal() : -1);
        parcel.writeParcelable(this.f358637n, i16);
        parcel.writeByte(this.f358638o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f358646w ? (byte) 1 : (byte) 0);
    }

    @Nullable
    public final QRCodeScanMode x() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 12)) ? this.f358636m : (QRCodeScanMode) iPatchRedirector.redirect((short) 12, (Object) this);
    }

    public final void x0(@Nullable j jVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 47)) {
            this.E = jVar;
        } else {
            iPatchRedirector.redirect((short) 47, (Object) this, (Object) jVar);
        }
    }

    @Nullable
    public final f y() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 26)) ? this.f358643t : (f) iPatchRedirector.redirect((short) 26, (Object) this);
    }

    public final void y0(@Nullable l lVar) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 39)) {
            this.A = lVar;
        } else {
            iPatchRedirector.redirect((short) 39, (Object) this, (Object) lVar);
        }
    }

    @NotNull
    public final List<SharePanelContactItem> z() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 30)) ? this.f358645v : (List) iPatchRedirector.redirect((short) 30, (Object) this);
    }

    public final void z0(@Nullable Function1<? super SharePanelSceneData, Unit> function1) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 71)) {
            this.Q = function1;
        } else {
            iPatchRedirector.redirect((short) 71, (Object) this, (Object) function1);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharePanelParam(@NotNull Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 72)) {
            iPatchRedirector.redirect((short) 72, (Object) this, (Object) parcel);
            return;
        }
        String string = parcel.readString();
        this.f358631d = string == null ? "" : string;
        ShareActionDynamicModifier shareActionDynamicModifier = (ShareActionDynamicModifier) parcel.readParcelable(ShareActionDynamicModifier.class.getClassLoader());
        this.f358632e = shareActionDynamicModifier == null ? new ShareActionDynamicModifier(null, null, 0, 0, null, 31, null) : shareActionDynamicModifier;
        this.f358633f = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f358634h = (SharePanelReportParams) parcel.readParcelable(SharePanelReportParams.class.getClassLoader());
        this.f358635i = parcel.readByte() != 0;
        this.f358636m = (QRCodeScanMode) ArraysKt.getOrNull(QRCodeScanMode.values(), parcel.readInt());
        this.f358637n = (Bundle) parcel.readParcelable(Bundle.class.getClassLoader());
        this.f358638o = parcel.readByte() != 0;
        this.f358646w = parcel.readByte() != 0;
    }
}
