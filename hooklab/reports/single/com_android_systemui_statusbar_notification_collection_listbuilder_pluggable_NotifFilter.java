package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotifFilter extends Pluggable {
    public void isTempFilterOut() {
    }

    public abstract boolean shouldFilterOut(NotificationEntry notificationEntry, long j);
}
