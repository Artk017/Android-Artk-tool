package com.oplus.systemui.statusbar.pipeline.battery.domain.interactor;

import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes4.dex */
public interface StatBatteryIconInteractor {
    StateFlow getBatteryLevel();

    StateFlow getBatteryStyle();

    StateFlow getChargeState();

    StateFlow getSpeedModeTurnedOn();

    StateFlow isSavingMode();
}
