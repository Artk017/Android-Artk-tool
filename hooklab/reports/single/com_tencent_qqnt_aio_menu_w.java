package com.tencent.qqnt.aio.menu;

import com.tencent.mobileqq.aio.msg.AIOMsgItem;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qfix.redirect.PatchRedirectCenter;
import com.tencent.mobileqq.qroute.annotation.qautoinject.QAutoInject;
import com.tencent.qphone.base.util.QLog;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nMenuItemConfigInject.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuItemConfigInject.kt\ncom/tencent/qqnt/aio/menu/MenuItemConfigInject\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1855#2,2:34\n*S KotlinDebug\n*F\n+ 1 MenuItemConfigInject.kt\ncom/tencent/qqnt/aio/menu/MenuItemConfigInject\n*L\n26#1:34,2\n*E\n"})
public final class w {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w f438661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @QAutoInject(configPath = "AutoInjectYml/Business/AIO/menu/aio_msg_menu_config_inject.yml", version = 1)
    @NotNull
    private static final ArrayList<v> f438662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ArrayList f438663c;

    static {
        ArrayList arrayList = new ArrayList();
        f438663c = arrayList;
        arrayList.add(com.tencent.mobileqq.aio.menu.f.class);
        f438663c.add(com.tencent.mobileqq.aio.menu.a.class);
        f438663c.add(com.tencent.mobileqq.aio.gamemsg.f.class);
        f438663c.add(com.tencent.mobileqq.aio.menu.h.class);
        IPatchRedirector redirector = PatchRedirectCenter.getRedirector(43771);
        $redirector_ = redirector;
        if (redirector != null && redirector.hasPatch((short) 3)) {
            redirector.redirect((short) 3);
            return;
        }
        f438661a = new w();
        ArrayList<v> arrayList2 = new ArrayList<>();
        f438662b = arrayList2;
        com.tencent.mobileqq.qroute.utils.b.c(f438663c, arrayList2);
        QLog.i("MenuItemConfigInject", 2, "[init] count: " + arrayList2.size());
    }

    w() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
            return;
        }
        iPatchRedirector.redirect((short) 1, (Object) this);
    }

    @Nullable
    public final v a(@NotNull AIOMsgItem msgItem) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
            return (v) iPatchRedirector.redirect((short) 2, (Object) this, (Object) msgItem);
        }
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        for (v vVar : f438662b) {
            if (vVar.i(msgItem)) {
                return vVar;
            }
        }
        return null;
    }
}
