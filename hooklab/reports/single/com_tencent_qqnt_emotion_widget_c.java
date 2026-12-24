package com.tencent.qqnt.emotion.widget;

import android.graphics.Typeface;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.thumbplayer.api.common.TPErrorType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes33.dex */
public final class c {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f444288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f444289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Typeface f444290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Float f444291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f444292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final Integer f444293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final Integer f444294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final d f444295h;

    public c(@NotNull String id5, @NotNull String text, @Nullable Typeface typeface, @Nullable Float f16, boolean z16, @Nullable Integer num, @Nullable Integer num2, @Nullable d dVar) {
        Intrinsics.checkNotNullParameter(id5, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            iPatchRedirector.redirect((short) 1, this, id5, text, typeface, f16, Boolean.valueOf(z16), num, num2, dVar);
            return;
        }
        this.f444288a = id5;
        this.f444289b = text;
        this.f444290c = typeface;
        this.f444291d = f16;
        this.f444292e = z16;
        this.f444293f = num;
        this.f444294g = num2;
        this.f444295h = dVar;
    }

    @Nullable
    public final Integer a() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 9)) ? this.f444294g : (Integer) iPatchRedirector.redirect((short) 9, (Object) this);
    }

    @Nullable
    public final d b() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 10)) ? this.f444295h : (d) iPatchRedirector.redirect((short) 10, (Object) this);
    }

    public final boolean c() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 7)) ? this.f444292e : ((Boolean) iPatchRedirector.redirect((short) 7, (Object) this)).booleanValue();
    }

    @NotNull
    public final String d() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? this.f444288a : (String) iPatchRedirector.redirect((short) 3, (Object) this);
    }

    @NotNull
    public final String e() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) ? this.f444289b : (String) iPatchRedirector.redirect((short) 4, (Object) this);
    }

    public boolean equals(@Nullable Object obj) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 22)) {
            return ((Boolean) iPatchRedirector.redirect((short) 22, (Object) this, obj)).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f444288a, cVar.f444288a) && Intrinsics.areEqual(this.f444289b, cVar.f444289b) && Intrinsics.areEqual(this.f444290c, cVar.f444290c) && Intrinsics.areEqual((Object) this.f444291d, (Object) cVar.f444291d) && this.f444292e == cVar.f444292e && Intrinsics.areEqual(this.f444293f, cVar.f444293f) && Intrinsics.areEqual(this.f444294g, cVar.f444294g) && Intrinsics.areEqual(this.f444295h, cVar.f444295h);
    }

    @Nullable
    public final Integer f() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) ? this.f444293f : (Integer) iPatchRedirector.redirect((short) 8, (Object) this);
    }

    @Nullable
    public final Float g() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) ? this.f444291d : (Float) iPatchRedirector.redirect((short) 6, (Object) this);
    }

    @Nullable
    public final Typeface h() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 5)) ? this.f444290c : (Typeface) iPatchRedirector.redirect((short) 5, (Object) this);
    }

    public int hashCode() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 21)) {
            return ((Integer) iPatchRedirector.redirect((short) 21, (Object) this)).intValue();
        }
        int iHashCode = ((this.f444288a.hashCode() * 31) + this.f444289b.hashCode()) * 31;
        Typeface typeface = this.f444290c;
        int iHashCode2 = (iHashCode + (typeface == null ? 0 : typeface.hashCode())) * 31;
        Float f16 = this.f444291d;
        int iHashCode3 = (((iHashCode2 + (f16 == null ? 0 : f16.hashCode())) * 31) + (this.f444292e ? TPErrorType.TP_ERROR_TYPE_SELF_DEV_PLAYER_DECODER_SUBTITLE_STREAM : 1237)) * 31;
        Integer num = this.f444293f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f444294g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        d dVar = this.f444295h;
        return iHashCode5 + (dVar != null ? dVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 20)) {
            return (String) iPatchRedirector.redirect((short) 20, (Object) this);
        }
        return "UniPopupButtonConfig(id=" + this.f444288a + ", text=" + this.f444289b + ", typeface=" + this.f444290c + ", textSizeSp=" + this.f444291d + ", enabled=" + this.f444292e + ", textColor=" + this.f444293f + ", backgroundColor=" + this.f444294g + ", confirm=" + this.f444295h + ")";
    }

    public /* synthetic */ c(String str, String str2, Typeface typeface, Float f16, boolean z16, Integer num, Integer num2, d dVar, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i16 & 4) != 0 ? null : typeface, (i16 & 8) != 0 ? null : f16, (i16 & 16) != 0 ? true : z16, (i16 & 32) != 0 ? null : num, (i16 & 64) != 0 ? null : num2, (i16 & 128) != 0 ? null : dVar);
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 2)) {
            return;
        }
        iPatchRedirector.redirect((short) 2, this, str, str2, typeface, f16, Boolean.valueOf(z16), num, num2, dVar, Integer.valueOf(i16), defaultConstructorMarker);
    }
}
