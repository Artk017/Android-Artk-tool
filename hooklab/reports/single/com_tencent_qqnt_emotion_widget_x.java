package com.tencent.qqnt.emotion.widget;

import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes33.dex */
public final class x {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final UniPreviewType f444382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final TemplateType f444383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Object f444384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f444385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Object f444386e;

    public x(@NotNull UniPreviewType type, @NotNull TemplateType templateType, @Nullable Object obj, @NotNull String desc, @Nullable Object obj2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        Intrinsics.checkNotNullParameter(desc, "desc");
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            iPatchRedirector.redirect((short) 1, this, type, templateType, obj, desc, obj2);
            return;
        }
        this.f444382a = type;
        this.f444383b = templateType;
        this.f444384c = obj;
        this.f444385d = desc;
        this.f444386e = obj2;
    }

    @Nullable
    public final Object a() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 5)) ? this.f444384c : iPatchRedirector.redirect((short) 5, (Object) this);
    }

    @NotNull
    public final String b() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 7)) ? this.f444385d : (String) iPatchRedirector.redirect((short) 7, (Object) this);
    }

    @Nullable
    public final Object c() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) ? this.f444386e : iPatchRedirector.redirect((short) 8, (Object) this);
    }

    @NotNull
    public final TemplateType d() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) ? this.f444383b : (TemplateType) iPatchRedirector.redirect((short) 4, (Object) this);
    }

    @NotNull
    public final UniPreviewType e() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? this.f444382a : (UniPreviewType) iPatchRedirector.redirect((short) 3, (Object) this);
    }

    public boolean equals(@Nullable Object obj) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 18)) {
            return ((Boolean) iPatchRedirector.redirect((short) 18, (Object) this, obj)).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f444382a == xVar.f444382a && this.f444383b == xVar.f444383b && Intrinsics.areEqual(this.f444384c, xVar.f444384c) && Intrinsics.areEqual(this.f444385d, xVar.f444385d) && Intrinsics.areEqual(this.f444386e, xVar.f444386e);
    }

    public final void f(@Nullable Object obj) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) {
            this.f444384c = obj;
        } else {
            iPatchRedirector.redirect((short) 6, (Object) this, obj);
        }
    }

    public int hashCode() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 17)) {
            return ((Integer) iPatchRedirector.redirect((short) 17, (Object) this)).intValue();
        }
        int iHashCode = ((this.f444382a.hashCode() * 31) + this.f444383b.hashCode()) * 31;
        Object obj = this.f444384c;
        int iHashCode2 = (((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.f444385d.hashCode()) * 31;
        Object obj2 = this.f444386e;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 16)) {
            return (String) iPatchRedirector.redirect((short) 16, (Object) this);
        }
        return "UniPreviewResource(type=" + this.f444382a + ", templateType=" + this.f444383b + ", data=" + this.f444384c + ", desc=" + this.f444385d + ", orgData=" + this.f444386e + ")";
    }
}
