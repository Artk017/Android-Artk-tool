package com.android.systemui.statusbar.notification.collection;

import android.util.Log;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderBundleEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeSortListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Invalidator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.InternalNotifUpdater;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.util.Assert;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.notification.livealertfilter.NotificationLiveAlertFilterEx;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifPipeline implements CommonNotifCollection {
    private final NotifCollection mNotifCollection;
    private final RenderStageManager mRenderStageManager;
    private final ShadeListBuilder mShadeListBuilder;

    public NotifPipeline(NotifCollection notifCollection, ShadeListBuilder shadeListBuilder, RenderStageManager renderStageManager) {
        this.mNotifCollection = notifCollection;
        this.mShadeListBuilder = shadeListBuilder;
        this.mRenderStageManager = renderStageManager;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection
    public void addCollectionListener(NotifCollectionListener notifCollectionListener) {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.mNotifCollectionListeners.addIfAbsent(notifCollectionListener);
    }

    public final void addFinalizeFilter(NotifFilter notifFilter) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        ((NotificationLiveAlertFilterEx) shadeListBuilder.mNotificationLiveAlertFilterEx.get()).addNotificationFilter(notifFilter);
        String name = notifFilter.getName();
        if (name == null || !name.contains(KeyguardCoordinator.TAG)) {
            shadeListBuilder.mNotifFinalizeFilters.add(notifFilter);
        } else {
            shadeListBuilder.mNotifFinalizeFiltersForKeyguard.add(notifFilter);
        }
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(5);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifFilter.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda0);
    }

    public final void addNotificationDismissInterceptor(NotifDismissInterceptor notifDismissInterceptor) {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.checkForReentrantCall();
        if (notifCollection.mDismissInterceptors.contains(notifDismissInterceptor)) {
            Internal$$ExternalSyntheticBUOutline0.m("Interceptor ", notifDismissInterceptor, " already added.");
            return;
        }
        notifCollection.mDismissInterceptors.add(notifDismissInterceptor);
        NotifCollection$$ExternalSyntheticLambda4 notifCollection$$ExternalSyntheticLambda4 = new NotifCollection$$ExternalSyntheticLambda4();
        notifCollection$$ExternalSyntheticLambda4.f$0 = notifCollection;
        VarHandle.storeStoreFence();
        ((BubbleCoordinator.AnonymousClass2) notifDismissInterceptor).setCallback(notifCollection$$ExternalSyntheticLambda4);
    }

    public final void addNotificationLifetimeExtender(NotifLifetimeExtender notifLifetimeExtender) {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.checkForReentrantCall();
        if (notifCollection.mLifetimeExtenders.contains(notifLifetimeExtender)) {
            Internal$$ExternalSyntheticBUOutline0.m("Extender ", notifLifetimeExtender, " already added.");
            return;
        }
        notifCollection.mLifetimeExtenders.add(notifLifetimeExtender);
        NotifCollection$$ExternalSyntheticLambda4 notifCollection$$ExternalSyntheticLambda4 = new NotifCollection$$ExternalSyntheticLambda4();
        notifCollection$$ExternalSyntheticLambda4.f$0 = notifCollection;
        VarHandle.storeStoreFence();
        notifLifetimeExtender.setCallback(notifCollection$$ExternalSyntheticLambda4);
    }

    public final void addOnAfterRenderBundleEntryListener(OnAfterRenderBundleEntryListener onAfterRenderBundleEntryListener) {
        this.mRenderStageManager.addOnAfterRenderBundleEntryListener(onAfterRenderBundleEntryListener);
    }

    public final void addOnAfterRenderEntryListener(OnAfterRenderEntryListener onAfterRenderEntryListener) {
        this.mRenderStageManager.addOnAfterRenderEntryListener(onAfterRenderEntryListener);
    }

    public final void addOnAfterRenderGroupListener(OnAfterRenderGroupListener onAfterRenderGroupListener) {
        this.mRenderStageManager.addOnAfterRenderGroupListener(onAfterRenderGroupListener);
    }

    public final void addOnAfterRenderListListener(OnAfterRenderListListener onAfterRenderListListener) {
        this.mRenderStageManager.addOnAfterRenderListListener(onAfterRenderListListener);
    }

    public final void addOnBeforeFinalizeFilterListener(OnBeforeFinalizeFilterListener onBeforeFinalizeFilterListener) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnBeforeFinalizeFilterListeners.addIfAbsent(onBeforeFinalizeFilterListener);
    }

    public final void addOnBeforeRenderListListener(OnBeforeRenderListListener onBeforeRenderListListener) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnBeforeRenderListListeners.addIfAbsent(onBeforeRenderListListener);
    }

    public final void addOnBeforeSortListener(OnBeforeSortListener onBeforeSortListener) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnBeforeSortListeners.addIfAbsent(onBeforeSortListener);
    }

    public final void addOnBeforeTransformGroupsListener(OnBeforeTransformGroupsListener onBeforeTransformGroupsListener) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnBeforeTransformGroupsListeners.addIfAbsent(onBeforeTransformGroupsListener);
    }

    public final void addPreGroupFilter(NotifFilter notifFilter) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        ((NotificationLiveAlertFilterEx) shadeListBuilder.mNotificationLiveAlertFilterEx.get()).addNotificationFilter(notifFilter);
        shadeListBuilder.mNotifPreGroupFilters.add(notifFilter);
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(4);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifFilter.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda0);
    }

    public final void addPreRenderInvalidator(Invalidator invalidator) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(0);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        invalidator.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda0);
    }

    public final void addPromoter(NotifPromoter notifPromoter) {
        ShadeListBuilder shadeListBuilder = this.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mNotifPromoters.add(notifPromoter);
        ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0 = new ShadeListBuilder$$ExternalSyntheticLambda0(6);
        shadeListBuilder$$ExternalSyntheticLambda0.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifPromoter.setInvalidationListener(shadeListBuilder$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection
    public Collection<BundleEntry> getAllBundles() {
        return this.mShadeListBuilder.getBundleEntries();
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection
    public Collection<NotificationEntry> getAllNotifs() {
        return this.mNotifCollection.getAllNotifs();
    }

    public final Collection<NotificationEntry> getAllNotifsSorted() {
        List<NotificationEntry> attachedNotifChildren;
        try {
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (PipelineEntry pipelineEntry : this.mShadeListBuilder.getShadeList()) {
                if (pipelineEntry instanceof NotificationEntry) {
                    arrayList.add(pipelineEntry);
                    linkedHashSet.add(pipelineEntry);
                } else if (pipelineEntry instanceof GroupEntry) {
                    NotificationEntry summary = ((GroupEntry) pipelineEntry).getSummary();
                    if (summary != null) {
                        arrayList.add(summary);
                        linkedHashSet.add(summary);
                    }
                    NotificationEntry summary2 = ((GroupEntry) pipelineEntry).getSummary();
                    if (summary2 != null && (attachedNotifChildren = summary2.getAttachedNotifChildren()) != null) {
                        for (NotificationEntry notificationEntry : attachedNotifChildren) {
                            notificationEntry.getClass();
                            linkedHashSet.add(notificationEntry);
                        }
                    }
                }
            }
            for (NotificationEntry notificationEntry2 : getAllNotifs()) {
                if (!linkedHashSet.contains(notificationEntry2)) {
                    arrayList.add(notificationEntry2);
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d(LogUtil.TAG + LogUtil.TAG_NOTIFICATION, "NotifPipeline" + LogUtil.SEPARATOR + "getAllNotifsSorted: use shadeList + allNotif");
            }
            return arrayList;
        } catch (IllegalStateException unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotifPipeline-->getAllNotifsSorted: use allNotif");
            }
            Collection<NotificationEntry> allNotifs = this.mNotifCollection.getAllNotifs();
            allNotifs.getClass();
            return allNotifs;
        }
    }

    public BundleEntry getBundleEntry(String str) {
        BundleEntry bundleEntry = (BundleEntry) this.mShadeListBuilder.mIdToBundleEntry.get(str);
        if (bundleEntry == null) {
            ShadeListBuilder$$ExternalSyntheticLambda3 shadeListBuilder$$ExternalSyntheticLambda3 = new ShadeListBuilder$$ExternalSyntheticLambda3(3);
            shadeListBuilder$$ExternalSyntheticLambda3.f$0 = str;
            VarHandle.storeStoreFence();
            BundleCoordinator.debugBundleLog("ShadeListBuilder", shadeListBuilder$$ExternalSyntheticLambda3);
        }
        return bundleEntry;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection
    public NotificationEntry getEntry(String str) {
        return this.mNotifCollection.getEntry(str);
    }

    public final InternalNotifUpdater getInternalNotifUpdater(String str) {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        NotifCollection$$ExternalSyntheticLambda0 notifCollection$$ExternalSyntheticLambda0 = new NotifCollection$$ExternalSyntheticLambda0();
        notifCollection$$ExternalSyntheticLambda0.f$0 = notifCollection;
        notifCollection$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        return notifCollection$$ExternalSyntheticLambda0;
    }

    public void removeCollectionListener(NotifCollectionListener notifCollectionListener) {
        NotifCollection notifCollection = this.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.mNotifCollectionListeners.remove(notifCollectionListener);
    }

    public final void requestListRebuild(String str) {
        this.mShadeListBuilder.rebuildListIfBefore(0);
    }

    public final void setComparators(List<? extends NotifComparator> list) {
        this.mShadeListBuilder.setComparators(list);
    }

    public final void setNotifBundler(NotifBundler notifBundler) {
        this.mShadeListBuilder.setBundler(notifBundler);
    }

    public final void setSections(List<? extends NotifSectioner> list) {
        this.mShadeListBuilder.setSectioners(list);
    }

    public final void setVisualStabilityManager(NotifStabilityManager notifStabilityManager) {
        this.mShadeListBuilder.setNotifStabilityManager(notifStabilityManager);
    }
}
