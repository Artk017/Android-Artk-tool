package com.oplus.systemui.statusbar.notification.livealert.data.repository;

import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.notification.livealert.data.repository.OplusLiveAlertFilterByNotification;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes4.dex */
public final class OplusLiveAlertFilters extends OplusLiveAlertFilter implements IConditionListener, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusLiveAlertFilters";
    private final List<OplusLiveAlertFilter> filters;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
    }

    public OplusLiveAlertFilters(OplusLiveAlertFilterByNotification oplusLiveAlertFilterByNotification) {
        ArrayList arrayList = new ArrayList();
        this.filters = arrayList;
        oplusLiveAlertFilterByNotification.setConditionListener(this);
        arrayList.add(oplusLiveAlertFilterByNotification);
    }

    public final void addFilter(OplusLiveAlertFilter oplusLiveAlertFilter) {
        oplusLiveAlertFilter.setConditionListener(this);
        this.filters.add(oplusLiveAlertFilter);
        notifyConditionChanged("addFilter");
    }

    @Override // com.oplus.systemui.statusbar.notification.livealert.data.repository.OplusLiveAlertFilter
    public final void clearCache$1() {
        Iterator<T> it = this.filters.iterator();
        while (it.hasNext()) {
            ((OplusLiveAlertFilter) it.next()).clearCache$1();
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("OplusLiveAlertFilters:");
        for (Object obj : this.filters) {
            printWriter.println("\t" + obj);
            Dumpable dumpable = obj instanceof Dumpable ? (Dumpable) obj : null;
            if (dumpable != null) {
                dumpable.dump(printWriter, strArr);
            }
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.livealert.data.repository.OplusLiveAlertFilter
    public int filterEntry(NotificationEntry notificationEntry) {
        Iterator<T> it = this.filters.iterator();
        int iFilterEntry = 7;
        while (it.hasNext()) {
            iFilterEntry &= ((OplusLiveAlertFilter) it.next()).filterEntry(notificationEntry);
        }
        return iFilterEntry;
    }

    @Override // com.oplus.systemui.statusbar.notification.livealert.data.repository.IConditionListener
    public void onConditionChanged(String str) {
        notifyConditionChanged(str);
    }

    @Override // com.oplus.systemui.statusbar.notification.livealert.data.repository.OplusLiveAlertFilter
    public void removeCache(String str) {
        Iterator<T> it = this.filters.iterator();
        while (it.hasNext()) {
            ((OplusLiveAlertFilter) it.next()).removeCache(str);
        }
    }

    public final void removeFilter(OplusLiveAlertFilter oplusLiveAlertFilter) {
        oplusLiveAlertFilter.setConditionListener(null);
        this.filters.remove(oplusLiveAlertFilter);
        notifyConditionChanged("removeFilter");
    }
}
