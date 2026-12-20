package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import android.os.Trace;
import com.oplus.systemui.notification.livealert.data.repository.NotificationLiveAlertFilterExImpl$rebuildNotificationFilterListener$1;
import com.oplus.systemui.notification.livealertfilter.NotificationLiveAlertFilterEx;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pluggable {
    public PluggableListener mListener;
    public NotificationLiveAlertFilterEx.RebuildNotificationFilterListener mLiveAlertListener;
    public final String mName;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public interface PluggableListener {
        void onPluggableInvalidated(Pluggable pluggable, String str);
    }

    public Pluggable(String str) {
        this.mName = str;
    }

    public final String getName() {
        return this.mName;
    }

    public final void invalidateList(String str) {
        PluggableListener pluggableListener = this.mListener;
        String str2 = this.mName;
        if (pluggableListener != null) {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "Pluggable<" + str2 + ">.invalidateList");
            }
            this.mListener.onPluggableInvalidated(this, str);
            Trace.endSection();
        }
        if (this.mLiveAlertListener != null) {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "Pluggable<" + str2 + ">.invalidateList");
            }
            ((NotificationLiveAlertFilterExImpl$rebuildNotificationFilterListener$1) this.mLiveAlertListener).onRebuildNotificationFilter(str2);
            Trace.endSection();
        }
    }

    public void onCleanup() {
    }

    public final void setInvalidationListener(PluggableListener pluggableListener) {
        this.mListener = pluggableListener;
    }

    public final void setLiveAlertInvalidationListener(NotificationLiveAlertFilterEx.RebuildNotificationFilterListener rebuildNotificationFilterListener) {
        this.mLiveAlertListener = rebuildNotificationFilterListener;
    }
}
