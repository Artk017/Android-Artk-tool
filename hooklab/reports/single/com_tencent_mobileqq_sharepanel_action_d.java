package com.tencent.mobileqq.sharepanel.action;

import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.sharepanel.share.data.ShareDataType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes10.dex */
public abstract class d {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f358123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f358124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private CharSequence f358125f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f358126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f358127i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f358128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f358129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private ShareDataType f358130o;

    public d(@NotNull String actionId, int i16, @NotNull CharSequence label) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(label, "label");
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            iPatchRedirector.redirect((short) 1, this, actionId, Integer.valueOf(i16), label);
            return;
        }
        this.f358123d = actionId;
        this.f358124e = i16;
        this.f358125f = label;
        this.f358126h = true;
        this.f358127i = true;
        this.f358130o = ShareDataType.UNKNOWN;
    }

    @NotNull
    public String a() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 2)) ? this.f358123d : (String) iPatchRedirector.redirect((short) 2, (Object) this);
    }

    public final boolean b() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 12)) ? this.f358129n : ((Boolean) iPatchRedirector.redirect((short) 12, (Object) this)).booleanValue();
    }

    public final boolean c() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) ? this.f358127i : ((Boolean) iPatchRedirector.redirect((short) 8, (Object) this)).booleanValue();
    }

    public int d() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? this.f358124e : ((Integer) iPatchRedirector.redirect((short) 3, (Object) this)).intValue();
    }

    @NotNull
    public CharSequence e() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) ? this.f358125f : (CharSequence) iPatchRedirector.redirect((short) 4, (Object) this);
    }

    public final boolean f() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 10)) ? this.f358128m : ((Boolean) iPatchRedirector.redirect((short) 10, (Object) this)).booleanValue();
    }

    @NotNull
    public final ShareDataType g() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 14)) ? this.f358130o : (ShareDataType) iPatchRedirector.redirect((short) 14, (Object) this);
    }

    public final boolean h() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) ? this.f358126h : ((Boolean) iPatchRedirector.redirect((short) 6, (Object) this)).booleanValue();
    }

    public final void i(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 13)) {
            this.f358129n = z16;
        } else {
            iPatchRedirector.redirect((short) 13, (Object) this, z16);
        }
    }

    public final void j(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 9)) {
            this.f358127i = z16;
        } else {
            iPatchRedirector.redirect((short) 9, (Object) this, z16);
        }
    }

    public final void k(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 11)) {
            this.f358128m = z16;
        } else {
            iPatchRedirector.redirect((short) 11, (Object) this, z16);
        }
    }

    public final void l(@NotNull ShareDataType shareDataType) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 15)) {
            iPatchRedirector.redirect((short) 15, (Object) this, (Object) shareDataType);
        } else {
            Intrinsics.checkNotNullParameter(shareDataType, "<set-?>");
            this.f358130o = shareDataType;
        }
    }

    public final void m(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 7)) {
            this.f358126h = z16;
        } else {
            iPatchRedirector.redirect((short) 7, (Object) this, z16);
        }
    }
}
