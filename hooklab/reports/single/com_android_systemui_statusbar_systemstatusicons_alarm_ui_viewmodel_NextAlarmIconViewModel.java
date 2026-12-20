package com.android.systemui.statusbar.systemstatusicons.alarm.ui.viewmodel;

import android.R;
import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.policy.domain.interactor.NextAlarmInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes7.dex */
public final class NextAlarmIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final String slotName;
    private final State visible$delegate;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    /* JADX INFO: loaded from: classes2.dex */
    public interface Factory {
        NextAlarmIconViewModel create(Context context);
    }

    public NextAlarmIconViewModel(Context context, NextAlarmInteractor nextAlarmInteractor) {
        super(3, null, false);
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(R.string.widget_default_package_name);
        this.visible$delegate = hydratedStateOf(nextAlarmInteractor.isAlarmSet(), null, Boolean.FALSE);
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        if (getVisible()) {
            return new Icon.Resource(com.android.systemui.R.drawable.stat_sys_alarm, new ContentDescription.Resource(com.android.systemui.R.string.status_bar_alarm));
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return ((Boolean) this.visible$delegate.getValue()).booleanValue();
    }
}
