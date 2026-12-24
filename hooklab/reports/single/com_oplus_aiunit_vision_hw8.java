package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.os.CountDownTimer;
import android.widget.Button;

/* JADX INFO: loaded from: classes17.dex */
public final class hw8 extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f18184a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Resources f18185c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw8(Button button, String str, Resources resources) {
        super(3000L, 1000L);
        this.f18184a = button;
        this.b = str;
        this.f18185c = resources;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        String str = this.b;
        Button button = this.f18184a;
        button.setText(str);
        button.setTextColor(this.f18185c.getColor(com.support.dialog.R.color.coui_bottom_alert_dialog_button_warning_color, null));
        button.setEnabled(true);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        StringBuilder sb = new StringBuilder(this.b);
        sb.append(" (" + ((j / 1000) + 1) + ")");
        this.f18184a.setText(sb.toString());
    }
}
