package com.tencent.mobileqq.sharepanel.action;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.commonsdk.util.notification.NotificationUtil;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qfix.redirect.PatchRedirectCenter;
import com.tencent.mobileqq.sharepanel.share.data.ShareDataType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/tencent/mobileqq/sharepanel/action/AppendActionItem;", "Lcom/tencent/mobileqq/sharepanel/action/d;", "Landroid/os/Parcelable;", "b", "qq-sharepanel-impl_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareActionItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareActionItem.kt\ncom/tencent/mobileqq/sharepanel/action/AppendActionItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final /* data */ class AppendActionItem extends d implements Parcelable {
    static IPatchRedirector $redirector_;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AppendActionItem> CREATOR;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final String f358085p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f358086q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private CharSequence f358087r;

    /* JADX INFO: compiled from: P */
    public static final class a implements Parcelable.Creator<AppendActionItem> {
        static IPatchRedirector $redirector_;

        a() {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
                return;
            }
            iPatchRedirector.redirect((short) 1, (Object) this);
        }

        @Override // android.os.Parcelable.Creator
        public AppendActionItem createFromParcel(Parcel parcel) {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
                return (AppendActionItem) iPatchRedirector.redirect((short) 2, (Object) this, (Object) parcel);
            }
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (string == null) {
                string = "";
            }
            int i16 = parcel.readInt();
            Object objCreateFromParcel = TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            Intrinsics.checkNotNullExpressionValue(objCreateFromParcel, "createFromParcel(...)");
            AppendActionItem appendActionItem = new AppendActionItem(string, i16, (CharSequence) objCreateFromParcel);
            IPatchRedirector iPatchRedirector2 = AppendActionItem.$redirector_;
            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 6)) {
                appendActionItem.m(parcel.readByte() != 0);
                appendActionItem.j(parcel.readByte() != 0);
                appendActionItem.k(parcel.readByte() != 0);
                EnumEntries<ShareDataType> enumEntries = c.f358088a;
                int i17 = parcel.readInt();
                appendActionItem.l((i17 < 0 || i17 > CollectionsKt.getLastIndex(enumEntries)) ? ShareDataType.UNKNOWN : enumEntries.get(i17));
            } else {
                iPatchRedirector2.redirect((short) 6, (Object) appendActionItem, (Object) parcel);
            }
            return appendActionItem;
        }

        @Override // android.os.Parcelable.Creator
        public AppendActionItem[] newArray(int i16) {
            IPatchRedirector iPatchRedirector = $redirector_;
            return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? new AppendActionItem[i16] : (AppendActionItem[]) iPatchRedirector.redirect((short) 3, (Object) this, i16);
        }
    }

    /* JADX INFO: compiled from: P */
    public static final class b {
        static IPatchRedirector $redirector_;

        public b(DefaultConstructorMarker defaultConstructorMarker) {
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

    /* JADX INFO: compiled from: P */
    /* JADX INFO: loaded from: classes22.dex */
    public /* synthetic */ class c {
        static IPatchRedirector $redirector_;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries<ShareDataType> f358088a;

        static {
            IPatchRedirector redirector = PatchRedirectCenter.getRedirector(NotificationUtil.Constants.NOTIFY_ID_UNIFORM_DOWNLOAD_END);
            $redirector_ = redirector;
            if (redirector == null || !redirector.hasPatch((short) 1)) {
                f358088a = EnumEntriesKt.enumEntries(ShareDataType.values());
            } else {
                redirector.redirect((short) 1);
            }
        }
    }

    static {
        IPatchRedirector redirector = PatchRedirectCenter.getRedirector(423);
        $redirector_ = redirector;
        if (redirector != null && redirector.hasPatch((short) 16)) {
            redirector.redirect((short) 16);
        } else {
            new b(null);
            CREATOR = new a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppendActionItem(@NotNull String actionId, int i16, @NotNull CharSequence label) {
        super(actionId, i16, label);
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(label, "label");
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            iPatchRedirector.redirect((short) 1, this, actionId, Integer.valueOf(i16), label);
            return;
        }
        this.f358085p = actionId;
        this.f358086q = i16;
        this.f358087r = label;
    }

    @Override // com.tencent.mobileqq.sharepanel.action.d
    @NotNull
    public String a() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 2)) ? this.f358085p : (String) iPatchRedirector.redirect((short) 2, (Object) this);
    }

    @Override // com.tencent.mobileqq.sharepanel.action.d
    public int d() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? this.f358086q : ((Integer) iPatchRedirector.redirect((short) 3, (Object) this)).intValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) {
            return 0;
        }
        return ((Integer) iPatchRedirector.redirect((short) 8, (Object) this)).intValue();
    }

    @Override // com.tencent.mobileqq.sharepanel.action.d
    @NotNull
    public CharSequence e() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) ? this.f358087r : (CharSequence) iPatchRedirector.redirect((short) 4, (Object) this);
    }

    public boolean equals(@Nullable Object obj) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 15)) {
            return ((Boolean) iPatchRedirector.redirect((short) 15, (Object) this, obj)).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendActionItem)) {
            return false;
        }
        AppendActionItem appendActionItem = (AppendActionItem) obj;
        return Intrinsics.areEqual(this.f358085p, appendActionItem.f358085p) && this.f358086q == appendActionItem.f358086q && Intrinsics.areEqual(this.f358087r, appendActionItem.f358087r);
    }

    public int hashCode() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 14)) ? (((this.f358085p.hashCode() * 31) + this.f358086q) * 31) + this.f358087r.hashCode() : ((Integer) iPatchRedirector.redirect((short) 14, (Object) this)).intValue();
    }

    public void n(@NotNull CharSequence charSequence) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 5)) {
            iPatchRedirector.redirect((short) 5, (Object) this, (Object) charSequence);
        } else {
            Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
            this.f358087r = charSequence;
        }
    }

    @NotNull
    public String toString() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 13)) {
            return (String) iPatchRedirector.redirect((short) 13, (Object) this);
        }
        return "AppendActionItem(actionId=" + this.f358085p + ", icon=" + this.f358086q + ", label=" + ((Object) this.f358087r) + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 7)) {
            iPatchRedirector.redirect((short) 7, (Object) this, (Object) parcel, i16);
            return;
        }
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(a());
        parcel.writeInt(d());
        TextUtils.writeToParcel(e(), parcel, i16);
        parcel.writeByte(h() ? (byte) 1 : (byte) 0);
        parcel.writeByte(c() ? (byte) 1 : (byte) 0);
        parcel.writeByte(f() ? (byte) 1 : (byte) 0);
        parcel.writeInt(g().ordinal());
    }
}
