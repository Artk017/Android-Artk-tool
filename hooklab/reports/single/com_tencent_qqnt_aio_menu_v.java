package com.tencent.qqnt.aio.menu;

import android.content.Context;
import com.tencent.mobileqq.aio.msg.AIOMsgItem;
import com.tencent.mobileqq.aio.utils.AIOMsgItemExtKt;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.qqnt.aio.holder.IMsgItemMviUIState;
import com.tencent.qqnt.kernel.nativeinterface.MsgRecord;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes7.dex */
public class v {
    static IPatchRedirector $redirector_;

    public v() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
            return;
        }
        iPatchRedirector.redirect((short) 1, (Object) this);
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> a(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 8)) {
            return (List) iPatchRedirector.redirect((short) 8, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> b(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 7)) {
            return (List) iPatchRedirector.redirect((short) 7, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> c(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 9)) {
            return (List) iPatchRedirector.redirect((short) 9, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> d(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 3)) {
            return (List) iPatchRedirector.redirect((short) 3, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        if (AIOMsgItemExtKt.P(msgItem) && !AIOMsgItemExtKt.k(msgItem)) {
            return h(context, msgItem, vb5);
        }
        if (AIOMsgItemExtKt.C(msgItem)) {
            return f(context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(msgItem, "<this>");
        MsgRecord msgRecord = msgItem.getMsgRecord();
        Intrinsics.checkNotNullParameter(msgRecord, "<this>");
        if (msgRecord.msgType == 6 ? true : com.tencent.qqnt.msg.i.E(msgRecord)) {
            return g(context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(msgItem, "<this>");
        if (AIOMsgItemExtKt.n(msgItem.getMsgRecord())) {
            return b(context, msgItem, vb5);
        }
        if (AIOMsgItemExtKt.k(msgItem)) {
            return a(context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(msgItem, "<this>");
        if (msgItem.getMsgRecord().msgType == 17) {
            return c(context, msgItem, vb5);
        }
        if (AIOMsgItemExtKt.x(msgItem)) {
            IPatchRedirector iPatchRedirector2 = $redirector_;
            if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 10)) {
                return (List) iPatchRedirector2.redirect((short) 10, this, context, msgItem, vb5);
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(msgItem, "msgItem");
            Intrinsics.checkNotNullParameter(vb5, "vb");
            return new ArrayList();
        }
        if (AIOMsgItemExtKt.w(msgItem)) {
            return e(context, msgItem, vb5);
        }
        MsgRecord msgRecord2 = msgItem.getMsgRecord();
        Intrinsics.checkNotNullParameter(msgRecord2, "<this>");
        if (msgRecord2.msgType == 7) {
            IPatchRedirector iPatchRedirector3 = $redirector_;
            if (iPatchRedirector3 != null && iPatchRedirector3.hasPatch((short) 12)) {
                return (List) iPatchRedirector3.redirect((short) 12, this, context, msgItem, vb5);
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(msgItem, "msgItem");
            Intrinsics.checkNotNullParameter(vb5, "vb");
            return new ArrayList();
        }
        if (!AIOMsgItemExtKt.p(msgItem)) {
            return new ArrayList();
        }
        IPatchRedirector iPatchRedirector4 = $redirector_;
        if (iPatchRedirector4 != null && iPatchRedirector4.hasPatch((short) 13)) {
            return (List) iPatchRedirector4.redirect((short) 13, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> e(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 11)) {
            return (List) iPatchRedirector.redirect((short) 11, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> f(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 5)) {
            return (List) iPatchRedirector.redirect((short) 5, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> g(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 6)) {
            return (List) iPatchRedirector.redirect((short) 6, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    @NotNull
    public <VB extends com.tencent.aio.base.mvvm.a<com.tencent.qqnt.aio.holder.a, IMsgItemMviUIState>> List<com.tencent.qqnt.aio.menu.ui.e> h(@NotNull Context context, @NotNull AIOMsgItem msgItem, @NotNull VB vb5) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 4)) {
            return (List) iPatchRedirector.redirect((short) 4, this, context, msgItem, vb5);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        Intrinsics.checkNotNullParameter(vb5, "vb");
        return new ArrayList();
    }

    public boolean i(@NotNull AIOMsgItem msgItem) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
            return ((Boolean) iPatchRedirector.redirect((short) 2, (Object) this, (Object) msgItem)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(msgItem, "msgItem");
        return false;
    }
}
