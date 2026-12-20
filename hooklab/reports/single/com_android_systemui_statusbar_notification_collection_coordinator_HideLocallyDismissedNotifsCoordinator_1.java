package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public class HideLocallyDismissedNotifsCoordinator implements Coordinator {
    public final AnonymousClass1 mFilter = new AnonymousClass1("HideLocallyDismissedNotifsFilter");

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HideLocallyDismissedNotifsCoordinator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AnonymousClass1 extends NotifFilter {
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            return notificationEntry.getDismissState() != NotificationEntry.DismissState.NOT_DISMISSED;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPreGroupFilter(this.mFilter);
    }
}
