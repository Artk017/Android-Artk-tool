package com.android.systemui.statusbar.phone.ui;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Bundle;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.view.ViewGroup;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.StatusBarPipelineFlags;
import com.android.systemui.statusbar.pipeline.icons.shared.BindableIconsRegistry;
import com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.PolicyObserver;
import com.android.systemui.tuner.TunerService;
import com.google.common.base.Preconditions;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public class StatusBarIconControllerImpl implements TunerService.Tunable, ConfigurationController.ConfigurationListener, Dumpable, StatusBarIconController, DemoMode {
    protected static final String EXTERNAL_SLOT_SUFFIX = "__external";
    public final AnonymousClass1 mCommandQueueCallbacks;
    public final Context mContext;
    public final ArrayList mIconGroups = new ArrayList();
    public final ArraySet mIconHideList = new ArraySet();
    public final ArraySet mIconHidePolicyList;
    public final StatusBarIconList mStatusBarIconList;
    public final StatusBarPipelineFlags mStatusBarPipelineFlags;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AnonymousClass1 implements CommandQueue.Callbacks {
        public /* synthetic */ StatusBarIconControllerImpl this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void removeIcon(String str) {
            StatusBarIconControllerImpl statusBarIconControllerImpl = this.this$0;
            String str2 = StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX;
            if (!str.endsWith("__external")) {
                str = str.concat("__external");
            }
            statusBarIconControllerImpl.removeAllIconsForSlot(str, false);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
            super.setBiometricContextListener(iBiometricContextListener);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void setIcon(String str, StatusBarIcon statusBarIcon) {
            StatusBarIconControllerImpl statusBarIconControllerImpl = this.this$0;
            String str2 = StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX;
            if (statusBarIcon == null) {
                if (!str.endsWith("__external")) {
                    str = str.concat("__external");
                }
                statusBarIconControllerImpl.removeAllIconsForSlot(str, false);
            } else {
                if (!str.endsWith("__external")) {
                    str = str.concat("__external");
                }
                statusBarIconControllerImpl.setIcon(str, StatusBarIconHolder.fromIcon(statusBarIcon));
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
            super.setQsTiles(strArr);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
            super.setSplitscreenFocus(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
            super.setTopAppHidesStatusBar(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
            super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
        }
    }

    public StatusBarIconControllerImpl(Context context, CommandQueue commandQueue, DemoModeController demoModeController, ConfigurationController configurationController, TunerService tunerService, DumpManager dumpManager, StatusBarIconList statusBarIconList, StatusBarPipelineFlags statusBarPipelineFlags, BindableIconsRegistry bindableIconsRegistry) {
        ArraySet arraySet = new ArraySet();
        this.mIconHidePolicyList = arraySet;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandQueueCallbacks = anonymousClass1;
        this.mStatusBarIconList = statusBarIconList;
        this.mContext = context;
        this.mStatusBarPipelineFlags = statusBarPipelineFlags;
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass1);
        tunerService.addTunable(this, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY);
        demoModeController.addCallback((DemoMode) this);
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
        StatusBarIconControllerImpl$$ExternalSyntheticLambda3 statusBarIconControllerImpl$$ExternalSyntheticLambda3 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda3();
        statusBarIconControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        OplusStatusBarDependencyInstance oplusStatusBarDependencyInstance = OplusStatusBarDependencyInstance.INSTANCE;
        PolicyObserver policyObserver = oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getPolicyObserver();
        arraySet.clear();
        arraySet.addAll(policyObserver.getBlockList());
        oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getPolicyObserver().addCallback(statusBarIconControllerImpl$$ExternalSyntheticLambda3);
        for (BindableIcon bindableIcon : bindableIconsRegistry.getBindableIcons()) {
            if (bindableIcon.getShouldBindIcon()) {
                if (this.mStatusBarIconList.getIconHolder(0, bindableIcon.getSlot()) == null) {
                    setIcon(bindableIcon.getSlot(), new StatusBarIconHolder.BindableIconHolder(bindableIcon.getInitializer(), bindableIcon.getSlot()));
                } else {
                    Log.e("StatusBarIconController", "addBindableIcon called, but icon has already been added. Ignoring");
                }
            }
        }
    }

    public final void addIconGroup(IconManager iconManager) {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((IconManager) obj).mGroup == iconManager.mGroup) {
                Log.e("StatusBarIconController", "Adding new IconManager for the same ViewGroup. This could cause unexpected results.");
            }
        }
        iconManager.setController(this);
        iconManager.mIconSize = iconManager.mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_icon_size_sp);
        this.mIconGroups.add(iconManager);
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        List<StatusBarIconList.Slot> slots = statusBarIconList.getSlots();
        for (int i2 = 0; i2 < slots.size(); i2++) {
            StatusBarIconList.Slot slot = slots.get(i2);
            List<StatusBarIconHolder> holderListInViewOrder = slot.getHolderListInViewOrder();
            boolean z = this.mIconHideList.contains(slot.getName()) || this.mIconHidePolicyList.contains(slot.getName());
            for (StatusBarIconHolder statusBarIconHolder : holderListInViewOrder) {
                iconManager.onIconAdded(statusBarIconList.getViewIndex(statusBarIconHolder.getTag(), slot.getName()), slot.getName(), z, statusBarIconHolder);
            }
        }
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("status");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mDemoable) {
                iconManager.dispatchDemoCommand(str, bundle);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("StatusBarIconController state:");
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mShouldLog) {
                ViewGroup viewGroup = iconManager.mGroup;
                int childCount = viewGroup.getChildCount();
                BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  icon views: ", childCount, printWriter);
                for (int i2 = 0; i2 < childCount; i2++) {
                    printWriter.println("    [" + i2 + "] icon=" + ((StatusIconDisplayable) viewGroup.getChildAt(i2)));
                }
            }
        }
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        statusBarIconList.getClass();
        printWriter.println("StatusBarIconList state:");
        int size2 = statusBarIconList.mSlots.size();
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  icon slots: ", size2, printWriter);
        for (int i3 = 0; i3 < size2; i3++) {
            printWriter.printf("    %2d:%s\n", Integer.valueOf(i3), ((StatusBarIconList.Slot) statusBarIconList.mSlots.get(i3)).toString());
        }
        printWriter.println(" mIconHideList: " + this.mIconHideList);
    }

    public final void handleSet(String str, StatusBarIconHolder statusBarIconHolder) {
        int viewIndex = this.mStatusBarIconList.getViewIndex(statusBarIconHolder.getTag(), str);
        ArrayList arrayList = this.mIconGroups;
        StatusBarIconControllerImpl$$ExternalSyntheticLambda0 statusBarIconControllerImpl$$ExternalSyntheticLambda0 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda0();
        statusBarIconControllerImpl$$ExternalSyntheticLambda0.f$0 = viewIndex;
        statusBarIconControllerImpl$$ExternalSyntheticLambda0.f$1 = statusBarIconHolder;
        VarHandle.storeStoreFence();
        arrayList.forEach(statusBarIconControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mDemoable) {
                iconManager.onDemoModeFinished();
            }
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        ArrayList arrayList = this.mIconGroups;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IconManager iconManager = (IconManager) obj;
            if (iconManager.mDemoable) {
                iconManager.onDemoModeStarted();
            }
        }
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if (ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY.equals(str)) {
            this.mIconHideList.clear();
            this.mIconHideList.addAll(StatusBarIconController.getIconHideList(this.mContext, str2));
            refreshStatusBarIconList();
        }
    }

    public final void refreshIconGroupsExcludeKeyGuard(int i) {
        for (int size = this.mIconGroups.size() - 1; size >= 0; size--) {
            IconManager iconManager = (IconManager) this.mIconGroups.get(size);
            if (iconManager.mLocation != StatusBarLocation.KEYGUARD && iconManager.getDisplayId() == i) {
                iconManager.destroy();
                this.mIconGroups.remove(iconManager);
                addIconGroup(iconManager);
            }
        }
    }

    public final void refreshStatusBarIconList() {
        int i;
        List<StatusBarIconList.Slot> slots = this.mStatusBarIconList.getSlots();
        ArrayMap arrayMap = new ArrayMap();
        Bundle bundleSaveIconInstanceState = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().saveIconInstanceState(this.mIconGroups);
        int size = slots.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            StatusBarIconList.Slot slot = slots.get(size);
            arrayMap.put(slot, slot.getHolderList());
            removeAllIconsForSlot(slot.getName(), false);
        }
        for (i = 0; i < slots.size(); i++) {
            StatusBarIconList.Slot slot2 = slots.get(i);
            List list = (List) arrayMap.get(slot2);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    setIcon(slot2.getName(), (StatusBarIconHolder) it.next());
                }
            }
        }
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().restoreIconInstanceState(this.mIconGroups, bundleSaveIconInstanceState);
    }

    public final void removeAllIconsForSlot(String str, boolean z) {
        ArrayList arrayList;
        if (!z && this.mStatusBarPipelineFlags.isIconControlledByFlags(str)) {
            Log.i("StatusBarIconController", "Ignoring removal of (" + str + "). It should be controlled elsewhere");
            return;
        }
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        StatusBarIconList.Slot slot = (StatusBarIconList.Slot) statusBarIconList.mSlots.get(statusBarIconList.findOrInsertSlot(str));
        if (slot.mHolder == null && ((arrayList = slot.mSubSlots) == null || arrayList.size() <= 0)) {
            return;
        }
        for (StatusBarIconHolder statusBarIconHolder : slot.getHolderListInViewOrder()) {
            int viewIndex = statusBarIconList.getViewIndex(statusBarIconHolder.getTag(), str);
            int tag = statusBarIconHolder.getTag();
            if (tag == 0) {
                slot.mHolder = null;
            } else {
                int indexForTag = slot.getIndexForTag(tag);
                if (indexForTag != -1) {
                    slot.mSubSlots.remove(indexForTag);
                }
            }
            ArrayList arrayList2 = this.mIconGroups;
            StatusBarIconControllerImpl$$ExternalSyntheticLambda2 statusBarIconControllerImpl$$ExternalSyntheticLambda2 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda2(1);
            statusBarIconControllerImpl$$ExternalSyntheticLambda2.f$0 = viewIndex;
            VarHandle.storeStoreFence();
            arrayList2.forEach(statusBarIconControllerImpl$$ExternalSyntheticLambda2);
        }
    }

    public final void removeIconGroup(IconManager iconManager) {
        iconManager.destroy();
        this.mIconGroups.remove(iconManager);
    }

    public final void setIcon(String str, int i, CharSequence charSequence) {
        Icon iconCreateWithResource = Icon.createWithResource(this.mContext, i);
        StatusBarIcon.Type type = StatusBarIcon.Type.SystemIcon;
        StatusBarIcon.Shape shape = StatusBarIcon.Shape.WRAP_CONTENT;
        Preconditions.checkArgument(iconCreateWithResource.getType() == 2, "Expected Icon of TYPE_RESOURCE, but got " + iconCreateWithResource.getType());
        String resPackage = iconCreateWithResource.getResPackage();
        if (TextUtils.isEmpty(resPackage)) {
            resPackage = this.mContext.getPackageName();
        }
        String str2 = resPackage;
        StatusBarIconHolder iconHolder = this.mStatusBarIconList.getIconHolder(0, str);
        if (iconHolder == null || iconHolder.getIcon() == null) {
            StatusBarIcon statusBarIcon = new StatusBarIcon(UserHandle.SYSTEM, str2, iconCreateWithResource, 0, 0, charSequence, type, shape);
            statusBarIcon.preloadedIcon = null;
            setIcon(str, StatusBarIconHolder.fromIcon(statusBarIcon));
            return;
        }
        iconHolder.getIcon().pkg = str2;
        iconHolder.getIcon().icon = iconCreateWithResource;
        iconHolder.getIcon().contentDescription = charSequence;
        iconHolder.getIcon().type = type;
        iconHolder.getIcon().shape = shape;
        iconHolder.getIcon().preloadedIcon = null;
        handleSet(str, iconHolder);
    }

    public final void setIconVisibility(String str, boolean z) {
        StatusBarIconHolder iconHolder = this.mStatusBarIconList.getIconHolder(0, str);
        if (iconHolder == null || iconHolder.isVisible() == z) {
            return;
        }
        iconHolder.setVisible(z);
        handleSet(str, iconHolder);
    }

    @Override // com.android.systemui.statusbar.phone.ui.StatusBarIconController
    public void setNewMobileIconSubIds(List<Integer> list) {
        String string = this.mContext.getString(android.R.string.write_fail_reason_cancelled);
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        StatusBarIconList.Slot slot = (StatusBarIconList.Slot) statusBarIconList.mSlots.get(statusBarIconList.findOrInsertSlot(string));
        LogUtil.i(LogUtil.TAG_STATUSBAR, "StatusBarIconController", "setNewMobileIconSubIds subIds:" + list);
        Bundle bundleSaveIconInstanceState = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().saveIconInstanceState(this.mIconGroups);
        removeAllIconsForSlot(string, true);
        Collections.reverse(list);
        for (Integer num : list) {
            if (slot.getHolderForTag(num.intValue()) == null) {
                setIcon(string, StatusBarIconHolder.fromSubIdForModernMobileIcon(num.intValue()));
            }
        }
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().restoreIconInstanceState(this.mIconGroups, bundleSaveIconInstanceState);
    }

    public final void setIcon(String str, StatusBarIconHolder statusBarIconHolder) {
        int tag = statusBarIconHolder.getTag();
        StatusBarIconList statusBarIconList = this.mStatusBarIconList;
        boolean z = statusBarIconList.getIconHolder(tag, str) == null;
        StatusBarIconList.Slot slot = (StatusBarIconList.Slot) statusBarIconList.mSlots.get(statusBarIconList.findOrInsertSlot(str));
        slot.getClass();
        int tag2 = statusBarIconHolder.getTag();
        if (tag2 == 0) {
            slot.mHolder = statusBarIconHolder;
        } else if (slot.mSubSlots == null) {
            ArrayList arrayList = new ArrayList();
            slot.mSubSlots = arrayList;
            arrayList.add(statusBarIconHolder);
        } else if (slot.getIndexForTag(tag2) == -1) {
            slot.mSubSlots.add(statusBarIconHolder);
        }
        if (z) {
            int viewIndex = statusBarIconList.getViewIndex(statusBarIconHolder.getTag(), str);
            boolean z2 = this.mIconHideList.contains(str) || this.mIconHidePolicyList.contains(str);
            ArrayList arrayList2 = this.mIconGroups;
            StatusBarIconControllerImpl$$ExternalSyntheticLambda1 statusBarIconControllerImpl$$ExternalSyntheticLambda1 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda1();
            statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$0 = viewIndex;
            statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$1 = str;
            statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$2 = z2;
            statusBarIconControllerImpl$$ExternalSyntheticLambda1.f$3 = statusBarIconHolder;
            VarHandle.storeStoreFence();
            arrayList2.forEach(statusBarIconControllerImpl$$ExternalSyntheticLambda1);
            return;
        }
        handleSet(str, statusBarIconHolder);
    }
}
