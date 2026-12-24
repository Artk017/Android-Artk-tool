package com.tencent.qqnt.aio.menu.ui;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.mobileqq.aio.msg.AIOMsgItem;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qfix.redirect.PatchRedirectCenter;
import com.tencent.mobileqq.qroute.QRoute;
import com.tencent.mobileqq.unitedconfig_android.api.IUnitedConfigManager;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile Boolean f438658c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AIOMsgItem f438659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private Runnable f438660b;

    static {
        IPatchRedirector redirector = PatchRedirectCenter.getRedirector(55768);
        $redirector_ = redirector;
        if (redirector == null || !redirector.hasPatch((short) 11)) {
            f438658c = null;
        } else {
            redirector.redirect((short) 11);
        }
    }

    public e(AIOMsgItem aIOMsgItem) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
            this.f438659a = aIOMsgItem;
        } else {
            iPatchRedirector.redirect((short) 1, (Object) this, (Object) aIOMsgItem);
        }
    }

    @Nullable
    public String a() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) {
            return null;
        }
        return (String) iPatchRedirector.redirect((short) 8, (Object) this);
    }

    public abstract int b();

    public abstract int c();

    public AIOMsgItem d() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 2)) ? this.f438659a : (AIOMsgItem) iPatchRedirector.redirect((short) 2, (Object) this);
    }

    @NonNull
    public String e() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 9)) ? "" : (String) iPatchRedirector.redirect((short) 9, (Object) this);
    }

    @Nullable
    public String f() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) {
            return null;
        }
        return (String) iPatchRedirector.redirect((short) 6, (Object) this);
    }

    public abstract String g();

    public abstract String h();

    public final boolean i() {
        boolean zIsSwitchOn;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 7)) {
            return ((Boolean) iPatchRedirector.redirect((short) 7, (Object) this)).booleanValue();
        }
        Boolean bool = f438658c;
        if (bool != null) {
            zIsSwitchOn = bool.booleanValue();
        } else {
            zIsSwitchOn = ((IUnitedConfigManager) QRoute.api(IUnitedConfigManager.class)).isSwitchOn("9330_aio_longpress_menu_subtitle", true);
            f438658c = Boolean.valueOf(zIsSwitchOn);
        }
        return zIsSwitchOn && !TextUtils.isEmpty(f());
    }

    protected boolean j() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 5)) {
            return false;
        }
        return ((Boolean) iPatchRedirector.redirect((short) 5, (Object) this)).booleanValue();
    }

    public void k() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 4)) {
            iPatchRedirector.redirect((short) 4, (Object) this);
            return;
        }
        Runnable runnable = this.f438660b;
        if (runnable != null) {
            runnable.run();
        }
    }

    public abstract void l();

    public void m(@Nullable Runnable runnable) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) {
            this.f438660b = runnable;
        } else {
            iPatchRedirector.redirect((short) 3, (Object) this, (Object) runnable);
        }
    }

    public String toString() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 10)) {
            return (String) iPatchRedirector.redirect((short) 10, (Object) this);
        }
        return "QQCustomMenuItem{title='" + h() + "', special=false, priority=0}";
    }
}
