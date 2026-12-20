package com.android.systemui.statusbar.phone;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.ArrayMap;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public class DarkIconDispatcherImpl implements SysuiDarkIconDispatcher, LightBarTransitionsController.DarkIntensityApplier, SystemUIDisplaySubcomponent.LifecycleListener {
    public final OplusDarkIconDispatcherEx mDarkIconDispatcherEx;
    public float mDarkIntensity;
    public final DumpManager mDumpManager;
    public final String mDumpableName;
    public final LightBarTransitionsController mTransitionsController;
    public final ArrayList mTintAreas = new ArrayList();
    public final ArrayMap mReceivers = new ArrayMap();
    public int mIconTint = DarkIconDispatcher.DEFAULT_ICON_TINT;
    public int mContrastTint = -16777216;
    public final int mDarkModeContrastColor = DarkIconDispatcher.DEFAULT_ICON_TINT;
    public final int mLightModeContrastColor = -16777216;
    public final MutableStateFlow mDarkChangeFlow = StateFlowKt.MutableStateFlow(SysuiDarkIconDispatcher.DarkChange.EMPTY);
    public int mDarkModeIconColorSingleTone = -16777216;
    public int mLightModeIconColorSingleTone = -1;

    public DarkIconDispatcherImpl(int i, Context context, LightBarTransitionsController.Factory factory, DumpManager dumpManager, OplusDarkIconDispatcherEx oplusDarkIconDispatcherEx) {
        this.mDumpManager = dumpManager;
        this.mDarkIconDispatcherEx = oplusDarkIconDispatcherEx;
        this.mTransitionsController = factory.create(this);
        String str = getClass().getSimpleName() + (i == 0 ? "" : String.valueOf(i));
        this.mDumpableName = str;
        dumpManager.registerNormalDumpable(str, this);
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public final void addDarkReceiver(DarkIconDispatcher.DarkReceiver darkReceiver) {
        this.mReceivers.put(darkReceiver, darkReceiver);
        darkReceiver.onDarkChanged(this.mTintAreas, this.mDarkIntensity, this.mIconTint);
        darkReceiver.onDarkChangedWithContrast(this.mTintAreas, this.mIconTint, this.mContrastTint);
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public final void applyDark(DarkIconDispatcher.DarkReceiver darkReceiver) {
        if (this.mReceivers.get(darkReceiver) == null) {
            return;
        }
        ((DarkIconDispatcher.DarkReceiver) this.mReceivers.get(darkReceiver)).onDarkChanged(this.mTintAreas, this.mDarkIntensity, this.mIconTint);
        ((DarkIconDispatcher.DarkReceiver) this.mReceivers.get(darkReceiver)).onDarkChangedWithContrast(this.mTintAreas, this.mIconTint, this.mContrastTint);
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public final void applyDarkIntensity(float f) {
        this.mDarkIntensity = f;
        ArgbEvaluator argbEvaluator = ArgbEvaluator.getInstance();
        OplusDarkIconDispatcherEx oplusDarkIconDispatcherEx = this.mDarkIconDispatcherEx;
        this.mDarkModeIconColorSingleTone = oplusDarkIconDispatcherEx.updateIconTint();
        int iUpdateLightIconTint = oplusDarkIconDispatcherEx.updateLightIconTint();
        this.mLightModeIconColorSingleTone = iUpdateLightIconTint;
        this.mIconTint = ((Integer) argbEvaluator.evaluate(f, Integer.valueOf(iUpdateLightIconTint), Integer.valueOf(this.mDarkModeIconColorSingleTone))).intValue();
        this.mContrastTint = ((Integer) argbEvaluator.evaluate(f, Integer.valueOf(this.mLightModeContrastColor), Integer.valueOf(this.mDarkModeContrastColor))).intValue();
        applyIconTint$2();
    }

    public final void applyIconTint$2() {
        this.mDarkChangeFlow.setValue(new SysuiDarkIconDispatcher.DarkChange(this.mTintAreas, this.mIconTint, this.mDarkIntensity));
        for (int i = 0; i < this.mReceivers.size(); i++) {
            ((DarkIconDispatcher.DarkReceiver) this.mReceivers.valueAt(i)).onDarkChanged(this.mTintAreas, this.mDarkIntensity, this.mIconTint);
            ((DarkIconDispatcher.DarkReceiver) this.mReceivers.valueAt(i)).onDarkChangedWithContrast(this.mTintAreas, this.mIconTint, this.mContrastTint);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("DarkIconDispatcher: ", "  mIconTint: 0x", printWriter);
        sbM.append(Integer.toHexString(this.mIconTint));
        printWriter.println(sbM.toString());
        printWriter.println("  mContrastTint: 0x" + Integer.toHexString(this.mContrastTint));
        printWriter.println("  mDarkModeIconColorSingleTone: 0x" + Integer.toHexString(this.mDarkModeIconColorSingleTone));
        printWriter.println("  mLightModeIconColorSingleTone: 0x" + Integer.toHexString(this.mLightModeIconColorSingleTone));
        printWriter.println("  mDarkModeContrastColor: 0x" + Integer.toHexString(this.mDarkModeContrastColor));
        printWriter.println("  mLightModeContrastColor: 0x" + Integer.toHexString(this.mLightModeContrastColor));
        printWriter.println("  mDarkIntensity: " + this.mDarkIntensity + "f");
        StringBuilder sb = new StringBuilder("  mTintAreas: ");
        sb.append(this.mTintAreas);
        printWriter.println(sb.toString());
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public int getTintAnimationDuration() {
        return 100;
    }

    @Override // com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher
    public LightBarTransitionsController getTransitionsController() {
        return this.mTransitionsController;
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public final void removeDarkReceiver(DarkIconDispatcher.DarkReceiver darkReceiver) {
        this.mReceivers.remove(darkReceiver);
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public void setIconsDarkArea(ArrayList<Rect> arrayList) {
        if (arrayList == null && this.mTintAreas.isEmpty()) {
            return;
        }
        this.mTintAreas.clear();
        if (arrayList != null) {
            this.mTintAreas.addAll(arrayList);
        }
        applyIconTint$2();
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void stop() {
        this.mDumpManager.unregisterDumpable(this.mDumpableName);
    }
}
