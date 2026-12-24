package com.tencent.qqnt.emotion.widget;

import android.graphics.Typeface;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes33.dex */
public final class s {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final TemplateType f444362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final x f444363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f444364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Typeface f444365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Float f444366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final List<c> f444367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final Function2<String, Boolean, Unit> f444368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final Integer f444369h;

    public s() {
        this(null, null, null, null, null, null, null, null, 255, null);
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 23)) {
            return;
        }
        iPatchRedirector.redirect((short) 23, (Object) this);
    }

    @Nullable
    public final Integer a() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 10)) ? this.f444369h : (Integer) iPatchRedirector.redirect((short) 10, (Object) this);
    }

    @NotNull
    public final List<c> b() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) ? this.f444367f : (List) iPatchRedirector.redirect((short) 8, (Object) this);
    }

    @Nullable
    public final String c() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 5)) ? this.f444364c : (String) iPatchRedirector.redirect((short) 5, (Object) this);
    }

    @Nullable
    public final Float d() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 7)) ? this.f444366e : (Float) iPatchRedirector.redirect((short) 7, (Object) this);
    }

    @Nullable
    public final Typeface e() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) ? this.f444365d : (Typeface) iPatchRedirector.redirect((short) 6, (Object) this);
    }

    public boolean equals(@Nullable Object obj) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 22)) {
            return ((Boolean) iPatchRedirector.redirect((short) 22, (Object) this, obj)).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f444362a == sVar.f444362a && Intrinsics.areEqual(this.f444363b, sVar.f444363b) && Intrinsics.areEqual(this.f444364c, sVar.f444364c) && Intrinsics.areEqual(this.f444365d, sVar.f444365d) && Intrinsics.areEqual((Object) this.f444366e, (Object) sVar.f444366e) && Intrinsics.areEqual(this.f444367f, sVar.f444367f) && Intrinsics.areEqual(this.f444368g, sVar.f444368g) && Intrinsics.areEqual(this.f444369h, sVar.f444369h);
    }

    @Nullable
    public final Function2<String, Boolean, Unit> f() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 9)) ? this.f444368g : (Function2) iPatchRedirector.redirect((short) 9, (Object) this);
    }

    @Nullable
    public final x g() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) ? this.f444363b : (x) iPatchRedirector.redirect((short) 4, (Object) this);
    }

    @NotNull
    public final TemplateType h() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) ? this.f444362a : (TemplateType) iPatchRedirector.redirect((short) 3, (Object) this);
    }

    public int hashCode() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 21)) {
            return ((Integer) iPatchRedirector.redirect((short) 21, (Object) this)).intValue();
        }
        int iHashCode = this.f444362a.hashCode() * 31;
        x xVar = this.f444363b;
        int iHashCode2 = (iHashCode + (xVar == null ? 0 : xVar.hashCode())) * 31;
        String str = this.f444364c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Typeface typeface = this.f444365d;
        int iHashCode4 = (iHashCode3 + (typeface == null ? 0 : typeface.hashCode())) * 31;
        Float f16 = this.f444366e;
        int iHashCode5 = (((iHashCode4 + (f16 == null ? 0 : f16.hashCode())) * 31) + this.f444367f.hashCode()) * 31;
        Function2<String, Boolean, Unit> function2 = this.f444368g;
        int iHashCode6 = (iHashCode5 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Integer num = this.f444369h;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 20)) {
            return (String) iPatchRedirector.redirect((short) 20, (Object) this);
        }
        return "UniPopupTemplateConfig(templateType=" + this.f444362a + ", preview=" + this.f444363b + ", label=" + this.f444364c + ", labelTypeface=" + this.f444365d + ", labelTextSizeSp=" + this.f444366e + ", buttons=" + this.f444367f + ", onButtonClick=" + this.f444368g + ", buttonAreaHeight=" + this.f444369h + ")";
    }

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
    public s(@NotNull TemplateType templateType, @Nullable x xVar, @Nullable String str, @Nullable Typeface typeface, @Nullable Float f16, @NotNull List<c> buttons, @Nullable Function2<? super String, ? super Boolean, Unit> function2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            iPatchRedirector.redirect((short) 1, this, templateType, xVar, str, typeface, f16, buttons, function2, num);
            return;
        }
        this.f444362a = templateType;
        this.f444363b = xVar;
        this.f444364c = str;
        this.f444365d = typeface;
        this.f444366e = f16;
        this.f444367f = buttons;
        this.f444368g = function2;
        this.f444369h = num;
    }

    public /* synthetic */ s(TemplateType templateType, x xVar, String str, Typeface typeface, Float f16, List list, Function2 function2, Integer num, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? TemplateType.A : templateType, (i16 & 2) != 0 ? null : xVar, (i16 & 4) != 0 ? null : str, (i16 & 8) != 0 ? null : typeface, (i16 & 16) != 0 ? null : f16, (i16 & 32) != 0 ? CollectionsKt.emptyList() : list, (i16 & 64) != 0 ? null : function2, (i16 & 128) != 0 ? null : num);
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 2)) {
            return;
        }
        iPatchRedirector.redirect((short) 2, this, templateType, xVar, str, typeface, f16, list, function2, num, Integer.valueOf(i16), defaultConstructorMarker);
    }
}
